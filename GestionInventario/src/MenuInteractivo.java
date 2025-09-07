
import java.util.List;
import java.util.Scanner;

public class MenuInteractivo {
    private final Inventario inventario;
    private final Scanner scanner;
    
    public MenuInteractivo(){
        inventario = new Inventario();
        scanner = new Scanner(System.in);
    }
    
    public void desplegarMenu(){
        int opcion;
        do{
            System.out.println(":::::::::::: SISTEMA DE INVENTARIO ::::::::::::");
            System.out.println("1. Agregar nuevo producto");
            System.out.println("2. Actualizar un producto");
            System.out.println("3. Eliminar producto");
            System.out.println("4. Buscar producto por su codigo");
            System.out.println("5. Buscar producto por su nombre");
            System.out.println("6. Mostrar todos los productos");
            System.out.println("7. Generar informe de inventario");
            System.out.println("8. Salir");
            System.out.println("\nSelecciona una opcion: ");
            
            try{
                opcion = scanner.nextInt();
                scanner.nextLine();
            }catch(Exception e){
                opcion = 0;
                scanner.nextLine();
            }
            switch(opcion){
                case 1 -> agregarProducto();
                case 2 -> actualizarProducto();
                case 3 -> eliminarProducto();
                case 4 -> buscarCodigo();
                case 5 -> buscarTitulo();
                case 6 -> mostrarProductos();
                case 7 -> generarInforme();
                case 8 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Ingresa una opcion valida");
            }
        }while(opcion != 8);
    }
    private void agregarProducto(){
        System.out.println("Crear nuevo producto");
        System.out.println("Titulo: ");
        String titulo = scanner.nextLine();
        System.out.println("Codigo: ");
        String codigo = scanner.nextLine();
        
        if(inventario.buscarCodigo(codigo)!= null){
            System.out.println("El codigo ingresado ya es usado por otro producto");
            return;
        }
        System.out.println("Descripcion: ");
        String descripcion = scanner.nextLine();
        
        double precio = 0;
        while(true){
            try{
                System.out.println("Precio: ");
                precio = Double.parseDouble(scanner.nextLine());
                if(precio >= 0) break;
                System.out.println("El precio debe ser positivo");
            }catch(NumberFormatException e){
                System.out.println("Ingresar un valor valido");
            }    
        }
        
        int stockValido = 0;
        while(true){
            try{
                System.out.println("Stock: ");
                stockValido = Integer.parseInt(scanner.nextLine());
                if(stockValido >= 0) break;
                System.out.println("El stock no puede ser negativo");
            }catch (NumberFormatException e){
                System.out.println("Ingresa un valor valido");
            }
        }
        
        Producto nuevoProducto = new Producto(titulo, codigo, descripcion, precio, stockValido);
        inventario.agregarProducto(nuevoProducto);
        System.out.println("Producto creado de forma exitosa");
    }
    private void actualizarProducto(){
        System.out.println("Actualizar producto");
        System.out.println("Ingresa el codigo del producto a modificar");
        String codigo = scanner.nextLine();
        
        Producto producto = inventario.buscarCodigo(codigo);
        if(producto == null){
            System.out.println("Producto no encontrado");
            return;
        }
        System.out.println("Actualizar titulo ("+ producto.getTitulo() + "'): ");
        String nuevoTitulo = scanner.nextLine();
        if(nuevoTitulo.isEmpty()) nuevoTitulo = producto.getTitulo();
        System.out.println("Descripcion del producto ("+ producto.getDescripcion()+"'): ");
        String nuevaDescripcion = scanner.nextLine();
        if(nuevaDescripcion.isEmpty()) nuevaDescripcion = producto.getDescripcion();
        
        double nuevoPrecio = producto.getPrecio();
        while(true){
            try{
                System.out.println("Nuevo precio ("+producto.getPrecio()+"): ");
                String input = scanner.nextLine();
                if(!input.isEmpty()){
                    nuevoPrecio = Double.parseDouble(input);
                    if(nuevoPrecio >= 0)break;
                    System.out.println("El precio debe ser un valor positivo");
                }else{
                    break;
                }
            }catch(NumberFormatException e){
                System.out.println("Ingresa un valor numerico.");
            }
        }
        int nuevoStock = producto.getStock();
        while(true){
            try{
                System.out.println("Ingresa el stock actual ("+producto.getStock()+"): ");
                String input = scanner.nextLine();
                if(!input.isEmpty()){
                    nuevoStock = Integer.parseInt(input);
                    if(nuevoStock >= 0) break;
                    System.out.println("El stock ingresado debe ser positivo");
                }else{
                    break;
                }
            }catch (NumberFormatException e){
                System.out.println("Ingresa un valor numerico");
            }
        }
        boolean actualizado = inventario.actualizarProducto(nuevoTitulo, codigo, nuevaDescripcion, nuevoPrecio, nuevoStock);
        if(actualizado){
            System.out.println("El stock se ha actualizado de forma exitosa");
        }else{
            System.out.println("No se pudo actualizar el stock");
        }
    }
    private void eliminarProducto(){
        System.out.println("Eliminar producto");
        System.out.println("Ingresa el codigo que deseas eliminar: ");
        String codigo = scanner.nextLine();
        
        boolean eliminado = inventario.eliminarProducto(codigo);
        if(eliminado){
            System.out.println("Producto eliminado de forma exitosa");
        }else{
            System.out.println("Producto no encontrado");
        }
    }
    private void buscarCodigo(){
        System.out.println("Buscar producto por codigo");
        System.out.println("Codigo: ");
        String codigo = scanner.nextLine();
        
        Producto producto = inventario.buscarCodigo(codigo);
        if(producto != null){
            System.out.println("Producto encontrado: ");
            System.out.println(producto.getDetalleProducto());
        }else{
            System.out.println("Producto no encontrado");
        }
    }
    private void buscarTitulo(){
        System.out.println("Buscar producto por titulo");
        System.out.println("Titulo: ");
        String titulo = scanner.nextLine();
        
        List<Producto> resultados = inventario.buscarNombre(titulo);
        if(resultados.isEmpty()){
            System.out.println("No se encontraron resultados con ese nombre");
        }else{
            System.out.println("Resultados encontrados("+resultados.size()+"):");
            for(Producto producto : resultados){
                System.out.println(producto.getDetalleProducto());
            }
        }
    }
    private void mostrarProductos(){
        System.out.println("Listado de productos");
        List <Producto> productos = inventario.listadoProductos();
        if(productos.isEmpty()){
            System.out.println("No hay productos en el inventario");
        }else{
            System.out.println("Total de productos: "+productos.size());
            for(Producto producto : productos){
                System.out.println(producto.getDetalleProducto());
            }
        }
    }
    private void generarInforme(){
        System.out.println("Informe de inventario");
        System.out.println(inventario.generarInforme());
    }
    public static void main(String[] args){
        MenuInteractivo menu = new MenuInteractivo();
        menu.desplegarMenu();
    }
    
}
