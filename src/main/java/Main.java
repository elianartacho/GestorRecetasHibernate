import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.Scanner;

public class Main {
    private static Scanner sc= new Scanner(System.in);
    private static GestionRecetas gc=new GestionRecetas();
    private static SessionFactory factory=null;
    private static Session session=null;

    public static void main(String[] args) {
        try{
            factory= HibernateUtil.getSessionFactory();
            session= factory.openSession();
            boolean salir = false;
            while (!salir) {
                System.out.println("\n--- Gestión de recetas ---");
                System.out.println("1. Mostrar todas las recetas");
                System.out.println("2. Buscar receta por ID");
                System.out.println("3. Buscar recetas por categoría");
                System.out.println("4. Añadir receta");
                System.out.println("5. Modificar receta");
                System.out.println("6. Eliminar receta");
                System.out.println("7. Buscar por dificultad");
                System.out.println("8. Mostrar recetas por tiempo de preparación");
                System.out.println("9. Mostrar número de recetas por categoría");
                System.out.println("10. Actualizar tiempo de preparacion por categoria");
                System.out.println("11. Eliminar receta por tiempo de preparacion ");
                System.out.println("0. Salir");
                System.out.print("Elige una opción: ");

                try {
                    int opcion = Integer.parseInt(sc.nextLine().trim());
                    switch (opcion) {
                        case 1:
                            gc.mostrarRecetasTodas(session);
                            break;
                        case 2:
                            gc.buscarPorId(sc, session);
                            break;
                        case 3:
                            gc.buscarPorCategoria(sc, session);
                            break;
                        case 4:
                            gc.añadirReceta(sc, session);
                            break;
                        case 5:
                            gc.ModificarReceta(sc, session);
                            break;
                        case 6:
                            gc.eliminarReceta(sc, session);
                            break;
                        case 7:
                            gc.buscarPorDificultad(sc, session);
                            break;
                        case 8:
                            gc.mostrarRecetasPortiempo(sc, session);
                            break;
                        case 9:
                            gc.numeroRecetasPorCategoria(sc, session);
                            break;
                        case 10:
                            gc.actualizarTiempoPreparacion(sc, session);
                            break;
                        case 11:
                            gc.eliminarRecetasPorTiempo(sc, session);
                            break;
                        case 0:
                            salir = true;
                            break;
                        default:
                            System.out.println("Opción incorrecta. Elige una opción del menú.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Introduce un número de opción válido.");
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }finally {
            if (session != null) {
                session.close();
            }
            if (factory != null) {
                factory.close();
            }
        }
    }
}
