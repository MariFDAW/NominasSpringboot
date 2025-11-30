package org.nominas.nominasspringboot.service;

import org.nominas.nominasspringboot.model.entities.Empleado;
import org.nominas.nominasspringboot.respository.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmpleadoServiceImpl{
    
    private final EmpleadoRepository empleadoRepository;

    public EmpleadoServiceImpl(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    public List<Empleado> obtenerEmpleados() {
        return empleadoRepository.findAll();
    }


    public Empleado buscarEmpleado(String dni) {
        return empleadoRepository.findById(dni).orElse(null);
    }


    public Double obtenerSueldoEmpleado(String dni) {

        final int[] SUELDO_BASE = {50000, 70000, 90000, 11000, 13000, 15000, 17000, 19000, 21000, 23000};

        Empleado e = empleadoRepository.findById(dni).orElse(null);

        double sueldo = SUELDO_BASE[e.getCategoria()] + 5000 * e.getAnyos();

        e.setSueldo(sueldo);
        empleadoRepository.save(e);

        return sueldo;
    }


    public Empleado modificarEmpleado(Empleado empleado) {
        empleado.setSueldo(obtenerSueldoEmpleado(empleado.getDni()));
        return empleadoRepository.save(empleado);
    }

}
