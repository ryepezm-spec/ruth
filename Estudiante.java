public class Estudiante {
    private String nombre;
    private int nivel;

    public Estudiante(String nombre, int nivel) {
        this.nombre = nombre;
        this.nivel = nivel;
    }

    public void mostrarInformacion() {
        System.out.println("=== FICHA ACADEMICA ===");
        System.out.printf("Estudiante: %s%n", nombre);
        System.out.printf("Nivel: %d%n", nivel);
    }
}
