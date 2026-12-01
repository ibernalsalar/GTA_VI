/*

package edu.vedoque;

import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class Repositorio {

    public List<Jugador> encontrar(Session session, String autor){
        String hql = "from Jugador j where j.autor.id = :autor";
        String hql1 = "from Jugador j where j.autor.id = :autor";
        Query<Jugador> query = session.createQuery(hql, Jugador.class);

        //Creo la consulta
        Query<Jugador> query1 = session.createQuery(hql1, Jugador.class);
        //Al parametro le doy el valor que me han pasado el argumeto
        query.setParameter("autor", autor);
        //Consigo la lista de resultados de la consulta
        List<Jugador> jugadores = query.getResultList();
        return jugadores;
    }
}

Esto es el hibernate.cfg.xml para a la hora de crear los personades, despues el create se sustituye por update
<property name = "hibernate.hbm2ddl.auto">create</property>
*/

// Metodo para que diga todos los items de los jugadores y todos los jugadores, con JOptionPane que pongas el el id de un jugador y de un item, y se le dara ese item al jugador
//Metodo de listar todos losjugadores y todos los item


/*
<property name = "hibernate.show_sql">true</property>
Estaba en true pero si lo dejo asi sale el create table en la terminal al correr el programa
*/