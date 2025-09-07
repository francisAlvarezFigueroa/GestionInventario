import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public class Inventario {
    private final HashMap<String, Producto> productos;
    public Inventario(){
       productos = new HashMap<>(); 
    }
    
    public void agregarProducto(Producto producto){
        if(producto == null){
            throw new IllegalArgumentException("Corregir producto");
        }
        productos.put(producto.getCodigo(), producto);
    }
    
    public boolean eliminarProducto(String codigo){
        if(codigo == null || codigo.trim().isEmpty()){
            return false;
        }
        return productos.remove(codigo) != null;
    }
    
    public Producto buscarCodigo(String codigo){
        if (codigo == null || codigo.trim().isEmpty()) {
            return null;
        }
        return productos.get(codigo);
    }
    
    public List<Producto> buscarNombre(String titulo){
        List<Producto> resultados = new ArrayList<>();
        if(titulo == null || titulo.trim().isEmpty()){
            return resultados;
        }
        String tituloBusqueda = titulo.toLowerCase();
        for(Producto producto : productos.values()){
            if (producto.getTitulo().toLowerCase().contains(tituloBusqueda)) {
                resultados.add(producto);
            }
        }
        return resultados;
    }
    
    public String generarInforme(){
        StringBuilder informe = new StringBuilder();
        informe.append("::::: INFORME DE INVENTARIO :::::");
        informe.append(String.format("Cantidad de productos: %d\n", productos.size()));
        double total = 0;
        for (Producto producto : productos.values()) {
            total += producto.getPrecio() * producto.getStock();
            informe.append(producto.getDetalleProducto()).append("\n");
        }
        informe.append(String.format("Inventario estimado en: $%.2f\n", total));
        return informe.toString();
    }
    
    public boolean actualizarProducto(String titulo, String codigo, String descripcion, double precio, int stock){
        Producto producto = productos.get(codigo);
        if(producto != null){
            producto.setTitulo(titulo);
            producto.setDescripcion(descripcion);
            producto.setPrecio(precio);
            producto.setStock(stock);
            return true;
        }
        return false;
    }
    
    public List<Producto> listadoProductos(){
        return new ArrayList<>(productos.values());
    }
    public int tamanio(){
        return productos.size();
    }
}
