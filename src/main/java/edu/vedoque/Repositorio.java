/*

Esto es una propiedad de hibernate.cfg.xml para a la hora de crear los personajes, el create se sustituye por update
<property name = "hibernate.hbm2ddl.auto">create</property>
*/


/*
<property name = "hibernate.show_sql">true</property>
Estaba en true, pero si lo dejo asi sale el create table en la terminal al correr el programa
*/



/*import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class Repositorio {

    public List<Jugador> encontrar(Session session, String autor){
        String hql = "from Jugador j where j.autor.id = :autor";
        String hql1 = "from Jugador j where j.autor.id = :autor";
        Query<Jugador> query = session.createQuery(hql, Jugador.class);

        //Creo la consulta
        Query<Jugador> query1 = session.createQuery(hql1, Jugador.class);
        //Al parametro le doy el valor que me han pasado el argumento
        query.setParameter("autor", autor);
        //Consigo la lista de resultados de la consulta
        List<Jugador> jugadores = query.getResultList();
        return jugadores;
    }
}
*/


//MAIN

//Jugador j = new Jugador();

        /*j.setNombre("Lucia");
        j.setVida(100);
        j.setConcentracion(100);
        j.setResistencia(100);
        j.setX(0);
        j.setY(0);*/




        /*
        //ESTO ES UNA TRANSACCIÓN
        session.beginTransaction();
        session.persist(j);
        session.getTransaction().commit();

        session.close();*/

        /*JOptionPane.showInputDialog("Dime nombre del jugador");
        j.setNombre(j.getNombre());
        j.setVida(100);
        j.setResistencia(100);
        j.setConcentracion(100);*/



        /*Session s = HibernateUtil.getSessionFactory().openSession();
        //Escribo el código de la consulta en HQL con un parametro nominal

        String hql1 = "from Jugador j where j.id = :idJugador";
        //Creo la consulta indicando que el resultado son objetos de la clase Jugador
        Query<Jugador> query1 = s.createQuery(hql1, Jugador.class);
        //Al parametro nominal con el id del jugador, le doy el valor 1
        query1.setParameter("idJugador", 1);
        //Ejecuto la consulta y consigo la lista de resultados
        List<Jugador> jugadores = query1.getResultList();
        Jugador j = jugadores.get(0);

        System.out.println(j.getNombre());

        j.setResistencia(50);
        j.setVida(j.getVida() - 5);

        jugadores.get(0).setResistencia(50);

        s.beginTransaction();
        s.persist(jugadores.get(0));
        s.getTransaction().commit();

        JugadorDAO dao = new JugadorDAO();
        Jugador jugador = new Jugador();
        jugador.setNombre("Jason");
        j.setResistencia(50);
        dao.insertar(s, jugador);*/



        /*
        //INSERTAMOS LOS NPC
        ArrayList<Jugador> misNPC = crearJugadoresNPC(10);

        dao.insertarArrayList(session,misNPC);

        //INSERTAMOS A LOS PERSONAJES PRINCIPALES
        Jugador jugador = new Jugador();
        jugador.setNombre("Lucia");
        dao.insertar(session,jugador);*/





        /*
        PARA QUE DESDE ESTA POSICIÓN SE MUEVA
        jugadora.mover(2,1);
        boolean haMuerto = jugadora.choca(misNPC);

        jugadora.mover(1,1);
        haMuerto = jugadora.choca(misNPC);

        System.out.println(jugadora);
        System.out.println("¿Esta muerta?" + haMuerto);*/



        /*
        PARA QUE SE MUEVA DE FORMA ALEATORIA
        while(jugadora.getVida() > 0){
            // el -2 es para que pueda retroceder
            int incx = (int)(Math.random() * 2 + 1) - 2;
            int incy = (int)(Math.random() * 2 + 1) - 2;
            jugadora.mover(incx, incx);
            System.out.println(jugadora);

            jugadora.choca(misNPC);
        }

        System.out.println("¿Ha muerto?" + (jugadora.getVida() == 0));*/



        /*
        ArrayList<Jugador> misNPC = dao.buscarNPC(session,true);
        for (Jugador jugador : misNPC) {
            System.out.println(jugador);
        }

        Jugador jugadora = dao.buscarNombre(session,"Lucia");

        //Este es el juego
        for(int i = 0; i < 5; i++){
            for(Jugador j: misNPC){
                j.mover((int)(Math.random()*5 + 1), (int)(Math.random()*5 + 1));
                System.out.printf(String.valueOf(j)); //Ns porque String value off se me autocompleto
            }
            jugadora.mover((int)(Math.random()*5 + 1), (int)(Math.random()*5 + 1));
            System.out.print(jugadora);
        }


        dao.modificarArrayList(session,misNPC);
        dao.modificar(session, jugadora);*/



        /*item.setNombre("Beretta");
        item.setPrecio(1000);
        item.setTipo("arma");*/

/*
        //PRÁCTICA JUGADORITEM
        //Al empezar muestro el listado de jugadores y el de items
        listarJugadores(session);
        listarItems(session);

        String opcion = JOptionPane.showInputDialog("1 - Dar un item a un jugador\n2 - Ver los items de un jugador");
        if(opcion.equals("1")){
            darItem(session);
        }else if(opcion.equals("2")){
            verItemsJugador(session);
        }

        session.close();*/