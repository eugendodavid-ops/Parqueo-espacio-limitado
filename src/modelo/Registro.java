package modelo;

public class Registro {
    private String chapa;
    private String marca;
    private String color;
    private long horaEntrada;
    private long horaSalida;
    private double monto;

    public Registro(String chapa, String marca, String color,
                    long horaEntrada, long horaSalida, double monto) {
        this.chapa = chapa;
        this.marca = marca;
        this.color = color;
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
        this.monto = monto;
    }

    public String getChapa() { return chapa; }
    public String getMarca() { return marca; }
    public String getColor() { return color; }
    public long getHoraEntrada() { return horaEntrada; }
    public long getHoraSalida() { return horaSalida; }
    public double getMonto() { return monto; }

    @Override
    public String toString() {
        return chapa + " | " + marca + " | " + color
             + " | entrada=" + horaEntrada + " | salida=" + horaSalida
             + " | monto=$" + monto;
    }
}