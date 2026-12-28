public class Estudiante {
    private String nombre;
    private int nivel;
    private String carrera;

    public Estudiante(String nombre, int nivel, String carrera) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.carrera = carrera;
    }

    public void mostrarInformacion() {
        System.out.println("=== FICHA ACADEMICA ===");
        System.out.printf("Estudiante: %s%n", nombre);
        System.out.printf("Nivel: %d%n", nivel);
        System.out.printf("Carrera: %s%n", carrera);
    }
}
