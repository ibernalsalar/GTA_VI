package edu.vedoque;

import com.sun.jdi.Value;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import javax.annotation.processing.Generated;
import java.util.ArrayList;

@Entity
@AllArgsConstructor
@Setter
@Getter
@Data

public class Jugador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String nombre;
    private int x;
    private int y;

    private int vida;
    private int concentracion;
    private int resistencia;

    private String imagen;
    private boolean npc;

    public Jugador() {
        vida = 100;
        concentracion = 100;
        resistencia = 100;
    }

    /**
     * Metodos para la variable jugador, perder vida, moverse, etc.
     */

    public void mover(int incx, int incy){
        x = x + incx;
        y = y + incy;

    }

    public void cambiarVida(int incVida){
        vida += incVida;
    }

    /**
     * Metodo el cual si dos jugadores estan en las mismas coordenadas chocan
     * @param lista
     * @return
     */
    public boolean choca(ArrayList<Jugador> lista){
        for (Jugador jugador : lista){
            if (jugador.x == x && jugador.y == y){
                vida = 0;
                //vida -= jugador.vida; --> este es mejor solo que tengo el de arriba para que muera
                return true;
            }
        }
        return false;
    }

}
