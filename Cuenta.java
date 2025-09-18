import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Cuenta {
    
    // Atributos de instancia
    private String codCuenta = "cta-";
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;

    // Atributo de clase
    private static int cantCuentasCreadas = 0;

    // Constructores
    public Cuenta(String nombreCuentaHabiente, double pSaldo) {
        this.nombreCuentaHabiente = nombreCuentaHabiente;
        this.saldo = pSaldo;
        cantCuentasCreadas++;
        this.codCuenta = codCuenta + cantCuentasCreadas;
        this.fechaCreacion = establecerFechaCreacion();
    }

    public Cuenta(double pSaldo) {
        this.saldo = pSaldo;
        cantCuentasCreadas++;
        this.codCuenta = codCuenta + cantCuentasCreadas;
        this.fechaCreacion = establecerFechaCreacion();
    }

    // Métodos privados
    private String establecerFechaCreacion() {
        Date fecha = new Date(System.currentTimeMillis());
        DateFormat formato = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        return formato.format(fecha);
    }

    private boolean validarRetiro(double monto) {
        return saldo >= monto;
    }

    // Métodos de instancia
    public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
        this.nombreCuentaHabiente = pNombreCuentaHabiente;
    }

    public String getCodCuenta() {
        return codCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public double depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            cantDepositosRealizados++;
        }
        return saldo;
    }

    public double retirar(double monto) {
        if (validarRetiro(monto)) {
            saldo -= monto;
            cantRetirosExitososRealizados++;
        }
        return saldo;
    }

    public String toString() {
        return "Cuenta: " + codCuenta +
               " | Nombre: " + nombreCuentaHabiente +
               " | Saldo: " + saldo +
               " | Fecha creación: " + fechaCreacion +
               " | Depósitos realizados: " + cantDepositosRealizados +
               " | Retiros exitosos: " + cantRetirosExitososRealizados;
    }

    // Método de clase
    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }
}
