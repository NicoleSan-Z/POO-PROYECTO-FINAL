/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto.pkgfinal.poo;

/**
 *
 * @author Nicole
 */
public class PROYECTOFINALPOO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SistemaHotel sistema = new SistemaHotel();
        
        // Crear y mostrar la ventana de login
        javax.swing.SwingUtilities.invokeLater(new java.lang.Runnable() {
            public void run() {
                new InterfazLogin(sistema).setVisible(true);
            }
        });
    }
    
}
