/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prueba_java_2;

import javax.swing.JOptionPane;

/**
 *
 * @author B17-10207-017
 */
public class Prueba_Java_2 {

    public static void main (String [] args) {
// definición de cada una de las variables
 int a = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el valor de a:"));
 int b = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el valor de b:"));
 int c = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el valor de c:"));
 int d = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el valor de d:"));
 int e = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el valor de e:"));
    boolean condition = true;
System.out.println("Valor de a inicial = "+ a);
JOptionPane.showMessageDialog(null,"valor inicial de a" + a);
 // operador de pre-incremento
 // a = a+1 y entonces c = a;
 c = ++a - --d;
System.out.println("Valor de c preincremento(++a) = " + c);
JOptionPane.showMessageDialog(null,"valor de preincremento(++a)" + c);
 // operador de post-incremento
 // c=b entonces b=b+1 (b pasa a ser 11)
 c = b++ * ++a;
 System.out.println("Valor de c postincremento(b++) = " + c);
 JOptionPane.showMessageDialog(null,"valor de postincremento(b++)" + c);
 // operador de pre-decremento
 // d=d-1 entonces c=d
 c = --d / e--;
System.out.println("Valor de c predecremento (--d) = " + c);
JOptionPane.showMessageDialog(null,"valor depredecremento (--d)" + c);
 // operador de post-decremento
 // c=e entonces e=e-1 (e pasa aser 39)
 c = e-- + ++a;
System.out.println("Valor de c postdecremento(e--) = " + c);
JOptionPane.showMessageDialog(null,"valor de postdecremento (e--)" + c);

 // Operador lógico not
 
System.out.println("Valor de !condition =" + !condition);
        Boolean condicion = true;
JOptionPane.showMessageDialog(null,"valor de !condicion = " + !condicion );
String resumen = "VALORES FINALES:\n"
                + "a = " + a + "\n"
                + "b = " + b + "\n"
                + "c = " + c + "\n"
                + "d = " + d + "\n"
                + "e = " + e + "\n"
                + "condition = " + condition;
        
        JOptionPane.showMessageDialog(null, resumen);



    }
}
