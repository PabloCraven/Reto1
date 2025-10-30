import Data.CsvReaderPeli;
import Data.CsvReaderUser;
import Data.DataServicePeli;
import Data.DataServiceUser;
import vista.Login;

public class Main {
    public static void main(String[] args) {
        DataServiceUser ds = new CsvReaderUser("usuarios.csv");
        DataServicePeli dp = new CsvReaderPeli("peliculas.csv");
        (new Login(ds, dp)).start();



    }
}
