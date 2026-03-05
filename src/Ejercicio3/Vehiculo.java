package Ejercicio3;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Vehiculo {
    private String marca;
    private String modelo;
    private double cargaPermitida;
    private Date fechaAdquisicion;
    private List<Viaje> listaViajes;

    public Vehiculo(String marca, String modelo, double cargaPermitida, Date fechaAdquisicion) {
        this.marca = marca;
        this.modelo = modelo;
        this.cargaPermitida = cargaPermitida;
        this.fechaAdquisicion = fechaAdquisicion;
        this.listaViajes = new ArrayList<>();
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public double getCargaPermitida() {
        return cargaPermitida;
    }

    public Date getFechaAdquisicion() {
        return fechaAdquisicion;
    }

    public List<Viaje> getListaViajes() {
        return listaViajes;
    }

    public void agregarViaje(Viaje viaje) {
        listaViajes.add(viaje);
    }

    public void eliminarViaje(Viaje viaje) {
        listaViajes.remove(viaje);
    }

    @Override
    public String toString() {
        return "->Vehiculo:\n" +
                "-Marca: " + marca + "\n" +
                "-Modelo: " + modelo + "\n" +
                "-Carga Maxima:" + cargaPermitida + "\n" +
                "-Fecha de Adquisicion: " + fechaAdquisicion + "\n" +
                "-Lista de Viajes: " + "\n" + listaViajes + "\n";
    }
}
