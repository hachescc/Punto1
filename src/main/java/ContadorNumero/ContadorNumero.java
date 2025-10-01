/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ContadorNumero;

/**
 *
 * @author hugo_ale.chavarro
 */
public class ContadorNumero {
    private int numero;

    public ContadorNumero(int numero) {
        this.numero = numero;
    }

    public int contarDigitos() {
        if (this.numero == 0) {
            return 1;
        }

        int contador = 0;
        int num = this.numero;

        if (num < 0) {
            num = -num;
        }

        while (num > 0) {
            num = num / 10;
            contador++;
        }
        
        return contador;
    }
}