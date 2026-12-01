package edu.vedoque;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class JugadorItemDAO {

    /**
     * Metodo para darle un item a un jugador, se guarda en la tabla JugadorItem
     * con la fecha de hoy
     */
    public void insertar(Session session, Jugador jugador, Item item){
        JugadorItem ji = new JugadorItem();
        ji.setJugador(jugador);
        ji.setItem(item);
        ji.setFecha(LocalDate.now());

        Transaction tx= session.beginTransaction();
        session.persist(ji);
        tx.commit();
    }


    /**
     * Metodo para buscar todos los items que tiene un jugador por su nombre
     * @return lista de JugadorItem
     */
    public List<JugadorItem> buscarPorNombre(Session session, String nombre){
        String hql1 = "from JugadorItem ji where ji.jugador.nombre = :nombreJugador";
        Query<JugadorItem> query1 = session.createQuery(hql1, JugadorItem.class);
        query1.setParameter("nombreJugador", nombre);
        return query1.getResultList();
    }
}
