package com.proyecto.svc_miembros.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.proyecto.svc_miembros.repository.MiembroRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class MiembroService {

    @Autowired
    private MiembroRepository miembroRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    

}
