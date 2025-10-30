import java.util.List;
import java.util.Scanner;

import model.Bicicleta;
import repository.BicicletaRepository;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BicicletaRepository repo = new BicicletaRepository();
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE INVENTARIO DE BICICLETAS ===");
            System.out.println("1. Agregar bicicleta");
            System.out.println("2. Ver inventario completo");
            System.out.println("3. Buscar bicicleta por nombre");
            System.out.println("4. Actualizar marca");
            System.out.println("5. Registrar venta");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Tipo: ");
                    String tipo = sc.nextLine();
                    System.out.print("Marca: ");
                    String marca = sc.nextLine();
                    System.out.print("Precio: ");
                    Double precio = sc.nextDouble();
                    System.out.print("Cantidad en stock: ");
                    int cantidad = sc.nextInt();

                    Bicicleta nueva = new Bicicleta(nombre, tipo, marca, precio, cantidad);
                    repo.insertarBicicleta(nueva);
                    break;

                case 2:
                    List<Bicicleta> lista = repo.obtenerBicicletas();
                    if (lista.isEmpty()) {
                        System.out.println("No hay bicicletas registradas.");
                    } else {
                        for (Bicicleta b : lista) {
                            System.out.println("ID: " + b.getId() +
                                    " | Nombre: " + b.getNombre() +
                                    " | Tipo: " + b.getTipo() +
                                    " | Marca: " + b.getMarca() +
                                    " | Precio: " + b.getPrecio() +
                                    " | Stock: " + b.getCantidad());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el nombre a buscar: ");
                    String buscar = sc.nextLine();
                    Bicicleta encontrada = repo.buscarPorNombre(buscar);
                    if (encontrada != null) {
                        System.out.println("Bicicleta encontrada:");
                        System.out.println("ID: " + encontrada.getId() +
                                " | Nombre: " + encontrada.getNombre() +
                                " | Tipo: " + encontrada.getTipo() +
                                " | Marca: " + encontrada.getMarca() +
                                " | Precio: " + encontrada.getPrecio() +
                                " | Stock: " + encontrada.getCantidad());
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el ID de la bicicleta para actualizar la marca: ");
                    int idAct = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nueva marca: ");
                    String nuevaMarca = sc.nextLine();

                    if (repo.actualizarMarca(idAct, nuevaMarca)) {
                        System.out.println("Marca actualizada correctamente.");
                    } else {
                        System.out.println("No se pudo actualizar la marca.");
                    }
                    break;

                case 5:
                    System.out.print("Ingrese el nombre de la bicicleta vendida: ");
                    String nombreVenta = sc.nextLine();
                    System.out.print("Cantidad vendida: ");
                    int cantidadVendida = sc.nextInt();

                    if (repo.registrarVenta(nombreVenta, cantidadVendida)) {
                        System.out.println("Venta registrada correctamente.");
                    } else {
                        System.out.println("No se pudo registrar la venta.");
                    }
                    break;

                case 6:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }

        } while (opcion != 6);

        sc.close();
    }
}
