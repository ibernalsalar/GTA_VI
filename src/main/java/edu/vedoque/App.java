package edu.vedoque;

import org.hibernate.Session;
import org.hibernate.query.Query;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        JugadorDAO dao = new JugadorDAO();


        //PRACTICA JUGADORITEM
        ItemDAO daoItem = new ItemDAO();

        //Los jugadores son solo Lucia y Jason, los NPC no hacen falta
        //Cada uno se crea solo si no existe ya, asi no se repiten
        crearJugador(session, dao, "Lucia");
        crearJugador(session, dao, "Jason");

        if(daoItem.listar(session).isEmpty()){
            daoItem.insertarArrayList(session, crearItemsIniciales());
        }

        //Al empezar muestro el listado de jugadores y el de items
        listarJugadores(session);
        listarItems(session);

        //MENU
        String opcion = "";
        while(!opcion.equals("3")){
            opcion = JOptionPane.showInputDialog("¿Qué quieres hacer?\n\n1 - Dar un item a un jugador\n2 - Ver los items de un jugador\n3 - Salir\n\nEscribe el número y pulsa Aceptar");

            //Si le da a cancelar sale del programa
            if(opcion == null){
                opcion = "3";
            }

            if(opcion.equals("1")){
                darItem(session);
            }else if(opcion.equals("2")){
                verItemsJugador(session);
            }
        }

        session.close();

    }


    /**
     * Crea un jugador (no NPC) solo si no existe ya uno con ese nombre
     */
    public static void crearJugador(Session session, JugadorDAO dao, String nombre){
        boolean existe = false;
        for (Jugador j : dao.buscarNPC(session, false)) {
            if(j.getNombre().equals(nombre)){
                existe = true;
            }
        }

        if(!existe){
            Jugador jugador = new Jugador();
            jugador.setNombre(nombre);
            dao.insertar(session, jugador);
        }
    }


    /**
     * Crea los items con los que empieza el juego
     */
    public static ArrayList<Item> crearItemsIniciales() {
        String[] nombres = {"Beretta", "Moto"};
        String[] tipos = {"arma", "vehiculo"};
        int[] precios = {1000, 2500};
        ArrayList<Item> items = new ArrayList<>();
        for (int i = 0; i < nombres.length; i++) {
            Item item = new Item();
            item.setNombre(nombres[i]);
            item.setTipo(tipos[i]);
            item.setPrecio(precios[i]);
            items.add(item);
        }

        return items;
    }


    public static void crearItems(Session session){
        Session sesion = HibernateUtil.getSessionFactory().openSession();
        String nombre = "";
        ItemDAO daoItem = new ItemDAO();
        while(!nombre.equals("0")){
            Item item = new Item();
            //Para que me pregunte los datos:
            nombre = JOptionPane.showInputDialog("Ingrese el nombre del jugador");

            if(!nombre.equals("0")){
                item.setNombre(nombre);
                item.setTipo(JOptionPane.showInputDialog("Ingrese el tipo"));
                item.setPrecio(Integer.parseInt(JOptionPane.showInputDialog("Ingrese el precio")));
                daoItem.insertar(sesion,item);
            }

        }
    }



    public static ArrayList<Jugador> crearJugadoresNPC(int numero) {
        String[] nombres = {"Benito", "Maria", "Miriam", "Antonio", "Marta", "Marcos", "Paula", "Adrian", "Josema", "Lidia"};
        ArrayList<Jugador> jugadores = new ArrayList<>();
        for (int i = 0; i < numero; i++) {
            Jugador j = new Jugador();
            j.setNpc(true);
            int x = (int)(Math.random() * 5 + 1);
            j.setX(x);
            j.setY((int)(Math.random() * 5 + 1));
            j.setNombre(nombres[i % nombres.length]);
            jugadores.add(j);
        }

        return jugadores;
    }


    /**
     * Muestra todos los jugadores con su id
     */
    public static void listarJugadores(Session session){
        JugadorDAO daoJugador = new JugadorDAO();
        List<Jugador> jugadores = daoJugador.listar(session);
        System.out.println("JUGADORES");
        for (Jugador j : jugadores) {
            System.out.println(j.getId() + " - " + j.getNombre());
        }
    }


    /**
     * Muestra todos los items con su id
     */
    public static void listarItems(Session session){
        ItemDAO daoItem = new ItemDAO();
        List<Item> items = daoItem.listar(session);
        System.out.println("ITEMS");
        for (Item i : items) {
            System.out.println(i.getId() + " - " + i.getNombre() + " - " + i.getTipo() + " - " + i.getPrecio());
        }
    }


    /**
     * Pregunta el id de un jugador y el id de un item y le da ese item al jugador
     */
    public static void darItem(Session session){
        JugadorDAO daoJugador = new JugadorDAO();
        ItemDAO daoItem = new ItemDAO();
        JugadorItemDAO daoJugadorItem = new JugadorItemDAO();

        //El long es porque en las clases es asi y no con int
        long idJugador = Long.parseLong(JOptionPane.showInputDialog("Ingrese el id del jugador"));
        long idItem = Long.parseLong(JOptionPane.showInputDialog("Ingrese el id del item"));

        Jugador jugador = daoJugador.buscar(session, idJugador);
        Item item = daoItem.buscar(session, idItem);

        daoJugadorItem.insertar(session, jugador, item);
        System.out.println("Se le ha dado " + item.getNombre() + " a " + jugador.getNombre());
    }


    /**
     * Pregunta el nombre de un jugador y muestra todos los items que tiene
     */
    public static void verItemsJugador(Session session){
        JugadorItemDAO daoJugadorItem = new JugadorItemDAO();

        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del jugador");
        List<JugadorItem> lista = daoJugadorItem.buscarPorNombre(session, nombre);

        System.out.println("ITEMS DE " + nombre);
        for (JugadorItem ji : lista) {
            System.out.println(ji.getItem().getNombre() + " - " + ji.getItem().getTipo() + " - " + ji.getItem().getPrecio() + " - " + ji.getFecha());
        }
    }
}
