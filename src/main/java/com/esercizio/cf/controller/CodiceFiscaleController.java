package com.esercizio.cf.controller;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.esercizio.cf.response.ErrorResponse;
import com.esercizio.cf.response.JsonResponse;
import com.esercizio.cf.service.CodiceFiscaleService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/codicefiscale")
@Tag(name = "API per codice fiscale", description = "API per estrarre informazioni su un individuo dal codice fiscale")
public class CodiceFiscaleController {

	private static final Logger logger = LoggerFactory.getLogger(CodiceFiscaleController.class);
	
	@Autowired
	private CodiceFiscaleService cfService;

    @GetMapping("/get/eta-e-data-di-nascita/{cf}")
    @Operation(summary = "Estrai data di nascita e età", description = "Restituisce la data di nascita e l'età dal codice fiscale")
    public JsonResponse getEtaAndDataDiNascitaDaCf(
    		@Parameter(description = "Codice fiscale della persona", required = true) 
    		@PathVariable("cf") String cf) {
    	JsonResponse jsonResponse = new JsonResponse();
		ErrorResponse errorObj = null;
		String error = null;
		try {
			jsonResponse.setResponse(cfService.getEtaAndDataDiNascitaDaCf(cf));
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			error = e.getMessage();
		} finally {
			if (StringUtils.isNotBlank(error)) {
				errorObj = new ErrorResponse();
				errorObj.setCustomerMessage(error);
				jsonResponse.setErrorObj(errorObj);
			}
		}
		return jsonResponse;
    }
}
