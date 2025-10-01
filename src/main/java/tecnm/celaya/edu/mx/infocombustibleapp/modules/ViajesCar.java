package tecnm.celaya.edu.mx.infocombustibleapp.modules;

public class ViajesCar {
    private int id;
    private String marca;
    private String modelo;
    private String color;
    private String tipoTransmision;
    private String tipoFreno;
    private int numeroPuertas;
    private String fotografia;
    private String origen;
    private String destino;
    private int kilometrajeInicial;
    private int kilometrajeFinal;
    private int litrosConsumidos;

    // Constructors
    public ViajesCar(int id, String marca, String modelo, String color, String tipoTransmision, String tipoFreno, int numeroPuertas, String fotografia, String origen, String destino, int kilometrajeInicial, int kilometrajeFinal, int litrosConsumidos) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.tipoTransmision = tipoTransmision;
        this.tipoFreno = tipoFreno;
        this.numeroPuertas = numeroPuertas;
        this.fotografia = fotografia;
        this.origen = origen;
        this.destino = destino;
        this.kilometrajeInicial = kilometrajeInicial;
        this.kilometrajeFinal = kilometrajeFinal;
        this.litrosConsumidos = litrosConsumidos;
    }

    public ViajesCar(int id, String marca, String modelo, int kilometrajeInicial,int kilometrajeFinal, int litrosConsumidos)
    {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.kilometrajeInicial = kilometrajeInicial;
        this.kilometrajeFinal = kilometrajeFinal;
        this.litrosConsumidos = litrosConsumidos;
    }

    public ViajesCar(){
        // No-arg constructor, requerido por JavaFX para la instanciación
    }

    // --- Getters ---
    public int getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getColor() {
        return color;
    }

    public String getTipoTransmision() {
        return tipoTransmision;
    }

    public String getTipoFreno() {
        return tipoFreno;
    }

    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public String getFotografia() {
        return fotografia;
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }

    public int getKilometrajeInicial() {
        return kilometrajeInicial;
    }

    public int getKilometrajeFinal() {
        return kilometrajeFinal;
    }

    public int getLitrosConsumidos() {
        return litrosConsumidos;
    }

    // --- Setters ---
    public void setId(int id) {
        this.id = id;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setTipoTransmision(String tipoTransmision) {
        this.tipoTransmision = tipoTransmision;
    }

    public void setTipoFreno(String tipoFreno) {
        this.tipoFreno = tipoFreno;
    }

    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }

    public void setFotografia(String fotografia) {
        this.fotografia = fotografia;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public void setKilometrajeInicial(int kilometrajeInicial) {
        this.kilometrajeInicial = kilometrajeInicial;
    }

    public void setKilometrajeFinal(int kilometrajeFinal) {
        this.kilometrajeFinal = kilometrajeFinal;
    }

    public void setLitrosConsumidos(int litrosConsumidos) {
        this.litrosConsumidos = litrosConsumidos;
    }
}
