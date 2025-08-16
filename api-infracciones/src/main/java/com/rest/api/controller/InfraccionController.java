package com.rest.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rest.dto.InfraccionPagoRequestDto;
import com.rest.dto.InfraccionPagoResponseDto;
import com.rest.dto.InfraccionRequestDto;
import com.rest.model.Articulo;
import com.rest.model.Infraccion;
import com.rest.model.Liquidacion;
import com.rest.service.InfraccionService;

@RestController
@RequestMapping("/api")
public class InfraccionController {
	
	@Autowired
	private InfraccionService infraccionService;
	
	
	    @GetMapping("/service-up")
	    public String obtenerInfracciones() {
	        return "Hola mundo";
	    }
	    
	    @PostMapping("/nuevaInfraccion")
	    public InfraccionRequestDto nuevaInfraccion(@RequestBody InfraccionRequestDto infracciones) {
	    	

	        if (infracciones != null && infracciones.getInfracciones() != null) {
	            System.out.println("Infracciones recibidas: " + infracciones.getInfracciones().size());

	            // Iterar sobre la lista de infracciones
	            for (Infraccion infraccion : infracciones.getInfracciones()) {
	                System.out.println("Folio: " + infraccion.getFolio());
	                System.out.println("Marca: " + infraccion.getMarca());

	                if (infraccion.getInfractor() != null) {
	                    System.out.println("Nombre del infractor: " + infraccion.getInfractor().getNombre());
	                }

	                if (infraccion.getLiquidacion() != null) {
	                    for (Liquidacion liquidacion : infraccion.getLiquidacion()) {
	                        System.out.println("Línea CAP: " + liquidacion.getLinea_cap());

	                        if (liquidacion.getArticulo() != null) {
	                            for (Articulo articulo : liquidacion.getArticulo()) {
	                                System.out.println("ID del artículo: " + articulo.getId());
	                            }
	                        }
	                    }
	                }
	            }

	            return infracciones;
	        } else {
	            return infracciones;
	        }
	    }
	    
	    @PostMapping("/infringment/update-payment")
	    public ResponseEntity<InfraccionPagoResponseDto> actualizaPagoInfraccion(@RequestBody InfraccionPagoRequestDto datosPago) {
	    	InfraccionPagoResponseDto infraccionPago = infraccionService.updatePagoInfraccion(datosPago);
	    return new ResponseEntity<>(infraccionPago, HttpStatus.OK);
	    }

}
