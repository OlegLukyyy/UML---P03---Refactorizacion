package agenda.app;

import agenda.dominio.Agenda;
import agenda.dominio.Contacto;
import agenda.dominio.Direccion;
import agenda.dominio.Telefono;
import agenda.dominio.TipoTelefono;
import agenda.dominio.TipoVia;
//TODO: Crea todos los atributos y métodos de la clase en base al UML, la documentación y el código que ya tenéis.

/**
 * Clase de la capa de aplicación que gestiona las acciones de la Agenda desde
 * consola.
 */
public class GestorAgenda {

    private Agenda agenda;
    private Consola consola;

    /**
     * Crea un gestor de agenda que utilizará una consola para interactuar con el
     * usuario
     * y una agenda para realizar las operaciones del dominio.
     *
     * @param consola Consola utilizada para leer y escribir información.
     * @param agenda  Agenda sobre la que se realizan las operaciones.
     */
    public GestorAgenda(Consola consola, Agenda agenda) {
        this.consola = consola;
        this.agenda = agenda;
    }

    /**
     * Solicita al usuario los datos de un nuevo contacto, lo crea en la agenda y
     * permite definir su dirección y sus teléfonos.
     */

    public void agregarContacto() {
        int id = this.agenda.getSiguienteId();
        String nombre = this.consola.leerTextoNoVacio("Ingrese el nombre del contacto: ");
        String apellidos = this.consola.leerTextoNoVacio("Ingrese los apellidos del contacto: ");
        String email = this.consola.leerTexto("Ingrese el email del contacto (o deje en blanco): ");

        // Preguntar si desea añadir dirección
        this.consola.escribirLinea("¿Desea añadir una dirección? (s/n)");
        String resp = this.consola.leerTexto("Respuesta: ").trim().toLowerCase();
        Direccion direccion = null;
        if (resp.equals("s") || resp.equals("si")) {
            direccion = this.agregarDireccion();
        }

        Contacto nuevoContacto = new Contacto(id, nombre, apellidos, email == null ? "" : email, direccion);

        // Añadir teléfonos si el usuario lo desea
        this.crearTelefonos(nuevoContacto);

        this.agenda.agregarContacto(nuevoContacto);
        this.consola.escribirLinea("Contacto agregado con ID: " + id);
    }

    /**
     * Pide al usuario los datos de una dirección y la asigna al contacto indicado.
     *
     * @param contacto Contacto al que se le asignará la dirección.
     */

    private Direccion agregarDireccion() {
        TipoVia tipoVia = null;
        boolean valido = false;

        do {
            this.consola.escribirLinea("Tipo de vía:");
            for (TipoVia tv : TipoVia.values()) {
                this.consola.escribirLinea("- " + tv.name());
            }

            String entrada = this.consola.leerTexto("Elige un tipo de vía: ").toUpperCase();

            try {
                tipoVia = TipoVia.valueOf(entrada);
                valido = true;
            } catch (IllegalArgumentException e) {
                this.consola.escribirLinea("Tipo de vía no válido.");
            }
        } while (!valido);

        int numero = this.consola.leerEntero("Ingrese el número de la dirección: ");

        String bloque = this.consola.leerTexto("Ingrese el bloque de la dirección (o deje en blanco): ");
        String escalera = this.consola.leerTexto("Ingrese la escalera de la dirección (o deje en blanco): ");
        String portal = this.consola.leerTexto("Ingrese el portal de la dirección (o deje en blanco): ");
        String letra = this.consola.leerTexto("Ingrese la letra de la dirección (o deje en blanco): ");
        Direccion direccion = new Direccion(tipoVia, numero, bloque == null ? "" : bloque,
                escalera == null ? "" : escalera,
                portal == null ? "" : portal, letra == null ? "" : letra);

        return direccion;
    }

    private void crearTelefonos(Contacto contacto) {
        this.consola.escribirLinea("¿Desea añadir teléfonos al contacto? (s/n)");
        String resp = this.consola.leerTexto("Respuesta: ").trim().toLowerCase();
        if (!(resp.equals("s") || resp.equals("si"))) {
            return;
        }

        int cantidad = this.consola.leerEnteroRango("¿Cuántos teléfonos desea añadir? ", 1, 10);
        for (int i = 0; i < cantidad; i++) {
            String numero = this.consola.leerTextoNoVacio("Ingrese el número de teléfono: ");
            TipoTelefono tipo = this.elegirTipoTelefono();
            Telefono t = new Telefono(numero, tipo);
            contacto.agregarTelefono(t);
        }
    }

    public void listarContactos() {
        for (Contacto c : this.agenda.listarContactos()) {
            this.consola.escribirLinea(c.toString());
        }
    }

    public void buscarContactos() {
        String texto = this.consola.leerTextoNoVacio("Texto de búsqueda: ");
        for (Contacto c : this.agenda.buscarPorNombre(texto)) {
            this.consola.escribirLinea(c.toString());
        }
    }

    public void borrarContacto() {
        int id = this.consola.leerEntero("ID del contacto a eliminar: ");
        boolean ok = this.agenda.eliminarContactoPorId(id);
        if (ok) {
            this.consola.escribirLinea("Contacto eliminado.");
        } else {
            this.consola.escribirLinea("No existe un contacto con ese ID.");
        }
    }

    public void agregarTelefono() {
        int id = this.consola.leerEntero("ID del contacto al que añadir teléfono: ");
        Contacto c = this.agenda.obtenerPorId(id);
        if (c == null) {
            this.consola.escribirLinea("Contacto no encontrado.");
            return;
        }

        String numero = this.consola.leerTextoNoVacio("Ingrese el número de teléfono: ");
        TipoTelefono tipo = this.elegirTipoTelefono();
        Telefono t = new Telefono(numero, tipo);
        c.agregarTelefono(t);
        this.consola.escribirLinea("Teléfono añadido al contacto.");
    }

    private TipoTelefono elegirTipoTelefono() {
        TipoTelefono tipo = null;
        boolean valido = false;

        do {
            this.consola.escribirLinea("Tipo de teléfono:");
            for (TipoTelefono tt : TipoTelefono.values()) {
                this.consola.escribirLinea("- " + tt.name());
            }
            String entrada = this.consola.leerTexto("Elige un tipo de teléfono: ").toUpperCase();
            try {
                tipo = TipoTelefono.valueOf(entrada);
                valido = true;
            } catch (IllegalArgumentException e) {
                this.consola.escribirLinea("Tipo de teléfono no válido.");
            }
        } while (!valido);

        return tipo;
    }

}
