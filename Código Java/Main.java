import java.util.*;

// Clase base Vehiculo
class Vehiculo {
    protected String placa;
    protected Date horaEntrada;

    public Vehiculo(String placa) {
        this.placa = placa;
        this.horaEntrada = new Date(); // se registra la entrada automática
    }

    public String getPlaca() {
        return placa;
    }

    public Date getHoraEntrada() {
        return horaEntrada;
    }

    public void registrarEntrada() {
        this.horaEntrada = new Date();
    }
}

// Subclase Carro
class Carro extends Vehiculo {
    private String tipo = "Carro";

    public Carro(String placa) {
        super(placa);
    }

    public String getTipo() {
        return tipo;
    }
}

// Subclase Moto
class Moto extends Vehiculo {
    private String tipo = "Moto";

    public Moto(String placa) {
        super(placa);
    }

    public String getTipo() {
        return tipo;
    }
}

// Clase Ticket
class Ticket {
    private static int contador = 1;
    private int idTicket;
    private Vehiculo vehiculo;
    private Date horaEntrada;
    private Date horaSalida;
    private double costo;

    public Ticket(Vehiculo vehiculo) {
        this.idTicket = contador++;
        this.vehiculo = vehiculo;
        this.horaEntrada = vehiculo.getHoraEntrada();
    }

    public void cerrarTicket() {
        this.horaSalida = new Date();
        calcularCosto();
    }

    public void calcularCosto() {
        long tiempo = (horaSalida.getTime() - horaEntrada.getTime()) / (1000 * 60 * 60); // horas
        if (tiempo == 0) tiempo = 1; // mínimo 1 hora
        this.costo = tiempo * 2000; // tarifa fija por hora
    }

    public double getCosto() {
        return costo;
    }

    public String getPlacaVehiculo() {
        return vehiculo.getPlaca();
    }

    @Override
    public String toString() {
        return "Ticket #" + idTicket + " - Placa: " + vehiculo.getPlaca() +
               " - Entrada: " + horaEntrada +
               " - Salida: " + (horaSalida != null ? horaSalida : "En curso") +
               " - Costo: " + costo;
    }
}

// Clase Parqueadero
class Parqueadero {
    private String nombre;
    private int capacidad;
    private List<Ticket> ticketsActivos;

    public Parqueadero(String nombre, int capacidad) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.ticketsActivos = new ArrayList<>();
    }

    public void registrarEntrada(Vehiculo vehiculo) {
        if (ticketsActivos.size() < capacidad) {
            Ticket ticket = new Ticket(vehiculo);
            ticketsActivos.add(ticket);
            System.out.println("Entrada registrada: " + vehiculo.getPlaca());
        } else {
            System.out.println("Parqueadero lleno!");
        }
    }

    public void registrarSalida(String placa) {
        for (Ticket t : ticketsActivos) {
            if (t.getPlacaVehiculo().equals(placa)) {
                t.cerrarTicket();
                System.out.println("Salida registrada: " + t);
                ticketsActivos.remove(t);
                return;
            }
        }
        System.out.println("Vehículo con placa " + placa + " no encontrado.");
    }

    public void reporteDiario() {
        System.out.println("=== Reporte Diario del Parqueadero " + nombre + " ===");
        for (Ticket t : ticketsActivos) {
            System.out.println(t);
        }
    }
}

// Clase principal
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Parqueadero parqueadero = new Parqueadero("Parking Center S.A.S.", 3);

        Vehiculo carro1 = new Carro("ABC123");
        Vehiculo moto1 = new Moto("XYZ789");

        parqueadero.registrarEntrada(carro1);
        parqueadero.registrarEntrada(moto1);

        Thread.sleep(2000); // simula tiempo de parqueo

        parqueadero.registrarSalida("ABC123");

        parqueadero.reporteDiario();
    }
}