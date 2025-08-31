package com.esercizio.cf.bean;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public class InfoPersona {

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
	private LocalDate dataDiNascita;
    private int eta;

    public InfoPersona() {
    	
    }
    
    public InfoPersona(LocalDate dataDiNascita, int eta) {
        this.dataDiNascita = dataDiNascita;
        this.eta = eta;
    }

	public LocalDate getDataDiNascita() {
		return dataDiNascita;
	}

	public void setDataDiNascita(LocalDate dataDiNascita) {
		this.dataDiNascita = dataDiNascita;
	}

	public int getEta() {
		return eta;
	}

	public void setEta(int eta) {
		this.eta = eta;
	}

}
