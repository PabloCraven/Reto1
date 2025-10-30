package vista;

import Data.CsvReaderUser;
import Data.DataServicePeli;
import Data.DataServiceUser;
import Model.Pelicula;
import Model.Usuario;
import Model.sesion;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Login extends JFrame {
    private JPanel Contentpanel;
    private JButton IniciarSesion;
    private JTextField Usuario;
    private JPasswordField passwordField1;
    private JLabel respuesta;


    public void start(){this.setVisible(true);}
    public Login(DataServiceUser user,  DataServicePeli peli) {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Peliculas");
        this.setResizable(false);
        this.setSize(800, 600);
        this.setLocationRelativeTo(null);
        this.setContentPane(Contentpanel);

        IniciarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean usuarioValido = false;
                DataServiceUser ds = new CsvReaderUser("usuarios.csv");
                ArrayList<Usuario> listaUsuario = ds.findAll();
                for(Usuario u : listaUsuario){
                    if (u.getCorreo().equals(Usuario.getText())&& u.getContraseña().equals(passwordField1.getText())) {
                        respuesta.setText("Usuario Logueado");
                        usuarioValido = true;
                        sesion.Id = u.getId();
                        new Principal(peli).start();
                        dispose();
                        break;
                    }else {
                        respuesta.setText("Usuario Incorrecto");
                    }
                }
            }
        });
    }
}
