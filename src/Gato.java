class Gato extends Animal implements Vacunable, Asegurable {
    private boolean esEsterilizado;
    private int vacunas;

    public Gato(String nombre, int edad, String nombreDueno, boolean esEsterilizado) {
        super(nombre, edad, nombreDueno);
        this.esEsterilizado = esEsterilizado;
        this.vacunas = 0;
    }

    @Override
    public double calcularCostoConsulta() {
        return 38000;
    }

    @Override
    public void registrarVacuna(String nombre) {
        System.out.println("Vacunando al gato " + this.nombre + " con: " + nombre);
        vacunas++;
    }

    @Override
    public int getVacunasAplicadas() {
        return vacunas;
    }

    @Override
    public double calcularPrimaSeguro() {
        if (esEsterilizado) {
            return 120000;
        } else {
            return 200000;
        }
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "POL-GATO-" + nombre.toUpperCase();
    }
}