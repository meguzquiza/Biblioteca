package dominio;

public abstract class Material {
    
    private String codigo;
    private String titulo;
    private boolean disponible;

    

    public Material(String codigo, String titulo, boolean disponible) {
        if (codigo == null || codigo.isBlank())
            throw new IllegalArgumentException("El código no puede estar vacio");

        this.codigo = codigo;
        this.titulo = titulo;
        this.disponible = true;                       //asumimos que por defecto será siempre True, por eso no lo necesitamos como argumento en el constructor
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponible() {                    //con los boolean se suele usar is en vez de get
        return disponible;
    }
                                                       //a codigo no le creamos un setter porque en teoria el codigo no se cambia una vez adjudicado
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public abstract double costeReposicion();         //obligamos a las clases hijas a definir el metodo para calcular el coste de reparacion
    
    @Override
    public String toString() {                        //definimos el metodo toString basico
        return "Código: " + codigo + ", Título: " + titulo + ", Está disponible: " + disponible;
    }
}
