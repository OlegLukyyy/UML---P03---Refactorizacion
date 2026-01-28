package agenda.app;

/**
 * Clase de la capa de aplicación que gestiona el menú principal de la Agenda.
 * Muestra las opciones disponibles y retorna la opción seleccionada por el
 * usuario.
 */
public class Menu {

    private Consola consola;

    /**
     * Crea un menú que utilizará una consola para mostrar opciones e interactuar
     * con el usuario.
     *
     * @param consola Consola utilizada para leer y escribir información.
     */
    public Menu(Consola consola) {
        this.consola = consola;
    }

    /**
     * Muestra el menú principal con todas las opciones disponibles y solicita al
     * usuario que seleccione una opción válida.
     *
     * @return Número de la opción seleccionada por el usuario (0-5).
     */
    public int mostrarMenu() {
        this.consola.escribirLinea("\n===== MENÚ AGENDA =====");
        this.consola.escribirLinea("1. Agregar contacto");
        this.consola.escribirLinea("2. Listar contactos");
        this.consola.escribirLinea("3. Buscar contacto");
        this.consola.escribirLinea("4. Borrar contacto");
        this.consola.escribirLinea("5. Agregar teléfono a contacto");
        this.consola.escribirLinea("0. Salir");

        return this.consola.leerEnteroRango("Seleccione una opción: ", 0, 5);
    }

}
