package org.nominas.nominasspringboot.respository;



import org.nominas.nominasspringboot.model.entities.Empleado;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.Function;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, String> {
    
}
