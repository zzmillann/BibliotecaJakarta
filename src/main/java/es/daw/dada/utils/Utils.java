package es.daw.dada.utils;

import es.daw.dada.model.Autor;
import es.daw.dada.model.Libro;

import java.math.BigInteger;
import java.util.List;

public class Utils {


    public static String nombrarAutorLibro(Long idautor , List<Autor> autors){

        String nombrarAutorLibro="";

        for(Autor autor : autors){
            if(autor.getId().equals(idautor)){
                nombrarAutorLibro = autor.getNombre();
            }
        }
        return nombrarAutorLibro;
    }
}
