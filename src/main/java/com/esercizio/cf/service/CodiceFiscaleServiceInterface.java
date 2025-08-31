package com.esercizio.cf.service;

import com.esercizio.cf.bean.InfoPersona;
import com.esercizio.cf.exceptions.CodiceFiscaleServiceException;

public interface CodiceFiscaleServiceInterface {

	InfoPersona getEtaAndDataDiNascitaDaCf(String codiceFiscale) throws CodiceFiscaleServiceException;
}
