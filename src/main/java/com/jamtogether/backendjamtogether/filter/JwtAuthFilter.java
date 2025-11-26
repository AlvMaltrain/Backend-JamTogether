package com.jamtogether.backendjamtogether.filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.jamtogether.backendjamtogether.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component //  Marcamos esto como un "componente" de Spring
public class JwtAuthFilter extends OncePerRequestFilter { //  Se ejecuta UNA vez por petición

    @Autowired
    private JwtService jwtService; // El servicio que sabe leer tokens

    @Autowired
    private UserDetailsService userDetailsService; // El "asistente" que sabe buscar usuarios

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        //  Obtenemos el "Header" de autorización de la petición
        final String authHeader = request.getHeader("Authorization");

        // Si no hay header o no empieza con "Bearer ", pasamos al siguiente filtro
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Extraemos el token (quitando el "Bearer ")
        final String jwt = authHeader.substring(7);
        final String userEmail;

        try {
            //  Usamos el JwtService para extraer el email del token
            userEmail = jwtService.extractUsername(jwt);
        } catch (Exception e) {
            // Si el token está malformado o expirado, simplemente no hacemos nada y pasamos
            filterChain.doFilter(request, response);
            return;
        }

        // Si tenemos email Y el usuario NO está ya autenticado en el contexto
        if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            
            // Cargamos los detalles del usuario desde la BD
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);

            // Verificamos si el token es válido (compara el token con los detalles del usuario)
            if (jwtService.isTokenValid(jwt, userDetails)) {
                
                // El token es válido. Creamos una "sesión" de autenticación
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null, // No necesitamos credenciales (password) aquí
                        userDetails.getAuthorities() // Usamos los roles (ej: "USER")
                );
                
                authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );
                
                // 11. Guardamos la autenticación en el "Contexto de Seguridad"
                // Spring Security ahora sabe que este usuario está autenticado
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        
        // 12. Pasamos la petición al siguiente filtro en la cadena
        filterChain.doFilter(request, response);
    }
}
