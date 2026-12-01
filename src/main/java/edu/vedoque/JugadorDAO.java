package edu.vedoque;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

public class JugadorDAO {
    public void insertar(Session session, Jugador jugador){
        Transaction tx= session.beginTransaction(); //Para guardar
        System.out.println("El id del jugador antes de guardar es: " + jugador.getId());
        session.persist(jugador);
        System.out.println("Despues: " + jugador.getId());
        tx.commit();

    }


    /**
     * Metodo para sacar todos los jugadores
     */
    public List<Jugador> listar(Session session){
        Query<Jugador> query1 = session.createQuery("from Jugador", Jugador.class);
        return query1.getResultList();
    }


    public void eliminar(Session session, Jugador jugador){
        Transaction tx= session.beginTransaction();
        session.delete(jugador);
        tx.commit();
    }


    public void modificar(Session session, Jugador jugador){
        Transaction tx= session.beginTransaction();
        session.merge(jugador);
        tx.commit();
    }


    /**
     * Insertar un ArrayList de jugadores
     */
    public void insertarArrayList(Session session, ArrayList<Jugador> jugadores){
        Transaction tx= session.beginTransaction();
        for (Jugador jugador : jugadores) {
            session.persist(jugador);
        }
        tx.commit();
    }

    public void modificarArrayList(Session session, ArrayList<Jugador> jugadores){
        Transaction tx= session.beginTransaction();
        for (Jugador jugador : jugadores) {
            session.merge(jugador);
        }
        tx.commit();
    }

    /**
     * Metodo para uscar los jugadores por su ID es casi lo mismo que el metodo de
     * App solo que le puse return, y en la línea de los parametros de
     * query en vez de 1 le puse id al apartado de parametros
     *
     * @param id,session
     * @return jugadores
     */
    public Jugador buscar(Session session, long id){
        String hql1 = "from Jugador j where j.id = :idJugador";
        Query<Jugador> query1 = session.createQuery(hql1, Jugador.class);
        query1.setParameter("idJugador", id);
        List<Jugador> jugadores = query1.getResultList();
        Jugador j = jugadores.get(0);
        return jugadores.get(0);
    }


    /**
     * Metodo para buscar a los NPC por nombre, importante el boolean
     * es para saber si es un NPC o un jugador como Lucia o Jason
     * Lo que ha cambiado ha sido el boolean npc, la consulta con el j.npc y abajo en el query el mismo nombre.
     * La última línea ejecuta la consulta y devuelve la lista con todos los npc que sean igual a True
     * @return ArrayList jugadores
     */
    public ArrayList<Jugador> buscarNPC(Session session, boolean npc){
        String hql1 = "from Jugador j where j.npc = :npcJugador";
        Query<Jugador> query1 = session.createQuery(hql1, Jugador.class);
        query1.setParameter("npcJugador", npc);
        return (ArrayList<Jugador>) query1.getResultList();

    }


    /**
     * Metodo para buscar un jugador y aparezca solo un jugador con su nombre
     * @return nombre del jugador
     */
    public Jugador buscarNombre(Session session, String nombre){
        String hql1 = "from Jugador j where j.nombre = :nombre";
        Query<Jugador> query1 = session.createQuery(hql1, Jugador.class);
        query1.setParameter("nombre", nombre);
        return (Jugador) query1.getSingleResult();
    }



}
