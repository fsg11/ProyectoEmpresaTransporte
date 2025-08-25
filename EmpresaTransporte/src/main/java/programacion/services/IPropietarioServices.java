package programacion.services;

import programacion.model.Propietario;

public interface IPropietarioServices {


    boolean agregarPropietario(String nombre,
                               String numeroIdentificacion,
                               String gmail,
                               String numeroCelular);


    boolean eliminarPropietario(String numeroIdentificacion);


    boolean actualizarPropietario(String nombre,
                                  String numeroIdentificacionActual,
                                  String numeroIdentificacion,
                                  String email,
                                  String numeroCelular);

    boolean agregarVehiculo(String placa,
                         String marca,
                         String modelo,
                         String color);

    boolean eliminarVehiculo(String placa);



    boolean actualizarVehiculo(String placa,
                               String marca,
                               String modelo,
                               String color
                               );
}
