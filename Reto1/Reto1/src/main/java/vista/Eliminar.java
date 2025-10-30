package vista;

import Data.CsvReaderPeli;
import Model.Pelicula;
import Model.sesion;

import javax.swing.*;
import java.awt.event.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;


public class Eliminar extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JTextField titulo;
    public void start(){this.setVisible(true);}
    public Eliminar() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);

        buttonOK.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    onOK();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        buttonCancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        });

        // call onCancel() when cross is clicked
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

        // call onCancel() on ESCAPE
        contentPane.registerKeyboardAction(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
    }

    private void onOK() throws IOException {
        CsvReaderPeli cs = new CsvReaderPeli("peliculas.csv");
        ArrayList<Pelicula> peliculas = (ArrayList<Pelicula>) cs.findAll();
        BufferedWriter bw = new BufferedWriter(new FileWriter("peliculas.csv", true));
        for (Pelicula p : peliculas) {
            if (!p.getTitulo().contains(titulo.getText())) {
                bw.write(p.getId()+","+p.getTitulo()+","+p.getAño()+","+p.getDirector()+","+p.getDescripcion()+","+p.getGenero()+","+p.getFoto()+","+ p.getOwnerID());
                bw.newLine();
            }
        }
        dispose();
    }

    private void onCancel() {
        // add your code here if necessary
        dispose();
    }

    public static void main(String[] args) {
        Eliminar dialog = new Eliminar();
        dialog.pack();
        dialog.setVisible(true);
        System.exit(0);
    }
}
