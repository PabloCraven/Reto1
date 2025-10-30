package vista;

import Model.Pelicula;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.MalformedURLException;

public class Detalle extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JLabel Id;
    private JLabel titulo;
    private JLabel año;
    private JLabel director;
    private JLabel descripcion;
    private JLabel genero;
    private JLabel foto;

    public Detalle( Pelicula peli) {
        setContentPane(contentPane);
        getRootPane().setDefaultButton(buttonOK);

        this.setTitle("Detalle: " + peli.getTitulo());

        Id.setText(String.valueOf(peli.getId()));
        titulo.setText(peli.getTitulo());
        año.setText(String.valueOf(peli.getAño()));
        director.setText(peli.getDirector());
        genero.setText(peli.getGenero());

        descripcion.setText("<html><p style=\"width:300px\">" + peli.getDescripcion() + "</p></html>");

        foto.setText(peli.getFoto());

        buttonOK.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onOK();
            }
        });

        buttonCancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        });

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

        contentPane.registerKeyboardAction(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);

        this.pack();
    }

    private void onOK() {
        dispose();
    }

    private void onCancel() {
        dispose();
    }
}
