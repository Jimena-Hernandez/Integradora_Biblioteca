package bot;

import org.json.JSONArray;
import org.json.JSONObject;

public class LogicaBot {

    private final ClienteApi api = new ClienteApi();

    public String responder(String mensaje) {

        String[] comando = mensaje.split(" ", 2);

        try {

            if (comando[0].equals("/start") || comando[0].equals("menu")) {

                return "📚 Bienvenido a la biblioteca\n\n"
                        + "📖 listar - Consultar libros\n"
                        + "🔎 buscar - Buscar un libro\n"
                        + "✍️ autores - Consultar autores\n"
                        + "➕ agregar - Registrar un libro";
            }

            if (comando[0].equals("listar")) {
                return listar();
            }

            if (comando[0].equals("buscar")) {

                if (comando.length == 1) {
                    return "Escribe el ID. Ejemplo: buscar 1";
                }

                return buscar(comando[1]);
            }

            if (comando[0].equals("autores")) {
                return autores();
            }

            if (comando[0].equals("agregar")) {

                if (comando.length == 1) {
                    return "Escribe: agregar titulo;seccion;autorId";
                }

                return agregar(comando[1]);
            }

            return "Comando no reconocido.";

        } catch (Exception e) {
            return "Error al comunicarse con la API.";
        }
    }

    public String listar() throws Exception {

        String json = api.get("/api/libros");

        JSONArray libros = new JSONArray(json);

        String respuesta = "📚 Libros disponibles\n\n";

        for (int i = 0; i < libros.length(); i++) {

            JSONObject libro = libros.getJSONObject(i);

            respuesta += mostrarLibro(libro) + "\n";
        }

        return respuesta;
    }

    public String buscar(String id) throws Exception {

        String json = api.get("/api/libros/" + id);

        if (json == null) {
            return "Libro no encontrado.";
        }

        JSONObject libro = new JSONObject(json);

        return mostrarLibro(libro);
    }

    public String autores() throws Exception {

        String json = api.get("/api/autores");

        JSONArray autores = new JSONArray(json);

        String respuesta = "✍️ Autores y libros\n\n";

        for (int i = 0; i < autores.length(); i++) {

            JSONObject autor = autores.getJSONObject(i);

            respuesta += "ID: " + autor.getLong("id") + "\n";
            respuesta += "Autor: " + autor.getString("nombre") + "\n";

            JSONArray libros = new JSONArray(
                    api.get("/api/autores/"
                    + autor.getLong("id") + "/libros"));

            for (int j = 0; j < libros.length(); j++) {

                JSONObject libro = libros.getJSONObject(j);

                respuesta += "- " + libro.getString("titulo") + "\n";
            }

            respuesta += "\n";
        }

        return respuesta;
    }

    public String agregar(String datos) throws Exception {

        String[] partes = datos.split(";");

        if (partes.length != 3) {
            return "Datos incompletos.";
        }

        JSONObject libro = new JSONObject();

        libro.put("titulo", partes[0]);
        libro.put("seccion", partes[1]);
        libro.put("autorId", Long.parseLong(partes[2]));

        int codigo = api.post("/api/libros", libro.toString());

        if (codigo == 201) {
            return "Libro agregado correctamente.";
        }

        if (codigo == 400) {
            return "Datos incorrectos.";
        }

        if (codigo == 401) {
            return "Credenciales incorrectas.";
        }

        if (codigo == 404) {
            return "Autor no encontrado.";
        }

        return "No se pudo agregar el libro.";
    }

    public String mostrarLibro(JSONObject libro) {

        String respuesta = "";

        respuesta += "ID: " + libro.getLong("id") + "\n";
        respuesta += "Título: " + libro.getString("titulo") + "\n";
        respuesta += "Sección: " + libro.getString("seccion") + "\n";
        respuesta += "Autor: " + libro.getString("autor") + "\n";

        if (libro.has("multaPorDia") && !libro.isNull("multaPorDia")) {

            respuesta += "Multa por día: $"
                    + libro.get("multaPorDia") + "\n";
        }

        return respuesta;
    }
}