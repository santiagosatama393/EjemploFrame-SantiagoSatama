/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.ejemploframe.clases;

import java.awt.Color;
import java.awt.Frame;
import java.awt.event.*;

/**
 *
 * @author USUARIO
 */
public class EsquemaRaton implements MouseListener {
    @Override
    public void mouseClicked(MouseEvent evento) {
        Frame miVentana = new Frame();
        miVentana.setSize(600, 400);
        miVentana.setTitle("Mi ventana de ejemplo");
        miVentana.setVisible(true);
        
    }
    @Override
    public void mousePressed(MouseEvent evento) {
    }
    @Override
    public void mouseReleased(MouseEvent evento) {
    }
    @Override
    public void mouseEntered(MouseEvent evento) {
    evento.getComponent().setBackground(Color.red);
    }
    @Override
    public void mouseExited(MouseEvent evento) {
    evento.getComponent().
    setBackground(Color.gray);
    }
}