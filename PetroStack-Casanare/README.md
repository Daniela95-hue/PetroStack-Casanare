PetroStack Casanare
Astrid Daniela Jaramillo Madrid
1116785481
Asignatura: Algoritmos II

// Descripción del caso//
Este proyecto consiste en el desarrollo de una aplicación en Java para gestionar eventos de inspección en pozos petroleros. Durante los turnos de trabajo, se registran eventos como fugas, mantenimientos y lecturas de presión, los cuales deben ser gestionados de manera organizada.
El sistema permite registrar, consultar, eliminar y listar eventos, facilitando el control de la información generada en campo.

//Uso de Pila//
Utilicé una estructura de datos tipo pila debido a que el sistema requiere manejar los eventos bajo el principio LIFO (Last In, First Out). Esto significa que el último evento registrado es el primero en ser atendido.
En el contexto del problema, esto tiene sentido porque los eventos más recientes suelen ser los más importantes o urgentes. Por esta razón, la pila permite una gestión eficiente y coherente con la lógica del sistema.

//Funciones//
1.Registrar eventos de inspección
2.Consultar el último evento registrado
3.Retirar eventos
4.Listar todos los eventos
5.Consultar el tamaño de pila

Para ejecutar el código, nos metemos en la carpeta main luego menuConsola, de ahi le damos a la flechita de arriba  la cual hace que el codigo corra, luego nos aparece el menú de opciones,ponemos por ejemplo 1, de ahi se registra ejemplo (02,05) y en la opcion 2 nos muestra el ultimo dato que pusimos,en el 3 , nos deja retirar el evnto,en el 4 nos muestra todos los eventos registrados,