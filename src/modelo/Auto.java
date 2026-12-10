package modelo;

public class Auto {
    private String chapa;
    private String marca;
    private String color;
    private long horaEntrada; // millis
    private long horaSalida;

    public Auto(String chapa, String marca, String color, long horaEntrada) {
        this.chapa = chapa;
        this.marca = marca;
        this.color = color;
        this.horaEntrada = horaEntrada;
    }

    public String getChapa() { return chapa; }
    public String getMarca() { return marca; }
    public String getColor() { return color; }
    public long getHoraEntrada() { return horaEntrada; }
    public long getHoraSalida() { return horaSalida; }
    public void setHoraSalida(long h) { this.horaSalida = h; }

    @Override
    public String toString() {
        return chapa + " | " + marca + " | " + color;
    }
}