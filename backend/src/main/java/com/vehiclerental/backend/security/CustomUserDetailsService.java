package com.vehiclerental.backend.security;

import com.vehiclerental.backend.entity.Employee;
import com.vehiclerental.backend.repository.EmployeeRepository;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final EmployeeRepository employeeRepository;

    public CustomUserDetailsService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String usuario)
            throws UsernameNotFoundException {

        Employee employee = employeeRepository.findByUsuario(usuario)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Empleado no encontrado"));

        return User.builder()
                .username(employee.getUsuario())
                .password(employee.getContrasenia())
                .authorities("ROLE_USER")
                .build();
    }
}
