package Clases;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class GestionProveedores implements Serializable{

    private ArrayList<Proveedor> listaProveedores;

    public GestionProveedores(){
        this.listaProveedores = new ArrayList<>();
    }

    public int generarIdentificador(){
        int mayor = 0;

        for (Proveedor p : listaProveedores){
            if (p.getIdentificador() > mayor){
                mayor = p.getIdentificador();
            }
        }

        return mayor + 1;
    }

    public void agregarProveedor(String nombreRazonSocial, String contacto){
        int codigo = generarIdentificador();

        Proveedor nuevo = new Proveedor(codigo, nombreRazonSocial, contacto, true);

        listaProveedores.add(nuevo);
    }

    public Proveedor buscarProveedor(int identificador){
        for (Proveedor p : listaProveedores) {
            if (p.getIdentificador() == identificador){
                return p;
            }
        }

        return null;
    }

    public void eliminarProveedor(int identificador){
        Proveedor encontrado = buscarProveedor(identificador);

        if (encontrado != null){
            listaProveedores.remove(encontrado);
        }
    }

    public ArrayList<Proveedor> getListaProveedores() {
        return listaProveedores;
    }

    public void guardarEnArchivo(String rutaArchivo){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaArchivo))){
            oos.writeObject(this);
        } catch (IOException e){
            e.getMessage();
        }
    }

    public static GestionProveedores cargarDesdeArchivo(String rutaArchivo){
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()){
            return new GestionProveedores();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(rutaArchivo))){
            GestionProveedores gestion = (GestionProveedores) ois.readObject();
            return gestion;
        } catch (IOException | ClassNotFoundException e){
            e.getMessage();
        }

        return new GestionProveedores();
    }
}