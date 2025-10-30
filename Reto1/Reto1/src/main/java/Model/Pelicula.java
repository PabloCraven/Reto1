package Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pelicula {

    private Integer id;
    private String titulo;
    private Integer año;
    private String director;
    private String descripcion;
    private String genero;
    private String foto;
    private Integer OwnerID;
}
