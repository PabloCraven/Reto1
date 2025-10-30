package vista;

import Data.CsvReaderPeli;
import Model.sesion;

import javax.swing.*;
import java.awt.event.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Añadir extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JTextField TItulo;
    private JTextField director;
    private JTextField descripcion;
    private JTextField genero;
    private JTextField id;
    private JTextField año;
    private JTextField foto;


    public void start(){this.setVisible(true);}
    public Añadir() {
        setContentPane(contentPane);
        setModal(true);
        this.setSize(800, 600);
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

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("peliculas.csv", true))) {

            String[] datos = {
                    String.valueOf(id.getText()),
                    TItulo.getText(),
                    año.getText(),
                    director.getText(),
                    descripcion.getText(),
                    genero.getText(),
                    foto.getText(),
                    String.valueOf(sesion.Id)
            };

            String lineaCSV = String.join(",", datos);
            bw.newLine();
            bw.write(lineaCSV);


        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error al guardar la película: " + e.getMessage(),
                    "Error de Archivo",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        dispose();
    }

    private void onCancel() {
        // add your code here if necessary
        dispose();
    }

    public static void main(String[] args) {
        Añadir dialog = new Añadir();
        dialog.pack();
        dialog.setVisible(true);
        System.exit(0);
    }
}
