public class ProgramaColeccion {
    private ColeccionVinilos coleccion;

    public ProgramaColeccion() {
        coleccion = new ColeccionVinilos();
    }

    public void ejecutar() {
        inicializarVinilos();
        mostrarInformacion();
        buscarArtista("AC-DC");
        mostrarColeccion();
    }

    private void inicializarVinilos() {
        coleccion.agregarVinilo("Iron Maiden", "Iron Maiden", "1980");
        coleccion.agregarVinilo("Iron Maiden", "Killers", "1981");
        coleccion.agregarVinilo("Iron Maiden", "The number of the beast", "1982");
        coleccion.agregarVinilo("AC-DC", "Back in black", "1980");
        coleccion.agregarVinilo("AC-DC", "Highway to Hell", "1979");
        coleccion.agregarVinilo("AC-DC", "Who made who", "1986");
        coleccion.agregarVinilo("Judas Priest", "British steel", "1980");
        coleccion.agregarVinilo("Judas Priest", "Painkiller", "1990");
        coleccion.agregarVinilo("Judas Priest", "Defenders of the faith", "1984");
        coleccion.agregarVinilo("Kiss", "Destroyer", "1976");
    }

    private void mostrarInformacion() {
        System.out.println("Espacio máximo colección: 100");
        System.out.println("Hay un total de: " + coleccion.totalVinilos() + " vinilos en la colección.");
        System.out.println("Hay un total de: " + coleccion.espaciosDisponibles() + " espacios disponibles en la colección.\n");
    }

    private void buscarArtista(String artista) {
        coleccion.mostrarBusquedaArtista(artista);
    }

    private void mostrarColeccion() {
        System.out.println();
        coleccion.mostrarColeccion();
    }
}