package persistencia;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class GestorArchivosCSV {

    public List<List<String>> leer(Path archivo) throws IOException {

        if (!Files.exists(archivo)) {
            return List.of();
        }

        String contenido = Files.readString(
                archivo, StandardCharsets.UTF_8);

        List<List<String>> registros = new ArrayList<>();
        List<String> registro = new ArrayList<>();
        StringBuilder campo = new StringBuilder();

        boolean dentroDeComillas = false;
        boolean comillaCerrada = false;
        boolean registroEnCurso = false;

        for (int i = 0; i < contenido.length(); i++) {

            char actual = contenido.charAt(i);

            if (dentroDeComillas) {

                if (actual == '"') {

                    if (i + 1 < contenido.length()
                            && contenido.charAt(i + 1) == '"') {

                        campo.append('"');
                        i++;

                    } else {

                        dentroDeComillas = false;
                        comillaCerrada = true;
                    }

                } else {

                    campo.append(actual);
                }

            } else if (comillaCerrada) {

                if (actual == ',') {

                    registro.add(campo.toString());
                    campo.setLength(0);
                    comillaCerrada = false;
                    registroEnCurso = true;

                } else if (actual == '\n' || actual == '\r') {

                    if (actual == '\r'
                            && i + 1 < contenido.length()
                            && contenido.charAt(i + 1) == '\n') {
                        i++;
                    }

                    registro.add(campo.toString());
                    registros.add(new ArrayList<>(registro));

                    registro.clear();
                    campo.setLength(0);
                    comillaCerrada = false;
                    registroEnCurso = false;

                } else {

                    throw new IOException(
                            "CSV inválido: caracteres después de las comillas.");
                }

            } else {

                if (actual == '"') {

                    if (campo.length() == 0) {

                        dentroDeComillas = true;
                        registroEnCurso = true;

                    } else {

                        throw new IOException(
                                "CSV inválido: comillas mal ubicadas.");
                    }

                } else if (actual == ',') {

                    registro.add(campo.toString());
                    campo.setLength(0);
                    registroEnCurso = true;

                } else if (actual == '\n' || actual == '\r') {

                    if (actual == '\r'
                            && i + 1 < contenido.length()
                            && contenido.charAt(i + 1) == '\n') {
                        i++;
                    }

                    registro.add(campo.toString());
                    registros.add(new ArrayList<>(registro));

                    registro.clear();
                    campo.setLength(0);
                    registroEnCurso = false;

                } else {

                    campo.append(actual);
                    registroEnCurso = true;
                }
            }
        }

        if (dentroDeComillas) {
            throw new IOException(
                    "CSV inválido: comillas sin cerrar.");
        }

        if (comillaCerrada || registroEnCurso
                || !registro.isEmpty() || campo.length() > 0) {

            registro.add(campo.toString());
            registros.add(new ArrayList<>(registro));
        }

        return registros;
    }
    public void escribir(
            Path archivo,
            List<List<String>> registros) throws IOException {

        Path directorio = archivo.toAbsolutePath().getParent();

        if (directorio != null) {
            Files.createDirectories(directorio);
        }

        StringBuilder contenido = new StringBuilder();

        for (List<String> registro : registros) {

            for (int i = 0; i < registro.size(); i++) {

                contenido.append(escapar(registro.get(i)));

                if (i < registro.size() - 1) {
                    contenido.append(',');
                }
            }

            contenido.append(System.lineSeparator());
        }

        Files.writeString(
                archivo,
                contenido.toString(),
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE
        );
    }

    private String escapar(String valor) {

        if (valor == null) {
            return "";
        }

        if (valor.contains(",")
                || valor.contains("\"")
                || valor.contains("\n")
                || valor.contains("\r")) {

            return "\"" + valor.replace("\"", "\"\"") + "\"";
        }

        return valor;
    }
}