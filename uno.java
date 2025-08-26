// Clase base Vehiculo
class Vehiculo {
    protected String placa;
    protected String tipo;

    public Vehiculo(String placa, String tipo) {
        this.placa = placa;
        this.tipo = tipo;
    }

    public String getPlaca() {
        return placa;
    }

    public String getTipo() {
        return tipo;
    }

    public double calcularTarifa(int horas) {
        return horas * 2000; // tarifa base genérica
    }
}

// Subclase Carro
class Carro extends Vehiculo {
    public Carro(String placa) {
        super(placa, "Carro");
    }

    @Override
    public double calcularTarifa(int horas) {
        return horas * 3000; // tarifa específica para carros
    }
}

// Subclase Moto
class Moto extends Vehiculo {
    public Moto(String placa) {
        super(placa, "Moto");
    }

    @Override
    public double calcularTarifa(int horas) {
        return horas * 1500; // tarifa específica para motos
    }
}

// Clase Parqueadero
class Parqueadero {
    private String nombre;

    public Parqueadero(String nombre) {
        this.nombre = nombre;
    }

    public void registrarEntrada(Vehiculo v) {
        System.out.println("Entró un " + v.getTipo() + " con placa: " + v.getPlaca());
    }

    public void registrarSalida(Vehiculo v, int horas) {
        double pago = v.calcularTarifa(horas);
        System.out.println("Salió un " + v.getTipo() + " con placa: " + v.getPlaca());
        System.out.println("Horas: " + horas + " — Total a pagar: $" + pago);
    }
}

// Clase Main para ejecutar
public class uno {
    public static void main(String[] args) {
        Parqueadero p = new Parqueadero("Parking Center S.A.S.");

        Vehiculo carro = new Carro("ABC123");
        Vehiculo moto = new Moto("XYZ987");

        p.registrarEntrada(carro);
        p.registrarSalida(carro, 3);

        p.registrarEntrada(moto);
        p.registrarSalida(moto, 4);
    }
}
