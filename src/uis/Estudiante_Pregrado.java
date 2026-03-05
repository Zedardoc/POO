/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uis;

/**
 *
 * @author hazzad
 */
public class Estudiante_Pregrado extends Estudiante{

    public Estudiante_Pregrado(String nombre, String apellido, int edad) {
        super(nombre, apellido, edad);
    }
    
    @Override
    void Saludar() {
        System.out.println("Hola, soy "+ this.getNombre() + this.getApellido() + ", estoy en un programa de pregrado");
    }
    
}
