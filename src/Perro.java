class Perro extends Animal implements Vacunable, Asegurable {
    private String raza;
    private int vacunas;

    public Perro(String nombre, int edad, String nombreDueno, String raza) {
        super(nombre, edad, nombreDueno);
        this.raza = raza;
        this.vacunas = 0;
    }

    @Override
    public double calcularCostoConsulta() {
        return 45000 + (3000 * edad);
    }

    @Override
    public void registrarVacuna(String nombre) {
        System.out.println("Vacunando al perro " + this.nombre + " con: " + nombre);
        vacunas++;
    }

    @Override
    public int getVacunasAplicadas() {
        return vacunas;
    }

    @Override
    public double calcularPrimaSeguro() {
        return 80000 * edad;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "POL-PERRO-" + nombre.toUpperCase();
    }
}