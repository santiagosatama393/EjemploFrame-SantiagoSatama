/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.ups.ejemploframe;

import ec.edu.ups.ejemploframe.clases.EsquemaRaton;
import ec.edu.ups.ejemploframe.clases.InterrupcionesDeAccion;
import ec.edu.ups.ejemploframe.clases.InterrupcionesDeElemento;
import ec.edu.ups.ejemploframe.clases.InterrupcionesDeEnfoque;
import ec.edu.ups.ejemploframe.clases.InterrupcionesDeRaton;
import ec.edu.ups.ejemploframe.clases.InterrupcionesDeTeclado;
import ec.edu.ups.ejemploframe.clases.InterrupcionesDeVentana;
import ec.edu.ups.ejemploframe.clases.MiVentana;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.Point;
import java.awt.TextField;
import java.awt.*;

/**
 *
 * @author SantiagoSatama
 */
public class EjemploFrame {

    public static void main(String[] args) {
        Frame miVentana = new Frame();
        miVentana.setSize(600, 400);
        miVentana.setTitle("Mi ventana de ejemplo");
        miVentana.setVisible(true);
        MiVentana v1 = new MiVentana();
        MiVentana v2 = new MiVentana("Ventana2");
        MiVentana v3 = new MiVentana("Ventana3", 400, 200);
        
        //FRAME CON POSICIONAMIENTO
        Frame miMarco = new Frame();    
        miMarco.setSize(600, 400);
        miMarco.setTitle("Mi ventana de ejemplo");
        miMarco.setLocation(new Point(100, 220));
        miMarco.setVisible(true);
        
        //VENTANA CON BOTON SIN PANEL
        Frame miVentana2 = new Frame();    
        Button botonHola = new Button("Hola");
        miVentana2.setSize(400, 200);
        miVentana2.setTitle("Ventana con boton");
        miVentana2.setVisible(true);
        miVentana2.add(botonHola);
        
        //FLOWLAYOUT
        Frame miVentana3 = new Frame();
        Panel miPanel2 = new Panel();
        Button botonArea = new Button("Calcualr area");
        Button botonPerimetro = new Button("Calcualr perimetro");
        Button botonSuma = new Button("Calcualr suma");
        Button botonResta = new Button("Calcualr resta");
        miVentana3.setSize(600, 200);
        miVentana3.setTitle("VENTANA CON BOTONES");
        miVentana3.setVisible(true);
        miVentana3.add(miPanel2);
        FlowLayout posicionamientoSecuencial = new FlowLayout(FlowLayout.RIGHT);
        miPanel2.setLayout(posicionamientoSecuencial);
        miPanel2.add(botonArea);
        miPanel2.add(botonPerimetro);
        miPanel2.add(botonSuma);
        miPanel2.add(botonResta);

        //BORDER LAYOUT
        Frame miMarco1 = new Frame();
        Panel panelMenuNorte = new Panel();
        Panel panelGeneral = new Panel();
        BorderLayout puntosCardinales = new BorderLayout();
        FlowLayout opcionesMenu = new FlowLayout();
        Button botonOpcion1 = new Button("Opción 1");
        Button botonOpcion2 = new Button("Opción 2");
        Button botonOpcion3 = new Button("Opción 3");
        Button botonSur = new Button("Sur");
        Button botonEste = new Button("Este");
        Button botonOeste = new Button("Oeste");
        Button botonCentro = new Button("Centro");
        panelGeneral.setLayout(puntosCardinales);
        panelMenuNorte.setLayout(opcionesMenu);
        miMarco1.add(panelGeneral);
        panelGeneral.add(panelMenuNorte, BorderLayout.NORTH);
        panelMenuNorte.add(botonOpcion1);
        panelMenuNorte.add(botonOpcion2);
        panelMenuNorte.add(botonOpcion3);
        panelGeneral.add(botonSur, BorderLayout.SOUTH);
        panelGeneral.add(botonEste, BorderLayout.EAST);
        panelGeneral.add(botonOeste, BorderLayout.WEST);
        panelGeneral.add(botonCentro, BorderLayout.CENTER);
        miMarco1.setSize(400, 150);
        miMarco1.setTitle("Ventana con BorderLayout");
        miMarco1.setVisible(true);
        
        //ETIQUETA
        Frame miMarco2 = new Frame();
        Label titulo = new Label("Notas de matematicas");
        
        miMarco2.add(titulo);
        miMarco2.setSize(200, 100);
        miMarco2.setTitle("Ventana con etiqueta");
        miMarco2.setVisible(true);
        
        //CAMPOS DE TEXTO
        Frame miMarco3 = new Frame();
        Panel entradaDeDatos = new Panel(new FlowLayout());
        TextField  Nombre = new TextField(15);
        TextField  Apellidos = new TextField(60);
        TextField  Nacionalidad = new TextField("Española", 15);
        
        entradaDeDatos.add(Nombre);
        entradaDeDatos.add(Apellidos);
        entradaDeDatos.add(Nacionalidad);
        
        miMarco3.add(entradaDeDatos);
        miMarco3.setSize(500, 130);
        miMarco3.setTitle("Ventana con campos de texto");
        miMarco3.setVisible(true);
        
        //MOUSELISTENER
        Frame miVentana4 = new Frame("Esquema de eventos");
        Panel miPanel = new Panel();
        Button botonHola1 = new Button("Saludo");
        Button botonAdios = new Button("Despedida");
        miPanel.add(botonHola1);
        miPanel.add(botonAdios);
        miVentana4.add(miPanel);
        miVentana4.setSize(200, 100);
        miVentana4.setVisible(true);
        botonHola1.addMouseListener(new EsquemaRaton());
        botonAdios.addMouseListener(new EsquemaRaton());
        
        //MOUSEADAPTER
        final int NUM_OPCIONES = 12;
        Label mensaje = new Label("Mensaje asociado al botón pulsado");
        Button[] botones = new Button[NUM_OPCIONES];
        for (int i = 0; i < NUM_OPCIONES; i++) {
        botones[i] = new Button("Opcion " + i);
        if (i < 10) {
        botones[i].setName("0" + i);
        } else {
        botones[i].setName(String.valueOf(i));
        }
        }
        Frame miVentana5 = new Frame("Prueba eventos de raton");
        Panel panelPrincipal = new Panel(new GridLayout(NUM_OPCIONES + 1, 1));
        panelPrincipal.add(mensaje);
        for (int i = 0; i < NUM_OPCIONES; i++) {
        panelPrincipal.add(botones[i]);
        }
        miVentana5.add(panelPrincipal);
        miVentana5.setSize(400, 600);
        miVentana5.setVisible(true);
        for (int i = 0; i < NUM_OPCIONES; i++) {
        botones[i].addMouseListener(new InterrupcionesDeRaton(mensaje));
        }

        //KEYADAPTER
        Frame miVentana6 = new Frame("Prueba eventos de raton");
        Panel miPanel1 = new Panel();
        Button boton1 = new Button("Silencio");
        Button boton2 = new Button("Máquina de escribir");
        miPanel1.add(boton1);
        miPanel1.add(boton2);
        miVentana6.add(miPanel1);
        miVentana6.setSize(400, 400);
        miVentana6.setVisible(true);
        boton2.addKeyListener(new InterrupcionesDeTeclado());
        
        //WINDOWLISTENER
        Frame miVentana7 = new Frame("Prueba eventos de ventana");
        miVentana7.setSize(200, 100);
        miVentana7.setVisible(true);
        Frame otraVentana = new Frame("Prueba eventos de ventana");
        otraVentana.setSize(100, 50);
        otraVentana.setLocation(200, 0);
        otraVentana.setVisible(true);
        miVentana7.addWindowListener(new InterrupcionesDeVentana());
        otraVentana.addWindowListener(new InterrupcionesDeVentana());
        
        //ACTIONLISTENER
        Frame miVentana8 = new Frame("Prueba eventos de acción");
        Panel miPanel3 = new Panel(new GridLayout(3, 1));
        Button boton = new Button("Etiqueta del boton");
        TextField campoDeTexto = new TextField("Texto del campo 8");
        List lista = new List(3);
        lista.add("Opcion 1 de la lista");
        lista.add("Opcion 2 de la lista");
        lista.add("Opcion 3 de la lista");
        lista.add("Opcion 4 de la lista");
        miPanel3.add(boton);
        miPanel3.add(campoDeTexto);
        miPanel3.add(lista);
        boton.addActionListener(new InterrupcionesDeAccion());
        campoDeTexto.addActionListener(new InterrupcionesDeAccion());
        lista.addActionListener(new InterrupcionesDeAccion());
        miVentana8.add(miPanel3);
        miVentana8.setSize(400, 200);
        miVentana8.setVisible(true);
        
        //FOCUSLISTENER
        Frame miVentana9 = new Frame("Prueba eventos de enfoque");
        Panel miPanel4 = new Panel();
        Button boton3 = new Button("Componente 1");
        Button boton4 = new Button("Componente 2");
        miPanel4.add(boton3);
        miPanel4.add(boton4);
        miVentana9.add(miPanel4);
        miVentana9.setSize(300, 200);
        miVentana9.setVisible(true);
        boton4.addFocusListener(new InterrupcionesDeEnfoque());
        
        //ITEMLISTENER
        Frame miVentana10 = new Frame("Prueba eventos de elemento");
        Panel miPanel5 = new Panel(new GridLayout(4, 1));
        Checkbox diesel = new Checkbox("Diesel", true);
        Checkbox farosXenon = new Checkbox("Faros de Xenon", false);
        Checkbox llantasAleacion = new Checkbox("Llantas de aleacion", false);
        Checkbox pinturaMetalizada = new Checkbox("Pintura Metalizada", true);
        miPanel5.add(diesel);
        miPanel5.add(farosXenon);
        miPanel5.add(llantasAleacion);
        miPanel5.add(pinturaMetalizada);
        diesel.addItemListener(new InterrupcionesDeElemento());
        farosXenon.addItemListener(new InterrupcionesDeElemento());
        llantasAleacion.addItemListener(new InterrupcionesDeElemento());
        pinturaMetalizada.addItemListener(new InterrupcionesDeElemento());
        miVentana10.add(miPanel5);
        miVentana10.setSize(400, 200);
        miVentana10.setVisible(true);
        
    }
        
    }

