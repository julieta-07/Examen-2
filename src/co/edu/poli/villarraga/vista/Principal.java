package co.edu.poli.villarraga.vista;

import co.edu.poli.villarraga.modelo.Camion;
import co.edu.poli.villarraga.modelo.Encargado;
import co.edu.poli.villarraga.modelo.MediosTransporte;
import co.edu.poli.villarraga.servicios.ImplementacionOperacionCRUD;
import co.edu.poli.villarraga.servicios.OperacionArchivo;
import co.edu.poli.villarraga.servicios.OperacionCRUD;

import java.util.Scanner;


public class Principal {

    public static final String VERSION = "Exámen dia 13 de Abril del 2026";

    // quemados
    private static final Encargado[] ENCARGADOS = {
        new Encargado("E001", "Carlos Ramirez",  "C1-2345678"),
        new Encargado("E002", "Maria Lopez",     "B2-9876543"),
        new Encargado("E003", "Juan Perez",      "C2-1122334")
    };

    public static void main(String[] args) {

        OperacionCRUD crud = new ImplementacionOperacionCRUD();
        OperacionArchivo archivo = (OperacionArchivo) crud;

        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        System.out.println("=================================================");
        System.out.println(" MEDIOS DE TRANSPORTE");
        System.out.println(" VERSION: " + VERSION);
        System.out.println("=================================================");

        while (!salir) {

            System.out.println("\n--------------- MENU ---------------");
            System.out.println("1. Crear Camion");
            System.out.println("2. Listar todos los medios de transporte");
            System.out.println("3. Listar un  medio de transporte especifico");
            System.out.println("4. Modificar un  medio de transporte");
            System.out.println("5. Eliminar un objeto");
            System.out.println("6. Guardar en archivo(serializar)");
            System.out.println("7. Leer archivo(deserializar)");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opcion: ");

            String opcion = scanner.nextLine().trim();

            // 1 CREAR
            if (opcion.equals("1")) {
                System.out.print("ID: ");
                String id = scanner.nextLine();

                System.out.print("Marca: ");
                String marca = scanner.nextLine();

                System.out.print("Modelo: ");
                String modelo = scanner.nextLine();

                System.out.print("Capacidad: ");
                int capacidad = Integer.parseInt(scanner.nextLine());

                System.out.print("Mercancia (ligera / pesada / perecedera): ");
                String mercancia = scanner.nextLine().trim();

                System.out.println("Seleccione encargado:");
                for (int i = 0; i < ENCARGADOS.length; i++) {
                    System.out.println("  " + (i + 1) + ". " + ENCARGADOS[i].getNombre()
                            + " - Licencia: " + ENCARGADOS[i].getLicencia());
                }
                System.out.print("Encargado (1-3): ");
                int opEnc = Integer.parseInt(scanner.nextLine().trim());
                if (opEnc < 1 || opEnc > 3) opEnc = 1;
                Encargado encargado = ENCARGADOS[opEnc - 1];

                Camion camion = new Camion(id, marca, modelo, capacidad, encargado, mercancia);

                System.out.println(crud.crear(camion));
            }

            // 2 LISTAR TODOS
            else if (opcion.equals("2")) {
                MediosTransporte[] lista = crud.leertodos();

                System.out.println("\n------ LISTA DE MEDIOS DE TRANSPORTE ------");

                boolean hayDatos = false;

                for (MediosTransporte m : lista) {
                    if (m != null) {
                        System.out.println(m);
                        hayDatos = true;
                    }
                }

                if (!hayDatos) {
                    System.out.println("No hay medios de transporte registrados.");
                }
            }

            // 3 LISTAR UNO
            else if (opcion.equals("3")) {
                System.out.print("Ingrese ID: ");
                String id = scanner.nextLine();

                MediosTransporte objeto = crud.leeruno(id);

                if (objeto != null) {
                    System.out.println(objeto);
                } else {
                    System.out.println("Medio de transporte no encontrado.");
                }
            }

            // 4 MODIFICAR
            else if (opcion.equals("4")) {
                System.out.print("ID actual: ");
                String idViejo = scanner.nextLine();         

                System.out.print("Nuevo ID: ");
                String nuevoId = scanner.nextLine();        
            }

            // 5 ELIMINAR
            else if (opcion.equals("5")) {
                System.out.print("ID a eliminar: ");
                String id = scanner.nextLine();

                MediosTransporte eliminado = crud.eliminar(id);

                if (eliminado != null) {
                    System.out.println("Eliminado: " + eliminado);
                } else {
                    System.out.println("No encontrado.");
                }
            }

            // 6 GUARDAR ARCHIVO
            else if (opcion.equals("6")) {
                String resultado = archivo.serializar();

                System.out.println(resultado);
            }

            // 7 LEER ARCHIVO
            else if (opcion.equals("7")) {
                MediosTransporte[] cargados = archivo.deserializar();

                System.out.println("\n------ DATOS DEL ARCHIVO ------");

                if (cargados != null) {
                    for (MediosTransporte m : cargados) {
                        if (m != null) {
                            System.out.println(m);
                        }
                    }
                } else {
                    System.out.println("No se pudo cargar archivo.");
                }
            }

            // 8 SALIR
            else if (opcion.equals("8")) {
                salir = true;
                System.out.println("Saliendo...");
            }

            else {
                System.out.println("Opcion invalida.");
            }
        }

        scanner.close();
    }
}
