import java.util.Scanner;

public class ValidadorPerfilUsuario {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("--- VALIDACION DE PERFIL DE USUARIO ---");

        System.out.print("Ingresa tu nombre de usuario: ");
        String nombreUsuario = scanner.nextLine();

        System.out.print("Ingresa tu edad: ");
        int edad = scanner.nextInt();

        System.out.print("Ingresa el saldo de tu cuenta: ");
        double saldoCuenta = scanner.nextDouble();

        scanner.nextLine();

        System.out.print("Eres usuario premium? (true/false): ");
        boolean esPremium = scanner.nextBoolean();


        boolean accesoExclusivo = (edad >= 18) && esPremium;
        boolean calificaPromocion = (saldoCuenta > 1000) || (edad < 25);
        boolean perfilIncompleto = (saldoCuenta == 0) || (!nombreUsuario.equals("invitado"));
        boolean perfilActivoTotal = (!perfilIncompleto) && (accesoExclusivo || calificaPromocion);



        System.out.println("\n--- RESULTADOS DEL PERFIL ---");
        System.out.println("Nombre: " + nombreUsuario);
        System.out.println("Edad: " + edad);
        System.out.println("Saldo en Cuenta: " + saldoCuenta);
        System.out.println("Es Premium: " + esPremium);

        System.out.println("\nAcceso Exclusivo: " + accesoExclusivo);
        System.out.println("Califica para Promocion: " + calificaPromocion);
        System.out.println("Perfil Incompleto: " + perfilIncompleto);
        System.out.println("Perfil Activo Total: " + perfilActivoTotal);

        scanner.close();
    }
}
