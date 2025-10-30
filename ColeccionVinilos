import java.util.ArrayList;

public class ColeccionVinilos {
    private ArrayList<Vinilo> vinilos;
    private final int MAX_VINILOS = 100;

    public ColeccionVinilos() {
        vinilos = new ArrayList<>();
    }

    public boolean agregarVinilo(String artista, String disco, String anio) {
        if (vinilos.size() >= MAX_VINILOS) {
            System.out.println("No se puede agregar más vinilos. Capacidad máxima alcanzada.");
            return false;
        }
        vinilos.add(new Vinilo(artista, disco, anio));
        return true;
    }

    public boolean buscarArtista(String artista) {
        for (Vinilo v : vinilos) {
            if (v.getArtista().equalsIgnoreCase(artista)) {
                return true;
            }
        }
        return false;
    }

    public int totalVinilos() {
        return vinilos.size();
    }

    public int espaciosDisponibles() {
        return MAX_VINILOS - vinilos.size();
    }

    public void mostrarColeccion() {
        int i = 1;
        for (Vinilo v : vinilos) {
            System.out.println("Fila " + i + ": " + v.toString());
            i++;
        }
    }

    public void mostrarBusquedaArtista(String artista) {
        System.out.println("\nBuscar artista: " + artista);
        if (buscarArtista(artista)) {
            System.out.println("El artista " + artista + " sí está en la colección.");
        } else {
            System.out.println("El artista " + artista + " no está en la colección.");
        }
    }
}