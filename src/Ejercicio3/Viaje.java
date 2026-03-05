package Ejercicio3;
import java.util.Date;


public class Viaje {
    private String ciudadDestino;
    private String direccion;
    private Date fechaSalidaViaje;
    private Date fechaRetornoViaje;
    private String descripcionCarga;
    private double montoViaje;

    public Viaje(String ciudadDestino, String direccion, Date fechaSalidaViaje, Date fechaRetornoViaje, String descripcionCarga, double montoViaje) {
        this.ciudadDestino = ciudadDestino;
        this.direccion = direccion;
        this.fechaSalidaViaje = fechaSalidaViaje;
        this.fechaRetornoViaje = fechaRetornoViaje;
        this.descripcionCarga = descripcionCarga;
        this.montoViaje = montoViaje;
    }

    public String getCiudadDestino() {
        return ciudadDestino;
    }

    public String getDireccion() {
        return direccion;
    }

    public Date getFechaSalidaViaje() {
        return fechaSalidaViaje;
    }

    public Date getFechaRetornoViaje() {
        return fechaRetornoViaje;
    }

    public String getDescripcionCarga() {
        return descripcionCarga;
    }

    public double getMontoViaje() {
        return montoViaje;
    }

    @Override
    public String toString() {
        return "->Viaje:\n" +
                "-Ciudad de Destino:" + ciudadDestino + "\n" +
                "-Direccion: " + direccion + "\n" +
                "-Fecha de Salida: " + fechaSalidaViaje + "\n" +
                "-Fecha de Retorno: " + fechaRetornoViaje + "\n" +
                "-Descripcion de la Carga: " + descripcionCarga + "\n" +
                "-Monto del Viaje: " + montoViaje + "\n";
    }
}
