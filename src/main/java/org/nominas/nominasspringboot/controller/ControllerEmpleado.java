package org.nominas.nominasspringboot.controller;

import org.nominas.nominasspringboot.model.entities.Empleado;
import org.nominas.nominasspringboot.respository.EmpleadoRepository;
import org.nominas.nominasspringboot.service.EmpleadoServiceImpl;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ControllerEmpleado {

    public EmpleadoServiceImpl empleadoService;
    private final EmpleadoRepository empleadoRepository;
    public ControllerEmpleado(EmpleadoServiceImpl empleadoService, EmpleadoRepository empleadoRepository) {
        this.empleadoService = empleadoService;
        this.empleadoRepository = empleadoRepository;
    }
    @GetMapping("")
    public String index() {
        return "index";
    }
    @GetMapping("empleados/ListaEmpleados")
    public String obtenerEmpleados(Model model) {
        List<Empleado> lista = empleadoService.obtenerEmpleados();
        model.addAttribute("empleados", lista);
        return "listaempleados";
    }

    @GetMapping("empleados/MostrarSueldo")
    public String obtenerSueldo() {
        return "sueldo";
    }
    @PostMapping("empleados/MostrarSueldo")
    public String mostrarSueldo(@RequestParam String dni, Model model) {

        Empleado e = empleadoService.buscarEmpleado(dni);
        if (e != null) {
            model.addAttribute("empleado", e);
        } else {
            model.addAttribute("error", "No se encontró el empleado");
        }
        return "sueldo";
    }

    @GetMapping("empleados/ModificarEmpleado")
    public String modificarEmpleado(Model model, Empleado e) {
        return "empleadoModificar";
    }
    @PostMapping("empleados/ModificarEmpleado")
    public String buscarEmpleado(Model model,@RequestParam String dni) {

        Empleado empleadoModificar = empleadoService.buscarEmpleado(dni);
        if (empleadoModificar != null) {
            model.addAttribute("empleado", empleadoModificar);
        } else {
            model.addAttribute("error", "No se encontró el empleado");
        }

        return "empleadoModificar";
    }
    @PostMapping("/empleados/ModificarEmpleado/guardar")
    public String modificarEmpleado(@RequestParam String dni,
                                    @RequestParam String nombre,
                                    @RequestParam char sexo,
                                    @RequestParam int anyos,
                                    @RequestParam int categoria) {
        Empleado e = empleadoService.buscarEmpleado(dni);

        e.setNombre(nombre);
        e.setSexo(sexo);
        e.setAnyos(anyos);
        e.setCategoria(categoria);

        empleadoService.modificarEmpleado(e);

        return "index";
    }
}
