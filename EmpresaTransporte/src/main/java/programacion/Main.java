package programacion;

import programacion.model.EmpresaTransporte;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmpresaTransporte empresa = new EmpresaTransporte();
        int opcion;

        do {
            System.out.println("\n=== MENÚ EMPRESA TRANSPORTE ===");
            System.out.println("1. Agregar propietario");
            System.out.println("2. Actualizar propietario");
            System.out.println("3. Eliminar propietario");
            System.out.println("4. Agregar vehículo");
            System.out.println("5. Actualizar vehículo");
            System.out.println("6. Eliminar vehículo");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Identificación: ");
                    String id = sc.nextLine();
                    System.out.print("Gmail: ");
                    String gmail = sc.nextLine();
                    System.out.print("Celular: ");
                    String celular = sc.nextLine();
                    empresa.agregarPropietario(nombre, id, gmail, celular);
                    System.out.println("Se agregó el propietario");

                }
                case 2 -> {
                    System.out.print("Identificación actual: ");
                    String idActual = sc.nextLine();
                    System.out.print("Nuevo nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Nueva identificación: ");
                    String idNuevo = sc.nextLine();
                    System.out.print("Nuevo gmail: ");
                    String gmail = sc.nextLine();
                    System.out.print("Nuevo celular: ");
                    String celular = sc.nextLine();
                    if (empresa.actualizarPropietario(nombre, idActual, idNuevo, gmail, celular)) {
                        System.out.println("Propietario actualizado ");
                    } else {
                        System.out.println("No se encontró el propietario ");
                    }
                }
                case 3 -> {
                    System.out.print("Identificación a eliminar: ");
                    String id = sc.nextLine();
                    if (empresa.eliminarPropietario(id)) {
                        System.out.println("Propietario eliminado ");
                    } else {
                        System.out.println("No se encontró el propietario ");
                    }
                }
                case 4 -> {
                    System.out.print("Placa: ");
                    String placa = sc.nextLine();
                    System.out.print("Marca: ");
                    String marca = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();
                    System.out.print("Capacidad: ");
                    double capacidad = sc.nextDouble();
                    System.out.print("Color: ");
                    String color = sc.nextLine();

                    empresa.agregarVehiculo(placa, marca, modelo, color);
                    System.out.println("Vehículo agregado ");
                }
                case 5 -> {
                    System.out.print("Placa actual: ");
                    String placaActual = sc.nextLine();
                    System.out.print("Nueva placa: ");
                    String placaNueva = sc.nextLine();
                    System.out.print("Nueva marca: ");
                    String marca = sc.nextLine();
                    System.out.print("Nuevo modelo: ");
                    String modelo = sc.nextLine();
                    System.out.print("Nuevo Color: ");
                    String color = sc.nextLine();
                    sc.nextLine();
                    if (empresa.actualizarVehiculo(placaActual, placaNueva, marca, modelo, color)) {
                        System.out.println("Vehículo actualizado ");
                    } else {
                        System.out.println("No se encontró el vehículo ");
                    }
                }
                case 6 -> {
                    System.out.print("Placa a eliminar: ");
                    String placa = sc.nextLine();
                    if (empresa.eliminarVehiculo(placa)) {
                        System.out.println("Vehículo eliminado ");
                    } else {
                        System.out.println("No se encontró el vehículo ");
                    }
                }
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida ");
            }

        } while (opcion != 0);

        sc.close();
    }
}
