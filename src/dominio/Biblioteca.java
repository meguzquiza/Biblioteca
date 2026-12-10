package dominio;

import java.util.ArrayList;                                                 //importamos los arraylists

public class Biblioteca {
    
    private String nombre;
    private ArrayList<Material> materiales;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.materiales = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Material> getMateriales() {
        return materiales;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        this.nombre = nombre;
    }

    public void agregarMaterial(Material material) {
        for (Material x : materiales) {                                                             //recorre el array entero
            if (x.getCodigo().equals(material.getCodigo()))                                         //si un codigo coincide con el nuevo
                throw new IllegalArgumentException("Ya existe un material con ese codigo.");        //lanza un error de argumento
        }
        materiales.add(material);                                                                   //si no existe ya, se añade al arraylist
    }

    public Material buscarPorCodigo(String codigo) {
        for (Material x : materiales)
            if (x.getCodigo().equals(codigo))                           //si el codigo de x es igual a codigo, que pasamos como parametro
                return x;                                               //devuelve x, que es el material dentro del array materiales
        return null;                                                    //si no lo encuentra devuelve null
    }

    public void prestar(String codigo) {
        Material material = buscarPorCodigo(codigo);

        if (material == null)
            throw new IllegalArgumentException("No existe material con ese codigo");
        if (material.isDisponible())
            throw new IllegalArgumentException("Este material ya está prestado");
        material.setDisponible(false);
    }
}
