package com.example.carbemi.service;

import com.example.carbemi.entity.Utilisateur;
import com.example.carbemi.repository.UtilisateurRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UtilisateurRepository repo;
    public CustomUserDetailsService(UtilisateurRepository repo) { this.repo = repo; }
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Utilisateur u = repo.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Not found"));
        return org.springframework.security.core.userdetails.User
                .withUsername(u.getEmail())
                .password(u.getMotDePasse())
                .roles(u.getRole().name())
                .build();
    }
}
