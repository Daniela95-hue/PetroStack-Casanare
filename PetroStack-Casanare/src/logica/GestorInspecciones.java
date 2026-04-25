package logica;

import estructura.PilaEventos;
import modelo.EventoInspeccion;

public class GestorInspecciones {

    private PilaEventos pila;

    public GestorInspecciones() {
        pila = new PilaEventos(100);
    }

    public void registrarEvento(EventoInspeccion e) {
        pila.push(e);
        System.out.println("Evento guardado");
    }

    public void verUltimo() {
        EventoInspeccion e = pila.peek();
        if (e != null) {
            System.out.println(e);
        } else {
            System.out.println("No hay eventos");
        }
    }

    public void retirar() {
        EventoInspeccion e = pila.pop();
        if (e != null) {
            System.out.println("Retirado: " + e);
        }
    }

    public void listar() {
        pila.mostrar();
    }

    public void tamaño() {
        System.out.println("Total: " + pila.size());
    }
}