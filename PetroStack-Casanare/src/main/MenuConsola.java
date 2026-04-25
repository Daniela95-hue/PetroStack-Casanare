package main;

import logica.GestorInspecciones;
import modelo.EventoInspeccion;
import modelo.TipoEvento;

import java.time.LocalDateTime;
import java.util.Scanner;

public class MenuConsola {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GestorInspecciones gestor = new GestorInspecciones();
        int opcion = 0;

        while (opcion != 7) {

            System.out.println("\n1. Registrar evento");
            System.out.println("2. Ver último");
            System.out.println("3. Retirar");
            System.out.println("4. Listar");
            System.out.println("5. Tamaño");
            System.out.println("7. Salir");

            System.out.print("Opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Ingrese un número válido");
                continue;
            }

            switch (opcion) {

                case 1:
                    System.out.print("Código pozo: ");
                    String codigo = sc.nextLine();

                    System.out.print("Municipio: ");
                    String municipio = sc.nextLine();

                    System.out.print("Descripción: ");
                    String desc = sc.nextLine();

                    TipoEvento tipo = TipoEvento.FUGA;

                    EventoInspeccion evento = new EventoInspeccion(
                            (int)(Math.random() * 1000),
                            codigo,
                            municipio,
                            tipo,
                            desc,
                            LocalDateTime.now()
                    );

                    gestor.registrarEvento(evento);
                    break;

                case 2:
                    gestor.verUltimo();
                    break;

                case 3:
                    gestor.retirar();
                    break;

                case 4:
                    gestor.listar();
                    break;

                case 5:
                    gestor.tamaño();
                    break;

                case 7:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }
        }

        sc.close();
    }
}