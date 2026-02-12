package exercicios.reserva;

public abstract class Reserva {

    public void reservar() {
        System.out.println("Reserva realizada");
    }

    public void reservar(String data) {
        System.out.println("Reserva feita para o dia " + data);
    }

    public void reservar(String data, int pessoa) {
        System.out.println("Reserva feita para o dia " + data + " para " + pessoa + " pessoas");
    }
}
