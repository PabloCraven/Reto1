package Data;

import Model.Pelicula;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvReaderPeli implements DataServicePeli {

    private String archivo;
    public CsvReaderPeli(String csvFile) {
        archivo = csvFile;
    }

    @Override
    public List<Pelicula> findAll() {
        var salida = new ArrayList<Pelicula>();

        try( BufferedReader br = new BufferedReader(new FileReader( new File(archivo) ))){
            var contenido = br.lines();

            contenido.forEach(line -> {
                String[] lineArray = line.split(",");
                Pelicula peli = new Pelicula();
                peli.setId(Integer.parseInt(lineArray[0]));
                peli.setTitulo(lineArray[1]);
                peli.setAño(Integer.parseInt(lineArray[2]));
                peli.setDirector(lineArray[3]);
                peli.setDescripcion(lineArray[4]);
                peli.setGenero(lineArray[5]);
                peli.setFoto(lineArray[6]);
                peli.setOwnerID(Integer.parseInt(lineArray[7]));
                salida.add(peli);
            });

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return salida;
    }

}
