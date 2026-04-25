package estructura;

import modelo.EventoInspeccion;

public class PilaEventos {

    private EventoInspeccion[] datos;
    private int tope;

    public PilaEventos(int capacidad) {
        datos = new EventoInspeccion[capacidad];
        tope = -1;
    }

    public void push(EventoInspeccion e) {
        if (tope < datos.length - 1) {
            datos[++tope] = e;
        } else {
            System.out.println("Pila llena");
        }
    }

    public EventoInspeccion pop() {
        if (tope >= 0) {
            return datos[tope--];
        }
        System.out.println("Pila vacía");
        return null;
    }

    public EventoInspeccion peek() {
        if (tope >= 0) {
            return datos[tope];
        }
        return null;
    }

    public int size() {
        return tope + 1;
    }

    public void mostrar() {
        if (tope == -1) {
            System.out.println("No hay eventos");
            return;
        }
        for (int i = tope; i >= 0; i--) {
            System.out.println(datos[i]);
        }
    }
}