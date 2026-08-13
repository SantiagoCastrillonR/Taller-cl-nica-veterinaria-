abstract class Animal {
    protected String nombre;
    protected int edad;
    protected String nombreDueno;

    public Animal(String nombre, int edad, String nombreDueno) {
        this.nombre = nombre;
        this.edad = edad;
        this.nombreDueno = nombreDueno;
    }

    public abstract double calcularCostoConsulta();

    public void imprimirFicha() {
        System.out.println("Ficha de Paciente");
        System.out.println("Mascota: " + nombre + " | Dueño: " + nombreDueno);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Costo de consulta: $" + calcularCostoConsulta());
    }
}