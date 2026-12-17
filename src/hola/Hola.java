/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hola;

/**
 *
 * @author luis
 */
public class Hola {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Estudiambre a1= new Estudiambre();
        a1.nombre="Mario";
         a1.apellido="palma";
        a1.cedula=1234567899;
         // a1.imprimir();
          
          Maestro m1=new Maestro();
          m1.nombre="alicia";
          m1.sueldo= 58;   
          m1.tlf=1234567890; 
        m1.cedula=1234567899;
          m1.imprimir();
          
          
    }
    
}
