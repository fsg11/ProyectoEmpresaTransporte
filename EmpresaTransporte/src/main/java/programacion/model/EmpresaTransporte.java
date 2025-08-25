package programacion.model;

import programacion.services.IEmpresaTransporteServices;

import java.util.ArrayList;
import java.util.List;

public class EmpresaTransporte implements IEmpresaTransporteServices {

    public EmpresaTransporte(){}

    private String nombre;
    private List<Propietario> listaPropietarios = new ArrayList<>();
    private List<Vehiculo> ListaVehiculos = new ArrayList<>();


    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public List<Propietario> getListaPropietarios() {
        return listaPropietarios;
    }
    public void setListaPropietarios(List<Propietario> listaPropietarios) {
        this.listaPropietarios = listaPropietarios;
    }

    @Override
    public boolean agregarPropietario(String nombre,
                                      String numeroIdentificacion,
                                      String gmail,
                                      String numeroCelular) {
        Propietario propietario = obtenerPropietario(numeroIdentificacion);
        if(propietario == null){
            propietario = new Propietario();
            propietario.setNombre(nombre);
            propietario.setNumeroidentificacion(numeroIdentificacion);
            propietario.setGmail(gmail);
            propietario.setNumeroCelular(numeroCelular);
            getListaPropietarios().add(propietario);
            return true;
        }else {
            return false;
        }
    }

    public Propietario obtenerPropietario(String numeroIdentificacion) {
        Propietario propietarioEncontrado = null;
        for ( Propietario propietario : getListaPropietarios()) {
            if(propietario.getNumeroidentificacion().equalsIgnoreCase(numeroIdentificacion)){
                propietarioEncontrado = propietario;
                break;
            }
        }
        return propietarioEncontrado;
    }



    public boolean eliminarPropietario(String numeroIdentificacion) {
        Propietario propietario = obtenerPropietario(numeroIdentificacion);
        if(propietario != null){
            getListaPropietarios().remove(propietario);
            return true;
        }else {
            return false;
        }
    }


    public boolean actualizarPropietario(String nombre,
                                         String numeroIdentificacionActual,
                                         String numeroIdentificacion,
                                         String gmail,
                                         String numeroCelular) {
        Propietario propietario = obtenerPropietario(numeroIdentificacionActual);
        if(propietario != null){
            propietario.setNombre(nombre);
            propietario.setNumeroidentificacion(numeroIdentificacion);
            propietario.setGmail(gmail);
            propietario.setNumeroCelular(numeroCelular);
            return true;
        }else {
            return false;
        }
    }


    public boolean agregarVehiculo(String placa, String marca, String modelo, double capacidad) {
        return false;
    }


    public boolean agregarVehiculo(String placa,
                                   String marca,
                                   String modelo,
                                   String color) {
        return false;
    }


    public boolean eliminarVehiculo(String placa) {
        return ListaVehiculos.removeIf(v -> v.getPlaca().equals(placa));
    }

    @Override
    public boolean actualizarVehiculo(String placa, String marca, String modelo, String color) {
        return false;
    }



    public boolean actualizarVehiculo(String placaActual, String placaNueva,
                                      String marca, String modelo, String color) {
        for (Vehiculo vehiculo : ListaVehiculos) {
            if (vehiculo.getPlaca().equals(placaActual)) {
                vehiculo.setPlaca(placaNueva);
                vehiculo.setMarca(marca);
                vehiculo.setModelo(modelo);
                vehiculo.setColor(color);

                return true;
            }
        }
        return false;
    }



}
