package Data;

import Model.Usuario;

import java.io.*;
import java.util.ArrayList;

public class CsvReaderUser implements DataServiceUser{

    private String archivo;

    public CsvReaderUser(String csvFile) {
        archivo = csvFile;
    }
    @Override
    public ArrayList<Usuario> findAll() {
        var salida = new ArrayList<Usuario>();

        try( BufferedReader br = new BufferedReader(new FileReader( new File(archivo) ))){
            var contenido = br.lines();

            contenido.forEach(line -> {
                String[] lineArray = line.split(",");
                Usuario user = new Usuario();
                user.setId(Integer.parseInt(lineArray[0]));
                user.setCorreo(lineArray[1]);
                user.setContraseña(lineArray[2]);
                salida.add(user);
            });

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return salida;
    }
}
