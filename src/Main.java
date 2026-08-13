public class Main {
    public static void main(String[] args) {

        Perro miPerro = new Perro("Firulais", 3, "Carlos", "Labrador");
        Gato miGato = new Gato("Luna", 2, "Ana", true);
        Ave miAve = new Ave("Piolin", 1, "Juan", 150.5);
        Clinica miClinica = new Clinica("VetCare Central", "Calle 123");

        Conejo miConejo = new Conejo("Bugs", 4, "Lucas");

        // 1.
        System.out.println("FICHAS DE PACIENTES");
        Animal[] pacientes = { miPerro, miGato, miAve, miConejo };

        for (Animal paciente : pacientes) {
            paciente.imprimirFicha();
        }

        // 2.
        System.out.println("\nVACUNACIÓN");
        miPerro.registrarVacuna("Rabia");
        miGato.registrarVacuna("Leucemia Felina");

        // 3.
        System.out.println("\nSEGUROS");
        Asegurable[] asegurables = { miPerro, miGato, miClinica };

        for (Asegurable asegurable : asegurables) {
            System.out.println("Póliza: " + asegurable.obtenerNumeroPoliza() +
                    " | Prima Anual: $" + asegurable.calcularPrimaSeguro());
        }
    }
}