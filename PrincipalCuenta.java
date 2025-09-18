import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalCuenta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Cuenta> cuentas = new ArrayList<>();
        int actual = -1; // índice de la cuenta seleccionada

        System.out.println("======================================");
        System.out.println("   CLI de Prueba - Clase Cuenta");
        System.out.println("======================================");

        boolean salir = false;
        while (!salir) {
            System.out.println("\nMenú principal");
            System.out.println("1) Crear Cuenta");
            System.out.println("2) Conocer la cantidad de Cuentas Creadas");
            System.out.println("3) Listar Cuentas");
            System.out.println("4) Seleccionar Cuenta actual");
            System.out.println("5) Depositar");
            System.out.println("6) Retirar");
            System.out.println("7) Consultar Saldo");
            System.out.println("8) Consultar Estado (toString)");
            System.out.println("9) Cambiar nombre del cuentaHabiente");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            switch (op) {
                case "1": { // Crear cuenta
                    System.out.print("Saldo inicial: ");
                    String linea = sc.nextLine().trim();
                    double saldo;
                    try {
                        saldo = Double.parseDouble(linea);
                    } catch (NumberFormatException e) {
                        System.out.println("Número inválido, se usará 0.0");
                        saldo = 0.0;
                    }

                    System.out.print("¿Desea ingresar el nombre de la cuenta ahora? (s/n): ");
                    String resp = sc.nextLine().trim();

                    Cuenta c;
                    if (resp.equalsIgnoreCase("s")) {
                        System.out.print("Nombre de la cuenta: ");
                        String nombre = sc.nextLine().trim();
                        c = new Cuenta(nombre, saldo);
                    } else {
                        c = new Cuenta(saldo);
                        System.out.println("Puede crear o cambiar el nombre más adelante.");
                    }

                    cuentas.add(c);
                    actual = cuentas.size() - 1;
                    System.out.println("Cuenta creada y seleccionada (índice " + actual + ").");
                    break;
                }
                case "2": { // Cantidad de cuentas
                    System.out.println("Cantidad de cuentas creadas: " + Cuenta.getCantCuentasCreadas());
                    break;
                }
                case "3": { // Listar
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas.");
                    } else {
                        System.out.println("Índice | Código | Saldo");
                        for (int i = 0; i < cuentas.size(); i++) {
                            Cuenta c = cuentas.get(i);
                            System.out.printf("  %d    | %s | %.2f%n",
                                    i,
                                    c.getCodCuenta(),
                                    c.getSaldo());
                        }
                    }
                    break;
                }
                case "4": { // Seleccionar
                    if (cuentas.isEmpty()) {
                        System.out.println("Cree una cuenta primero.");
                        break;
                    }
                    System.out.print("Índice de la cuenta a seleccionar: ");
                    String idxS = sc.nextLine().trim();
                    try {
                        int idx = Integer.parseInt(idxS);
                        if (idx >= 0 && idx < cuentas.size()) {
                            actual = idx;
                            System.out.println("Cuenta índice " + actual + " seleccionada.");
                        } else {
                            System.out.println("Índice fuera de rango.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Índice inválido.");
                    }
                    break;
                }
                case "5": { // Depositar
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.print("Monto a depositar: ");
                    String s = sc.nextLine().trim();
                    try {
                        double monto = Double.parseDouble(s);
                        double nuevoSaldo = cuentas.get(actual).depositar(monto);
                        System.out.printf("Depósito exitoso. Saldo actual: %.2f%n", nuevoSaldo);
                    } catch (NumberFormatException e) {
                        System.out.println("Número inválido, no se depositó.");
                    }
                    break;
                }
                case "6": { // Retirar
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.print("Monto a retirar: ");
                    String s = sc.nextLine().trim();
                    try {
                        double monto = Double.parseDouble(s);
                        double nuevoSaldo = cuentas.get(actual).retirar(monto);
                        System.out.printf("Saldo actual: %.2f%n", nuevoSaldo);
                    } catch (NumberFormatException e) {
                        System.out.println("Número inválido, no se retiró.");
                    }
                    break;
                }
                case "7": { // Consultar saldo
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.printf("Saldo disponible: %.2f%n", cuentas.get(actual).getSaldo());
                    break;
                }
                case "8": { // Estado completo
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.println(cuentas.get(actual).toString());
                    break;
                }
                case "9": {
                if (actual < 0 || cuentas.isEmpty()) {
                    System.out.println("Debe crear y seleccionar una cuenta primero.");
                    break;
                }
                System.out.print("Ingrese el nuevo nombre: ");
                String nuevoNombre = sc.nextLine().trim();
                cuentas.get(actual).setNombreCuentaHabiente(nuevoNombre);
                System.out.println("Nombre actualizado con éxito.");
                break;
                }
                case "0": {
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;
                }
                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }
}