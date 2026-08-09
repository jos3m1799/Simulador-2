public class Simulador2 {

    public static void main(String[] args) {

        // Banco principal
        Banco bancoUniversitario = new Banco("Banco Universitario");

        // Clientes
        Cliente ana = new Cliente("Ana Lopez", "001");
        Cliente carlos = new Cliente("Carlos Perez", "002");
        Cliente maria = new Cliente("Maria Gomez", "003");

        // Cuentas
        CuentaBancaria cuenta1001 =
            new CuentaBancaria("1001", ana, 2000.00);

        CuentaBancaria cuenta1002 =
            new CuentaBancaria("1002", carlos, 1200.00);

        CuentaBancaria cuenta1003 =
            new CuentaBancaria("1003", maria, 500.00);

        // Registrar cuentas
        bancoUniversitario.registrarCuenta(cuenta1001);
        bancoUniversitario.registrarCuenta(cuenta1002);
        bancoUniversitario.registrarCuenta(cuenta1003);

        // Tarjetas
        Tarjeta tarjeta001 =
            new Tarjeta("TAR-001", "1234", cuenta1001);

        Tarjeta tarjeta002 =
            new Tarjeta("TAR-002", "2345", cuenta1002);

        Tarjeta tarjeta003 =
            new Tarjeta("TAR-003", "3456", cuenta1003);

        // Registrar tarjetas
        bancoUniversitario.registrarTarjeta(tarjeta001);
        bancoUniversitario.registrarTarjeta(tarjeta002);
        bancoUniversitario.registrarTarjeta(tarjeta003);

        // Cajero
        CajeroAutomatico cajero =
            new CajeroAutomatico(bancoUniversitario);


        System.out.println("===== PRUEBAS DE AUTENTICACION =====");

        probarSinAutenticacion(cajero);

        boolean incorrecto =
            cajero.autenticar("TAR-001", "9999");

        System.out.println(
            "Ingreso con PIN incorrecto: " + incorrecto
        );

        boolean correcto =
            cajero.autenticar("TAR-001", "1234");

        System.out.println(
            "Ingreso con PIN correcto: " + correcto
        );


        System.out.println("\n===== OPERACIONES =====");


        // 1. Ana deposita Q300
        System.out.println("Deposito de Ana:");
        System.out.println(
            cajero.depositar(300.00)
        );


        // 2. Carlos retira Q400
        cambiarUsuario(
            cajero,
            "TAR-002",
            "2345"
        );

        System.out.println("Retiro de Carlos:");
        System.out.println(
            cajero.retirar(400.00)
        );


        // 3. Ana transfiere Q700 a Maria
        cambiarUsuario(
            cajero,
            "TAR-001",
            "1234"
        );

        System.out.println("Transferencia Ana -> Maria:");
        System.out.println(
            cajero.transferir("1003", 700.00)
        );


        // 4. Maria intenta retirar Q1500
        cambiarUsuario(
            cajero,
            "TAR-003",
            "3456"
        );

        System.out.println("Intento de retiro de Maria:");
        System.out.println(
            cajero.retirar(1500.00)
        );


        // 5. Carlos transfiere Q250 a Ana
        cambiarUsuario(
            cajero,
            "TAR-002",
            "2345"
        );

        System.out.println("Transferencia Carlos -> Ana:");
        System.out.println(
            cajero.transferir("1001", 250.00)
        );


        System.out.println("\n===== SALDOS FINALES =====");

        mostrarSaldo(
            cajero,
            "TAR-001",
            "1234",
            "Ana"
        );

        mostrarSaldo(
            cajero,
            "TAR-002",
            "2345",
            "Carlos"
        );

        mostrarSaldo(
            cajero,
            "TAR-003",
            "3456",
            "Maria"
        );
    }


    // Cambia la tarjeta que esta usando el cajero
    public static void cambiarUsuario(
        CajeroAutomatico cajero,
        String tarjeta,
        String pin) {

        cajero.cerrarSesion();
        cajero.autenticar(tarjeta, pin);
    }


    // Comprueba que no se pueda operar sin autenticacion
    public static void probarSinAutenticacion(
        CajeroAutomatico cajero) {

        try {

            cajero.consultarSaldo();

        } catch (IllegalStateException e) {

            System.out.println(
                "Operacion sin autenticar: BLOQUEADA"
            );
        }
    }


    // Autentica una tarjeta y muestra su saldo
    public static void mostrarSaldo(
        CajeroAutomatico cajero,
        String tarjeta,
        String pin,
        String cliente) {

        cambiarUsuario(
            cajero,
            tarjeta,
            pin
        );

        System.out.println(
            cliente + ": Q"
            + cajero.consultarSaldo()
        );
    }
}
