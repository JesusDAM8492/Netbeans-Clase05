/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package local.ejemplo2;

//import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.FlatDarculaLaf;
/**
 *
 * @author jesus
 */
public class Ejemplo2 {

    public static void main(String[] args) {
        int contador = 0;
        System.out.println("Hello World!");
        System.out.println("Hello World!");
        System.out.println("Hello World!"+ contador++);
        System.out.println("Hello World!"+ contador++);
        System.out.println("Hello World!"+ contador++);
        System.out.println("Hello World!"+ contador++);
        System.out.println("Hello World!"+ contador++);
        System.out.println("Hello World!");
        System.out.println("Hello World!" + contador++);
        System.out.println("Hello World!" + contador++);
        System.out.println("Hello World!" + contador++);
        System.out.println("Hello World!" + contador++);
        System.out.println("Hello World!" + contador++);
        
       // FlatLightLaf.setup();
        FlatDarculaLaf.setup();
        
        java.awt.EventQueue.invokeLater(() -> new Ventana().setVisible(true));
    
    }
}
