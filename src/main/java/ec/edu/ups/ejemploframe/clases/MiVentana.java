/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.ejemploframe.clases;

import java.awt.Frame;

/**
 *
 * @author USUARIO
 */
public class MiVentana extends Frame{
    public MiVentana(String titulo){
        this.setTitle(titulo);
        this.setVisible(true);   
    }
    
    public MiVentana(String titulo, int ancho, int alto){
        this(titulo);
        this.setSize(ancho, alto);
    }
    
    public MiVentana(){
        this("Mi Ventana", 600, 400);
    }
}