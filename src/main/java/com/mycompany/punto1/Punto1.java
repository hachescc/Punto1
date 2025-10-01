/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.punto1;
import javax.swing.JOptionPane;
import ContadorNumero.ContadorNumero;
        
/**
 *
 * @author hugo_ale.chavarro
 */
public class Punto1 {

    public static void main(String[] args) {
        String input = JOptionPane.showInputDialog("Por favor, ingrese un número entero:");

        int numeroIngresado = Integer.parseInt(input);

        ContadorNumero miContador = new ContadorNumero(numeroIngresado);

        int cantidadDigitos = miContador.contarDigitos();

        JOptionPane.showMessageDialog(null, "El número " + numeroIngresado + " tiene " + cantidadDigitos + " dígito(s).");
    }
}