package Clases;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;


//ir guardando todos los objetos proveedores que se requiera 
public class GestionProveedores implements Serializable{

    private ArrayList<Proveedor> listaProveedores;
    private static GestionProveedores instancia;

    public GestionProveedores(){
        this.listaProveedores = new ArrayList<>();
    }

    
    
    //para evitar que puedan tenr el mismo identificador es mejor basarse en el id mas al alto, ya que se podrian eliminar proveedores y se podria repetir  
    public int generarIdentificador(){
        int mayor = 0;

        for (Proveedor p : listaProveedores){
            if (p.getIdentificador() > mayor){
                mayor = p.getIdentificador();
            }
        }

        return mayor + 1;
    }

    public void agregarProveedor(Proveedor proveedor){
        
        //cada vez que se cree un proveedor, se anadira a una lista, por ende si o si tendra un codigo antes asignado  
        if(proveedor==null){
            System.out.println("No se puede agregar un proveedor nulo.");
            return; 
        }
        
        int codigo = generarIdentificador(); //llamamos la funcion que genera el id cada vez que se agg un proveedor al arraylist que los contiene 

        proveedor.setIdentificador(codigo); 

        listaProveedores.add(proveedor);
    }

    public Proveedor buscarProveedor(int identificador){
        for (Proveedor p : listaProveedores) {
            if (p.getIdentificador() == identificador){
                return p;
            }
        }

        return null;
    }

    public void darDeBajaProveedor(int identificador){
        Proveedor encontrado = buscarProveedor(identificador);

        if (encontrado != null){
            encontrado.setActivo(false);
        }else{
           
           System.out.println("No existe un proveedor con ese identificador.");
        }
    }

    //retornar la lista 
    public ArrayList<Proveedor> getListaProveedores() {
        return listaProveedores;
    }

    public ArrayList<Proveedor> obtenerProveedoresActivos(){
        
        ArrayList<Proveedor> activos= new ArrayList<>(); 
        for(Proveedor p: listaProveedores){
           if(p.isActivo()==true){
               activos.add(p);
           } 
        
        }
        
        return activos;
    }
    
    public boolean modificarProveedor(int identificador, String nuevoNombre, String nuevoContacto){
        //Buscar el proveedor por su id 
        Proveedor encontrado =buscarProveedor(identificador);

        
        if (encontrado == null){
            System.out.println("No existe un proveedor con ese identificador.");
            return false;
        }

        //Actualizamos solo si no habian vacios 
        if (nuevoNombre != null && !nuevoNombre.isBlank()){ //que no sea nulo o no sean solo espacion en blamco  
            encontrado.setNombreRazonSocial(nuevoNombre.trim()); //.trim solo es para mantener el orden y se vea bien quitando espacis en blanco de adelante y astras al iniciar y finalizar el texto completo   
        }
        if (nuevoContacto != null && !nuevoContacto.isBlank()) {
            encontrado.setContacto(nuevoContacto.trim());
        }

       //si si se hizo devolvera true 
        return true;
       }
    
    public boolean agregarServicioAProveedor(int identificadorProveedor, ServicioProveedor servicio) {
       
        Proveedor encontrado = buscarProveedor(identificadorProveedor);
        if (encontrado == null || servicio == null) {
            return false;
        }
        
        encontrado.agregarServicio(servicio);
        return true;
    } 
    
    
    
    public void guardarEnArchivo(){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NombresArchivos.ARCHIVO_PROVEEDORES.getTexto()))){
            oos.writeObject(this);
        } catch (IOException e){
            System.out.println("Error al guardar los proveedores: "+e.getMessage());
        }
    }

    //es static para que cuando lo llamemos no necesitemos ningun objeto de su tipo masz qu eel nombre de la clase 
    public static GestionProveedores cargarDesdeArchivo(){
        File archivo = new File(NombresArchivos.ARCHIVO_PROVEEDORES.getTexto());
        if (!archivo.exists()){
            return new GestionProveedores();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(NombresArchivos.ARCHIVO_PROVEEDORES.getTexto()))){
            GestionProveedores gestion = (GestionProveedores) ois.readObject();
            return gestion;
        } catch (IOException | ClassNotFoundException e){
            System.out.println("Error al cargar los proveedores: "+e.getMessage());
        }

        return new GestionProveedores();
    }
}