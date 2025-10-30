package vista;

import Context.ContextService;
import Data.CsvReaderPeli;
import Data.DataServicePeli;
import Model.Pelicula;
import Model.sesion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Principal extends JFrame {
    private JPanel panelprinci;
    private JTable table1;
    private JButton Añadir;
    private JButton Eliminar;
    DataServicePeli dp = new CsvReaderPeli("peliculas.csv");
    ArrayList<Pelicula> listapeliculas = (ArrayList<Pelicula>) dp.findAll();

    public void start(){this.setVisible(true);}
    public Principal(DataServicePeli peli) {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Peliculas");
        this.setResizable(false);
        this.setSize(800, 600);
        this.setLocationRelativeTo(null);
        this.setContentPane(panelprinci);

        var modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Titulo");
        modelo.addColumn("Año");
        modelo.addColumn("Director");
        modelo.addColumn("Descripcion");
        modelo.addColumn("Genero");
        modelo.addColumn("Foto");
        table1.setModel(modelo);

        loadDataTable();
        table1.getSelectionModel().addListSelectionListener((e) -> {

            if (!e.getValueIsAdjusting()) {


                int viewRow = table1.getSelectedRow();


                if (viewRow >= 0) {
                    int cuenta = -1;
                    Pelicula pel = new Pelicula();
                    for (Pelicula p : listapeliculas) {
                        if (sesion.Id.equals(p.getOwnerID())) {
                            cuenta++;
                            if (cuenta == table1.getSelectedRow()) {
                                pel = p;
                            }
                        }
                    }


                    Detalle dialogoDetalle = new Detalle(pel);
                    dialogoDetalle.setVisible(true);
                }
            }
        });

        Añadir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Añadir añadir = new Añadir();
                añadir.start();

            }
        });
        Eliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Eliminar aEliminar = new Eliminar();
                aEliminar.start();
            }
        });

    }
    private void loadDataTable() {
        DefaultTableModel modelo = (DefaultTableModel) table1.getModel();

        modelo.setRowCount(0);
        listapeliculas.forEach( (j)->{
            if (sesion.Id.equals(j.getOwnerID())) {
                var fila = new Object[]{j.getId(), j.getTitulo(), j.getAño(), j.getDirector(), j.getDescripcion(), j.getGenero(), j.getFoto()};
                modelo.addRow(fila);
            }
        });
    }
}
