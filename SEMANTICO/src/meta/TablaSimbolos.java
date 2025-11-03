/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package meta;

import java.util.HashMap;
import java.util.Map;
import javax.swing.JTextArea;

/**
 *
 * @author pamef
 */
public class TablaSimbolos {
    public static class Simbolo {
        public String nombre;
        public String tipo;
        public String ambito;
        public String valor;  // Nuevo campo para el valor

        public Simbolo(String nombre, String tipo, String ambito, String valor) {
            this.nombre = nombre;
            this.tipo = tipo;
            this.ambito = ambito;
            this.valor = valor;
        }
        
        public String getNombre() {
            return nombre;
        }
        
        public String getTipo() {
            return tipo;
        }

        public String getAmbito() {
            return ambito;
        }

        public String getValor() {
            return valor;
        }

        @Override
        public String toString() {
            return "Nombre: " + nombre + ", Tipo: " + tipo + ", Ambito: " + ambito + ", Valor: " + valor;
        }
    }

    private final Map<String, Simbolo> simbolos;

    public TablaSimbolos() {
        simbolos = new HashMap<>();
    }
    
    public boolean agregarSimbolo(String nombre, String tipo, String ambito, String valor) {
        if (simbolos.containsKey(nombre)) {
            return false; // Error: Símbolo ya definido
        }
        simbolos.put(nombre, new Simbolo(nombre, tipo, ambito, valor));
        return true;
    }

    public boolean agregarSimboloPRUEBA(String nombre, String tipo, String ambito, String valor) {
        String clave = ambito + ":" + nombre;
        if (simbolos.containsKey(clave)) {
            return false; // Error: Símbolo ya definido
        }
        simbolos.put(clave, new Simbolo(nombre, tipo, ambito, valor));
        return true;
    }
    
    public Simbolo buscarSimbolo(String nombre) {
        return simbolos.get(nombre);
    }

    public Simbolo buscarSimboloPRUEBA(String nombre, String ambito) {
        String clave = ambito + ":" + nombre;
        return simbolos.get(clave);
    }

    public void mostrarSimbolos() {
        if (simbolos.isEmpty()) {
            System.out.println("La tabla de símbolos está vacía.");
        } else {
            Map<String, StringBuilder> agrupadosPorAmbito = new HashMap<>();

            // Agrupar por ámbito
            for (Simbolo simbolo : simbolos.values()) {
                agrupadosPorAmbito
                    .computeIfAbsent(simbolo.getAmbito(), k -> new StringBuilder())
                    .append(simbolo).append("\n");
            }

            // Imprimir cada ámbito
            agrupadosPorAmbito.forEach((ambito, simbolosTexto) -> {
                System.out.println("Ámbito: " + ambito);
                System.out.println(simbolosTexto);
            });
        }
    }
    
    public boolean actualizarValor(String nombre, String valor, String ambito) {
        Simbolo simbolo = buscarSimboloPRUEBA(nombre, ambito);
        if (simbolo != null) {
            simbolo.valor = valor;
            return true;
        }
        return false; // No se encontró el símbolo
    }

    public void mostrarSimbolosPantalla(JTextArea txtResultadoSemTS) {
        // Limpiar el JTextArea antes de agregar nuevos contenidos
        txtResultadoSemTS.setText("");
        txtResultadoSemTS.setText("****** Tabla de Simbolos ******\n");

        if (simbolos.isEmpty()) {
            txtResultadoSemTS.append("La tabla de símbolos está vacía.\n");
        } else {
            Map<String, StringBuilder> agrupadosPorAmbito = new HashMap<>();

            // Agrupar por ámbito
            for (Simbolo simbolo : simbolos.values()) {
                agrupadosPorAmbito
                        .computeIfAbsent(simbolo.getAmbito(), k -> new StringBuilder())
                        .append(simbolo).append("\n");
            }

            // Imprimir cada ámbito en el JTextArea
            agrupadosPorAmbito.forEach((ambito, simbolosTexto) -> {
                txtResultadoSemTS.append("Ámbito: " + ambito + "\n");
                txtResultadoSemTS.append(simbolosTexto.toString() + "\n");
            });
        }
    }

}
