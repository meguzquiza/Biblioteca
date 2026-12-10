package dominio;

public class Libro extends Material {                                                      //heredamos de la clase Material
    
    private int numeroPaginas;
    private double precioPorPagina;

    public Libro(String codigo, String titulo, int numeroPaginas, double precioPorPagina) {      //añadimos la constructor los nuevos atributos
        super(codigo, titulo);                                                              //heredamos los atributos comunes de la clase padre

        setNumeroPaginas(numeroPaginas);                                                 //añadimos los dos atributos propios de esta clase
        setPrecioPorPagina(precioPorPagina);                                             //usamos los setters para que se apliquen las validaciones directamente 
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public double getPrecioPorPagina() {
        return precioPorPagina;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        if(numeroPaginas <= 0)
            throw new IllegalArgumentException("Debe tener al menos una página");                      //validacion del numero de paginas
        this.numeroPaginas = numeroPaginas;
    }

    public void setPrecioPorPagina(double precioPorPagina) {
        if(precioPorPagina < 0)
            throw new IllegalArgumentException("El precio por página no puede ser menor que 0");           //validacion de que es un valor mayor que 0 el precio
        this.precioPorPagina = precioPorPagina;
    }

    @Override
    public double costeReposicion() {                                                       //calculamos el coste de Reposicion
        double coste = numeroPaginas * precioPorPagina;
        return coste;
    }

    @Override   
    public String toString() {                                                              //heredamos el toString y añadimos los nuevos valores propios
        return super.toString() + ", Número de páginas: " + numeroPaginas + ", Precio por página: " + precioPorPagina + ", Coste de Reposición: " + costeReposicion();
    }
}
