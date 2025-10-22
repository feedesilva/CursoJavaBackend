package crudpoo;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
      
        final ArrayList<Producto> productos = new ArrayList<>();
        final ArrayList<Categoria> categorias = new ArrayList<>();

        categorias.add(new Categoria("Tecnología"));
        categorias.add(new Categoria("Hogar"));
        categorias.add(new Categoria("Libros"));
        
        final CrudProductos crudProd = new CrudProductos(productos, categorias);
        final CrudCategorias crudCat = new CrudCategorias(categorias);

        int opcion;
        do {
            System.out.println("\n=== Menú Principal ===");
            System.out.println("1) CRUD de Productos");
            System.out.println("2) CRUD de Categorías");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            String linea = crudProd.scanner.nextLine();
            
            try {
                opcion = Integer.parseInt(linea.trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1: {
                    int op;
                    do {
                        crudProd.mostrarOpciones();
                        op = crudProd.leerEntero("");
                        switch (op) {
                            case 1:
                                crudProd.crear();
                                break;
                            case 2:
                                crudProd.listar();
                                break;
                            case 3:
                                crudProd.actualizar();
                                break;
                            case 4:
                                crudProd.eliminar();
                                break;
                            case 0:
                                System.out.println("Volviendo al menú principal...");
                                break;
                            default:
                                System.out.println("Opción inválida");
                                break;
                        }
                    } while (op != 0);
                    break;
                }
                case 2: {
                    int op;
                    do {
                        crudCat.mostrarOpciones();
                        op = crudCat.leerEntero("");
                        switch (op) {
                            case 1:
                                crudCat.crear();
                                break;
                            case 2:
                                crudCat.listar();
                                break;
                            case 3:
                                crudCat.actualizar();
                                break;
                            case 4:
                                crudCat.eliminar();
                                break;
                            case 0:
                                System.out.println("Volviendo al menú principal...");
                                break;
                            default:
                                System.out.println("Opción inválida");
                                break;
                        }
                    } while (op != 0);
                    break;
                }
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida");
                    break;
            }
        } while (opcion != 0);
    }
}
