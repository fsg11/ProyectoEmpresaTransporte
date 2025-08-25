package programacion.factory;

import programacion.model.EmpresaTransporte;
import programacion.model.Propietario;
import programacion.model.VehiculoCarga;
import programacion.model.VehiculoPasajeros;
import programacion.services.IModelFactoryServices;
import programacion.services.IPropietarioServices;

public class ModelFactory implements IModelFactoryServices {

    private static ModelFactory instance;
    private EmpresaTransporte empresaTransporte = new EmpresaTransporte();

    private ModelFactory() {
    }

    public static ModelFactory getInstance() {
        if (instance == null) {
            instance = new ModelFactory();
        }
        return instance;
    }


    public Propietario crearPropietario(String nombre, String numeroidentificacion, String gmail, String celular) {
        Propietario propietario = new Propietario();
        propietario.setNombre(nombre);
        propietario.setNumeroidentificacion(numeroidentificacion);
        propietario.setGmail(gmail);
        propietario.setNumeroCelular(celular);
        return propietario;
    }

    public VehiculoCarga crearVehiculoCarga(String placa, String modelo, String marca,
                                            String color, Propietario propietario,
                                            double capacidadCarga, int numeroEjes) {
        VehiculoCarga vehiculo = new VehiculoCarga();
        vehiculo.setPlaca(placa);
        vehiculo.setModelo(modelo);
        vehiculo.setMarca(marca);
        vehiculo.setColor(color);
        vehiculo.setPropietario(propietario);
        vehiculo.setCapacidadCarga(capacidadCarga);
        vehiculo.setNumeroEjes(numeroEjes);
        return vehiculo;
    }

    public VehiculoPasajeros crearVehiculoPasajeros(String placa,
                                                    String modelo,
                                                    String marca,
                                                    String color, Propietario propietario,
                                                    int numeroMaximoPasajeros) {
        VehiculoPasajeros vehiculo = new VehiculoPasajeros();
        vehiculo.setPlaca(placa);
        vehiculo.setModelo(modelo);
        vehiculo.setMarca(marca);
        vehiculo.setColor(color);
        vehiculo.setPropietario(propietario);
        vehiculo.setNumeroMaximoPasajeros(numeroMaximoPasajeros);
        return vehiculo;
    }


    @Override
    public boolean agregarPropietario(String nombre,
                                      String numeroIdentificacion,
                                      String gmail,
                                      String numeroCelular) {
        return empresaTransporte.agregarPropietario(nombre, numeroIdentificacion, gmail, numeroCelular);
    }

    @Override
    public boolean eliminarPropietario(String numeroIdentificacion) {
        return false;
    }

    @Override
    public boolean actualizarPropietario(String nombre,
                                         String numeroIdentificacionActual,
                                         String numeroIdentificacion,
                                         String gmail,
                                         String numeroCelular) {
        return false;
    }

    public boolean agregarVehiculo(String placa,
                                   String marca,
                                   String modelo,
                                   String color) {
        return empresaTransporte.agregarVehiculo(placa, marca, modelo, color);
    }

    public boolean eliminarVehiculo(String placa) {
        return empresaTransporte.eliminarVehiculo(placa);
    }

    @Override
    public boolean actualizarVehiculo(String placa, String marca, String modelo, String color) {
        return false;
    }

    public boolean actualizarVehiculo(String placaActual, String placaNueva,
                                      String marca, String modelo, String color) {
        return empresaTransporte.actualizarVehiculo(placaActual, placaNueva, marca, modelo, color);
    }

}
