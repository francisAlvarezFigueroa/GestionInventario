
import java.util.Objects;

public class Producto {
    private String titulo;
    private String codigo;
    private String descripcion;
    private double precio;
    private int stock;
    
    public Producto (String titulo, String codigo, String descripcion, double precio, int stock){
        this.titulo = titulo;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
    }
    
    //Getters y Setters
    public String getTitulo(){ return titulo; }
    public void setTitulo(String titulo){ this.titulo = titulo; }
    
    public String getCodigo(){ return codigo; }
    public void setCodigo(String codigo){ this.codigo = codigo; }
    
    public String getDescripcion(){ return descripcion; }
    public void setDescripcion(String descripcion){ this.descripcion = descripcion; }
    
    public double getPrecio(){ return precio; }
    public void setPrecio(double precio){ this.precio = precio; }
    
    public int getStock(){ return stock; }
    public void setStock(int stock){
        if (stock >= 0){
            this.stock =stock;
        }else{
            throw new IllegalArgumentException("El valor del stock no puede ser negativo");
        }
    }
    
    public void actualizarPrecio(double nuevoPrecio){
        if (nuevoPrecio >= 0) {
            this.precio = nuevoPrecio;
        }else{
            throw new IllegalArgumentException("El precio debe ser un valor positivo");
        }
    }
    
    public String getDetalleProducto(){
        return String.format("Nombre: %s | Codigo: %s | Precio: $%.2f | Stock: %d | Descripcion: %s", titulo, codigo, precio, stock, descripcion);
    }
    @Override
    public String toString(){
        return String.format("%s - %s ($%.2f", titulo, codigo, precio);
    }
    @Override
    public boolean equals(Object d){
        if(this == d) return true;
        if(d == null || getClass() != d.getClass()) return false;
        Producto producto = (Producto) d;
        return Objects.equals(codigo, producto.codigo);
    }
    @Override
    public int hashCode(){
        return Objects.hash(codigo);
    }
}
