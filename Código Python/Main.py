import time
from datetime import datetime

# Clase base Vehiculo
class Vehiculo:
    def __init__(self, placa):
        self.placa = placa
        self.horaEntrada = datetime.now()

    def registrarEntrada(self):
        self.horaEntrada = datetime.now()

# Subclase Carro
class Carro(Vehiculo):
    def __init__(self, placa):
        super().__init__(placa)
        self.tipo = "Carro"

# Subclase Moto
class Moto(Vehiculo):
    def __init__(self, placa):
        super().__init__(placa)
        self.tipo = "Moto"

# Clase Ticket
class Ticket:
    contador = 1

    def __init__(self, vehiculo):
        self.idTicket = Ticket.contador
        Ticket.contador += 1
        self.vehiculo = vehiculo
        self.horaEntrada = vehiculo.horaEntrada
        self.horaSalida = None
        self.costo = 0

    def cerrarTicket(self):
        self.horaSalida = datetime.now()
        self.calcularCosto()

    def calcularCosto(self):
        tiempo = (self.horaSalida - self.horaEntrada).seconds // 3600
        if tiempo == 0:  # mínimo 1 hora
            tiempo = 1
        self.costo = tiempo * 2000

    def __str__(self):
        return (f"Ticket #{self.idTicket} - Placa: {self.vehiculo.placa} "
                f"- Entrada: {self.horaEntrada.strftime('%H:%M:%S')} "
                f"- Salida: {self.horaSalida.strftime('%H:%M:%S') if self.horaSalida else 'En curso'} "
                f"- Costo: {self.costo}")

# Clase Parqueadero
class Parqueadero:
    def __init__(self, nombre, capacidad):
        self.nombre = nombre
        self.capacidad = capacidad
        self.ticketsActivos = []

    def registrarEntrada(self, vehiculo):
        if len(self.ticketsActivos) < self.capacidad:
            ticket = Ticket(vehiculo)
            self.ticketsActivos.append(ticket)
            print(f"Entrada registrada: {vehiculo.placa}")
        else:
            print("Parqueadero lleno!")

    def registrarSalida(self, placa):
        for ticket in self.ticketsActivos:
            if ticket.vehiculo.placa == placa:
                ticket.cerrarTicket()
                print("Salida registrada:", ticket)
                self.ticketsActivos.remove(ticket)
                return
        print(f"Vehículo con placa {placa} no encontrado.")

    def reporteDiario(self):
        print(f"=== Reporte Diario del Parqueadero {self.nombre} ===")
        for ticket in self.ticketsActivos:
            print(ticket)

# Programa principal
if __name__ == "__main__":
    parqueadero = Parqueadero("Parking Center S.A.S.", 3)

    carro1 = Carro("ABC123")
    moto1 = Moto("XYZ789")

    parqueadero.registrarEntrada(carro1)
    parqueadero.registrarEntrada(moto1)

    time.sleep(2)  # simula tiempo de parqueo

    parqueadero.registrarSalida("ABC123")

    parqueadero.reporteDiario()
