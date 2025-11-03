/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package meta;

import java.io.File;
import jflex.Main;
/**
 *
 * @author brand
 */
import jflex.Main;

public class Meta {
    public static void main(String[] args) {
        String ruta = "C:/Users/pamef/OneDrive/Documentos/NetBeansProjects/Meta/Meta/src/meta/Lexer.flex";
        generarLexer(ruta);
    }

    public static void generarLexer(String ruta) {
        // Create a String array as required by jflex.Main.generate
        String[] flexFile = {ruta};
        
        try {
            Main.generate(flexFile); // Pass the String array
        } catch (Exception e) {
            e.printStackTrace(); // Handle any potential exceptions
        }
    }
}


