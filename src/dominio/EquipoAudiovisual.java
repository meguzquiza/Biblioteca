package dominio;

public class EquipoAudiovisual extends Material {
    
    private double precioBase;
    private double suplementoAccesorios;

    public EquipoAudiovisual(String codigo, String titulo, double precioBase, double suplementoAccesorios) {
        super(codigo, titulo);

        setPrecioBase(precioBase);
        setSuplementoAccesorios(suplementoAccesorios);
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public double getSuplementoAccesorios() {
        return suplementoAccesorios;
    }

    public void setPrecioBase(double precioBase) {
        if (precioBase < 0)
            throw new IllegalArgumentException("El precio base no puede ser menor que 0");
        this.precioBase = precioBase;
    }

    public void setSuplementoAccesorios(double suplementoAccesorios) {
        if (suplementoAccesorios < 0)
            throw new IllegalArgumentException("Suplemento accesorios no puede ser menor que 0");
        this.suplementoAccesorios = suplementoAccesorios;
    }

    @Override
    public double costeReposicion() {
        return precioBase + suplementoAccesorios;                               //podemos hacer la operacion directamente en el return en vez de devolver la variable con el valor
    }

    @Override
    public String toString() {
        return super.toString() + ",Precio base: " + precioBase + ", Suplemento de accesorios: " + suplementoAccesorios + ", Coste de reposicion: " + costeReposicion();
    }
}
