package app;

import modelos.Cliente;
import modelos.EstadoReserva;
import modelos.Reserva;
import servicios.Restaurante;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.IntSummaryStatistics;

public class Main {

    static void main() {

        Restaurante r1 = new Restaurante("4 Vientos");
        Cliente c1 = new Cliente("11111111A", "Antonio", "845697123", "antoñico@mail.com", "Albox");
        Cliente c2 = new Cliente("22222222B", "Jose Luis", "845762139", "pepelu@mail.com", "Garrucha");
        Cliente c3 = new Cliente("33333333C", "Miguel", "852741966", "miguelillo@mail.com", "Mojacar");
        Cliente c4 = new Cliente("44444444D", "Pedro", "123214562", "p@mail.com", "Vera");
        Cliente c5 = new Cliente("55555555E", "Javier", "123363525", "javi@mail.com", "Garrucha");
        Cliente c6 = new Cliente("66666666F", "Martin", "875496569", "martineitor@mail.com", "Antas");
        Cliente c7 = new Cliente("77777777G", "Caty", "456985287", "catalina@mail.com", "Cuevas");
        Cliente c8 = new Cliente("88888888H", "Isa", "875465892", "isosceles@mail.com", "Antas");

        r1.addCliente(c1);
        r1.addCliente(c2);
        r1.addCliente(c3);
        r1.addCliente(c4);
        r1.addCliente(c5);
        r1.addCliente(c6);
        r1.addCliente(c7);
        r1.addCliente(c8);

        LocalDate hoy = LocalDate.now();

// Reservas
        r1.addReservas(new Reserva(c1, hoy.plusDays(1), LocalTime.of(10, 20), 2, 50.0, EstadoReserva.PENDIENTE, "Terraza"));
        r1.addReservas(new Reserva(c2, hoy.plusDays(2), LocalTime.of(12, 3), 4, 80.0, EstadoReserva.CONFIRMADA, "Interior"));
        r1.addReservas(new Reserva(c3, hoy.plusDays(3), LocalTime.of(1, 35), 6, 100.0, EstadoReserva.ATENDIDA, "Terraza"));
        r1.addReservas(new Reserva(c4, hoy.plusDays(2), LocalTime.of(6, 50), 3, 70.0, EstadoReserva.CANCELADA, "Barra"));
        r1.addReservas(new Reserva(c5, hoy.plusDays(3), LocalTime.of(13, 45), 8, 120.0, EstadoReserva.PENDIENTE, "Terraza"));
        r1.addReservas(new Reserva(c6, hoy.plusDays(1), LocalTime.of(18, 30), 5, 40.0, EstadoReserva.CONFIRMADA, "Interior"));
        r1.addReservas(new Reserva(c7, hoy.plusDays(4), LocalTime.of(19, 15), 2, 65.0, EstadoReserva.ATENDIDA, "Barra"));
        r1.addReservas(new Reserva(c8, hoy.plusDays(5), LocalTime.of(11, 10), 7, 150.0, EstadoReserva.CANCELADA, "Terraza"));
        r1.addReservas(new Reserva(c1, hoy.plusDays(2), LocalTime.of(21, 20), 3, 90.0, EstadoReserva.PENDIENTE, "Barra"));
        r1.addReservas(new Reserva(c2, hoy.plusDays(3), LocalTime.of(23, 35), 6, 111.0, EstadoReserva.CONFIRMADA, "Interior"));
        r1.addReservas(new Reserva(c3, hoy.plusDays(1), LocalTime.of(17, 40), 4, 25.0, EstadoReserva.ATENDIDA, "Terraza"));
        r1.addReservas(new Reserva(c4, hoy.plusDays(6), LocalTime.of(14, 55), 2, 45.0, EstadoReserva.CANCELADA, "Salón"));
        r1.addReservas(new Reserva(c5, hoy.plusDays(5), LocalTime.of(0, 50), 10, 125.0, EstadoReserva.PENDIENTE, "Salón"));
        r1.addReservas(new Reserva(c6, hoy.plusDays(4), LocalTime.of(11, 59), 5, 190.0, EstadoReserva.CONFIRMADA, "Interior"));
        r1.addReservas(new Reserva(c7, hoy.plusDays(2), LocalTime.of(16, 42), 3, 65.0, EstadoReserva.ATENDIDA, "Barra"));

        IO.println("----- 1 ----- getReservasConfirmadas");
        r1.getReservasConfirmadas(LocalDate.now().plusDays(1)).forEach(IO::println);

        IO.println("----- 2 ----- getReservasGrandes");
        r1.getReservasGrandes(3).forEach(IO::println);

        IO.println("----- 3 ----- getPrimeraCancelada");
        r1.getPrimeraCancelada().ifPresent(IO::println);

        IO.println("----- 4 ----- getReservasOrdenadas");
        r1.getReservasOrdenadas(LocalDate.now().plusDays(2)).forEach(IO::println);

        IO.println("----- 5 ----- getClientesReservasGrandes");
        r1.getClientesReservasGrandes().forEach(IO::println);

        IO.println("----- 6 ----- getTotalPrevistoAtendidas");
        IO.println(r1.getTotalPrevistoAtendidas());

        IO.println("----- 7 ----- getReservasPorEstado");
        r1.getReservasPorEstado()
                .forEach((k, v ) -> IO.println(k + ": " + v));

        IO.println("----- 8 ----- getReservasPorZona");
        r1.getReservasPorZona()
                .forEach((k, v ) -> IO.println(k + ": " + v));

        IO.println("----- 9 ----- getReservasAgrupadasPorFecha");
        r1.getReservasAgrupadasPorFecha()
                .forEach((k, v ) -> IO.println(k + ": " + v));

        IO.println("----- 11 ----- getTotalPrevistoAgrupadoPorFecha");
        r1.getTotalPrevistoAgrupadoPorFecha()
                .forEach((k, v ) -> IO.println(k + ": " + v));

        IO.println("----- 12 ----- getEstadisticasNumPersonas");
        IntSummaryStatistics stats = r1.getEstadisticasNumPersonas();
        System.out.println("Media: " + stats.getAverage());
        System.out.println("Maximo: " + stats.getMax());
        System.out.println("Minimo: " + stats.getMin());
        System.out.println("Suma: " + stats.getSum());

        IO.println("----- 13 ----- getClientesOrdenados");
        r1.getClientesOrdenados().forEach(IO::println);

        IO.println("----- 14 ----- getReservasFuturasAgrupadasPorFecha");
        r1.getReservasFuturasAgrupadasPorFecha()
                        .forEach((k, v ) -> IO.println(k + ": " + v));

        IO.println("----- 15 ----- getPorcentajeCanceladas");
        IO.println(r1.getPorcentajeCanceladas());

    }
}
