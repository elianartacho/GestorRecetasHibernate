import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Scanner;

public class GestionRecetas {

    public void mostrarRecetasTodas(Session session) {
        try {
            List<Receta> recetas = session.createQuery("FROM Receta", Receta.class)
                    .getResultList();

            for (Receta receta : recetas) {
                System.out.println(receta.toString());
            }
        } catch (Exception e) {
            System.out.println("Error al leer las recetas: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public void buscarPorId(Scanner sc, Session session){
        try{
            System.out.println("Introduce el id que quieres buscar: ");
            int id=Integer.parseInt(sc.nextLine().trim());
            Receta result= session.createQuery("FROM Receta c where c.id= :id",Receta.class).setParameter("id",id).getSingleResult();
            System.out.println(result.toString());
        }catch (jakarta.persistence.NoResultException e) {
            System.out.println("No existe ninguna receta con ese id.");
        }catch (NumberFormatException e) {
            System.out.println("Debes introducir un número entero.");
        }catch (Exception e){
            System.out.println("Error al buscar"+e.getMessage());
        }
    }

    public void añadirReceta(Scanner sc, Session session){
        Transaction tx=null;
        try{

            System.out.println("Introduce el nombre: ");
            String nombre=sc.nextLine().trim();
            if(nombre.isEmpty()){
                System.out.println("El nombre no puede estar vacio.");
                return;
            }
            System.out.println("Introduce el tiempo de preparacion: ");
            int tiempoPrepacion=Integer.parseInt(sc.nextLine().trim());
            System.out.println("Introduce la dificultad: ");
            String dificultad= sc.nextLine().trim();
            System.out.println("Introduce las raciones: ");
            int raciones= Integer.parseInt(sc.nextLine().trim());
            System.out.println("Indica a que categoria pertenece:\n" +
                    " 1-Entrante\n" +
                    "2-Principal\n" +
                    "3-Postre\n" +
                    "4-Bebida");
            int idCategoria=Integer.parseInt(sc.nextLine().trim());
            Categoria categoria = session.get(Categoria.class, idCategoria);
            if (categoria == null) {
                System.out.println("No existe la categoría con id " + idCategoria);
                return;
            } else {
                tx=session.beginTransaction();
                Receta recetaNueva = new Receta(nombre, tiempoPrepacion, dificultad, raciones, categoria);
                session.persist(recetaNueva);
                tx.commit();
            }
        }catch (NumberFormatException e) {
            System.out.println("Debes introducir un numero valido.");
        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error al añadir receta"+ e.getMessage());
        }
    }

    public void ModificarReceta(Scanner sc, Session session){
        Transaction tx=null;
        try{
            System.out.println("Introduce el id que quieres modificar: ");
            int id=Integer.parseInt(sc.nextLine());
            System.out.println("Introduce el nuevo tiempo de preparacion: ");
            int tiempoPrepacion=Integer.parseInt(sc.nextLine().trim());
            System.out.println("Introduce las nuevas raciones: ");
            int raciones= Integer.parseInt(sc.nextLine().trim());

            tx=session.beginTransaction();
            Receta receta= session.get(Receta.class,id);
            if(receta!=null){
                receta.setTiempoPreparacion(tiempoPrepacion);
                receta.setRaciones(raciones);
                session.merge(receta);
                tx.commit();
                System.out.println("Receta modificada correctamente");
            }else {
                System.out.println("Receta no encontrada");
            }

        }catch(Exception e){
            tx.rollback();
            System.out.println("Error al actualizar la receta "+e.getMessage());
        }

    }
    public void eliminarReceta(Scanner sc, Session session){
        Transaction tx=null;
        try{
            System.out.println("Introduce el id que quieres eliminar: ");
            int id=Integer.parseInt(sc.nextLine().trim());

            tx=session.beginTransaction();
            Receta receta= session.get(Receta.class,id);
            if(receta!=null){
                session.remove(receta);
                tx.commit();
                System.out.println("Se elimino correctamente");
            }else{
                System.out.println("Receta no encontrada");
            }

        }catch(Exception e){
            tx.rollback();
            System.out.println("Error al eliminar la receta");
        }
    }

    public void buscarPorCategoria(Scanner sc,Session session){
        try{
            System.out.println("Indica a que categoria pertenece:\n" +
                    " 1-Entrante\n" +
                    "2-Principal\n" +
                    "3-Postre\n" +
                    "4-Bebida");
            int idCategoria=Integer.parseInt(sc.nextLine().trim());
            List<Receta>recetas= session.createQuery("FROM Receta r WHERE r.categoria.id=:categoria",Receta.class)
                    .setParameter("categoria",idCategoria).getResultList();
            for (Receta r :recetas){
                System.out.println(r.toString());
            }
        }catch(Exception e){
            System.out.println("Error al buscar la receta");
        }
    }

     public void buscarPorDificultad(Scanner sc,Session session){
        try{
            System.out.println("Introduce la dificultad: ");
            String dificultad= sc.nextLine().trim();
            List<Receta>recetas= session.createQuery("FROM Receta r WHERE r.dificultad=:dificultad",Receta.class)
                    .setParameter("dificultad",dificultad).getResultList();
            for (Receta r :recetas){
                System.out.println(r.toString());
            }
        }catch(Exception e){
            System.out.println("Error al buscar la receta");
        }
     }
    public void mostrarRecetasPortiempo(Scanner sc,Session session){
        try{
            List<Receta> recetas = session.createQuery("FROM Receta r ORDER BY r.tiempoPreparacion")
                    .getResultList();

            for (Receta receta : recetas) {
                System.out.println(receta.toString());
            }
        }catch(Exception e){
            System.out.println("Error al buscar la receta");
        }
    }

    public void numeroRecetasPorCategoria(Scanner sc,Session session) {
        try {

            Query<Object[]> query = session.createQuery("SELECT c.nombre,count(r) FROM Categoria c LEFT JOIN c.recetas r " +
                    " GROUP BY c.nombre", Object[].class);

            List<Object[]> resultados = query.getResultList();

            for (Object[] fila : resultados) {
                System.out.println(
                        fila[0] + ": " + fila[1] + " recetas");

            }
        } catch (Exception e) {
            System.out.println("Error al buscar la receta");
        }
    }

    public void actualizarTiempoPreparacion(Scanner sc,Session session){
        Transaction tx=null;
        try{
            System.out.println("Introduce la categoria que quieres actualizar");
            int categoria=Integer.parseInt(sc.nextLine());
            System.out.println("Introduce el nuevo tiempo de preparacion: ");
            int tiempo=Integer.parseInt(sc.nextLine());
            tx=session.beginTransaction();
            Query<?> query = session.createQuery(
                    "UPDATE Receta r SET tiempoPreparacion = :tiempo " +
                            "WHERE r.categoria.id = :categoria").setParameter("tiempo",tiempo)
                            .setParameter("categoria",categoria);

            int registros = query.executeUpdate();
            tx.commit();
            System.out.println("Se han actualizado "+registros+" registros");
        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error al actualizar la receta"+e.getMessage());
        }

    }

    public void eliminarRecetasPorTiempo(Scanner sc, Session session){
        Transaction tx= null;
        try{
            System.out.println("Indica el valor de tiempo a partir del cual quieres eliminar");
            int tiempo=Integer.parseInt(sc.nextLine());
            tx=session.beginTransaction();
            Query<?>query=session.createQuery("DELETE Receta r WHERE r.tiempoPreparacion> :tiempo")
                    .setParameter("tiempo",tiempo);
            int registros=query.executeUpdate();
            tx.commit();
            System.out.println("Se ha eliminado "+ registros+ " registros");
        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error al eliminar el registro ");
        }
    }
}
