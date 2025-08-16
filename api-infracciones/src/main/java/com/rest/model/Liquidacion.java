package com.rest.model;

import java.math.BigDecimal;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Liquidacion {

	private String linea_cap;
    private BigDecimal monto;
    private String fecha_limite;
    private List<Articulo> articulo;
}
