package com.example.banquewsrest.web;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.example.banquewsrest.entities.Compte;
import com.example.banquewsrest.repositories.CompteRepository;
import java.util.List;

@Component
@Path("/banque")
public class CompteJAXRSAPI {

    @Autowired
    private CompteRepository compteRepository;

    @GET
    @Path("/comptes")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<Compte> getAll() {
        return compteRepository.findAll();
    }

    @GET
    @Path("/comptes/{id}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response getById(@PathParam("id") Long id) {
        return compteRepository.findById(id)
                .map(compte -> Response.ok(compte).build())
                .orElseThrow(() -> new NotFoundException("Compte not found"));
    }
}

