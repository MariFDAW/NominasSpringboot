package org.nominas.nominasspringboot.controller;

import org.nominas.nominasspringboot.model.entities.Empleado;
import org.nominas.nominasspringboot.respository.EmpleadoRepository;
import org.nominas.nominasspringboot.service.EmpleadoServiceImpl;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@org.springframework.web.bind.annotation.RestController
@RequestMapping("/apiEmpleados")
public class ApiController {


    public EmpleadoServiceImpl empleadoService;
    private final EmpleadoRepository empleadoRepository;
    public ApiController(EmpleadoServiceImpl empleadoService, EmpleadoRepository empleadoRepository) {
        this.empleadoService = empleadoService;
        this.empleadoRepository = empleadoRepository;
    }

    @GetMapping("empleados/ListaEmpleados")
    public List<Empleado> obtenerEmpleados() {
        List<Empleado> lista = empleadoService.obtenerEmpleados();
        return lista;
    }

    @GetMapping("empleados/{dni}/MostrarSueldo")
    public Double mostrarSueldo(@PathVariable String dni) {

        Empleado e = empleadoService.buscarEmpleado(dni);
        double sueldo = e.getSueldo();
        return sueldo;
    }
}
