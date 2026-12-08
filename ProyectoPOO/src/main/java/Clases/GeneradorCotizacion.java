/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 *
 * @author Javier Eduardo
 */

/*En este metodo Generamos la forma en que se va a distrubir el contenido 
de las cotizaciones de cada evento, y el formato en que se organizara en el
arhivo .txt
*/
public class GeneradorCotizacion {
    
    public static void generar(Evento evento, File archivo)
            throws IOException {

        // Validar el evento
        if (evento == null) {
            throw new IllegalArgumentException(
                    "No hay un evento seleccionado.");
        }

        // Validar que tenga servicios
        if (evento.getServiciosEvento() == null
                || evento.getServiciosEvento().isEmpty()) {

            throw new IllegalArgumentException(
                    "El evento no tiene servicios contratados.");
        }

        // Cargar proveedores
        GestionProveedores gestion =
                GestionProveedores.cargarDesdeArchivo();

        // Crear el contenido del documento
        StringBuilder contenido = new StringBuilder();

        DateTimeFormatter formatoFecha =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Obtener los totales del evento
        double subtotal = evento.getCostoSubtotal();
        double isv = subtotal * 0.15;
        double total = subtotal + isv;

        // ENCABEZADO
        contenido.append("============================================================\n");
        contenido.append("              EVENTOS Y MAS, S. DE R.L.\n");
        contenido.append("============================================================\n");

        contenido.append(String.format(
                "Cotizacion No.: COT-%d-%03d%n",
                LocalDate.now().getYear(),
                evento.getIndice()));

        contenido.append("Fecha de emision: ")
                .append(LocalDate.now().format(formatoFecha))
                .append("\n");

        contenido.append("------------------------------------------------------------\n");

        // DATOS DEL CLIENTE Y EVENTO
        contenido.append("Cliente: ")
                .append(evento.getNombreCliente()).append("\n");

        contenido.append("Contacto: ")
                .append(evento.getContactoCliente()).append("\n");

        contenido.append("Evento: ")
                .append(evento.getNombreEvento()).append("\n");

        contenido.append("Tipo: ")
                .append(evento.getTipoEvento()).append("\n");

        contenido.append("Fecha del evento: ")
                .append(evento.getFechaEvento().format(formatoFecha))
                .append("\n");

        contenido.append("Hora: ")
                .append(evento.getHoraEvento()).append("\n");

        contenido.append("Lugar: ")
                .append(evento.getLugarEvento()).append("\n");

        contenido.append("Duracion: ")
                .append(evento.getDuracionHorasEvento())
                .append(" horas\n");

        contenido.append("Invitados: ")
                .append(evento.getCantidadInvitados()).append("\n");

        contenido.append("------------------------------------------------------------\n");

        // ENCABEZADOS DE LOS SERVICIOS
        contenido.append(String.format(
                "%-22s %-18s %-13s %9s %6s %11s%n",
                "DESCRIPCION",
                "PROVEEDOR",
                "UNIDAD",
                "C/U",
                "CANT.",
                "SUBTOTAL"));

        contenido.append("------------------------------------------------------------\n");

        // RECORRER LOS SERVICIOS CONTRATADOS
        for (ServicioProveedor servicio
                : evento.getServiciosEvento()) {

            String nombreProveedor =
                    buscarProveedor(servicio, gestion);

            int cantidad =
                    obtenerCantidad(servicio, evento);

            double costoUnitario =
                    servicio.getCostoUnitario();

            double subtotalServicio =
                    servicio.calcularCobro(evento);

            contenido.append(String.format(
                    Locale.US,
                    "%-22s %-18s %-13s %9.2f %6d %11.2f%n",
                    servicio.getDescripcion(),
                    nombreProveedor,
                    servicio.getUnidadCobro().getTexto(),
                    costoUnitario,
                    cantidad,
                    subtotalServicio));
        }

        contenido.append("------------------------------------------------------------\n");

        // MOSTRAR LOS TOTALES
        contenido.append(String.format(
                Locale.US,
                "%52s L. %11.2f%n",
                "SUBTOTAL:",
                subtotal));

        contenido.append(String.format(
                Locale.US,
                "%52s L. %11.2f%n",
                "ISV 15%:",
                isv));

        contenido.append(String.format(
                Locale.US,
                "%52s L. %11.2f%n",
                "TOTAL:",
                total));

        contenido.append("============================================================\n");

        // CONDICIONES DE LA COTIZACION
        contenido.append(
                "Cotizacion valida por 15 dias.\n"
                + "Se requiere 50% de anticipo para confirmar.\n");

        // GUARDAR EL ARCHIVO TXT
        Files.writeString(
                archivo.toPath(),
                contenido.toString(),
                StandardCharsets.UTF_8);
    }

    // OBTENER LA CANTIDAD SEGUN LA UNIDAD DE COBRO
    private static int obtenerCantidad(
            ServicioProveedor servicio, Evento evento) {

        switch (servicio.getUnidadCobro()) {

            case POR_INVITADO:
                return evento.getCantidadInvitados();

            case POR_EVENTO:
                return 1;

            case POR_HORA:
                return evento.getDuracionHorasEvento();

            default:
                return 0;
        }
    }

    // BUSCAR EL PROVEEDOR DEL SERVICIO
    private static String buscarProveedor(
            ServicioProveedor servicioBuscado,
            GestionProveedores gestion) {

        for (Proveedor proveedor : gestion.getListaProveedores()) {

            for (ServicioProveedor servicio
                    : proveedor.getListaServicios()) {

                if (servicio.getDescripcion().equals(
                        servicioBuscado.getDescripcion())
                        && servicio.getCategoria()
                                == servicioBuscado.getCategoria()
                        && servicio.getUnidadCobro()
                                == servicioBuscado.getUnidadCobro()
                        && Double.compare(
                                servicio.getCostoUnitario(),
                                servicioBuscado.getCostoUnitario()) == 0) {

                    return proveedor.getNombreRazonSocial();
                }
            }
        }

        return "No identificado";
    }
}
