import java.util.Scanner;

public class DemoPabellonCirugia {

    public static void main(String[] args) {
        DemoPabellonCirugia demo = new DemoPabellonCirugia();
        demo.procesa();
    }

    private PabellonCirugia[] lista;

    public DemoPabellonCirugia() {
        lista = new PabellonCirugia[6];
    }

    public void procesa() {
        Scanner tcld = new Scanner(System.in);

        for (int i = 0; i < lista.length; i++) {
            System.out.println("Pabellón " + (i + 1));

            System.out.print("Número: ");
            int numero = tcld.nextInt();
            tcld.nextLine();

            System.out.print("Especialidad: ");
            String especialidad = tcld.nextLine();

            lista[i] = new PabellonCirugia(numero, especialidad);
        }

        for (int i = 0; i < lista.length; i++) {
            if (i % 2 == 0) {
                lista[i].setEstado(Estado.OCUPADO);
            }
        }

        System.out.println("\nListado de pabellones:");
        for (int i = 0; i < lista.length; i++) {
            System.out.println("Posición " + i + ": " + lista[i]);
        }

        System.out.println("\nPabellones con números repetidos:");
        boolean hayIguales = false;

        for (int i = 0; i < lista.length; i++) {
            for (int j = i + 1; j < lista.length; j++) {
                if (lista[i].equals(lista[j])) {
                    hayIguales = true;
                    System.out.println("Coinciden en posiciones: " + i + " y " + j);
                }
            }
        }

        if (!hayIguales) {
            System.out.println("No hay pabellones iguales.");
        }
    }
}