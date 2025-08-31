package com.esercizio.cf.service;

import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import com.esercizio.cf.bean.InfoPersona;
import com.esercizio.cf.exceptions.CodiceFiscaleServiceException;

@Service
public class CodiceFiscaleService implements CodiceFiscaleServiceInterface {
	
	/*
	 * Esporre un api rest in spring boot che dato un codice fiscale restituisca 
	 * data di nascita ed età. Il tutto interrogabile da swagger
	 * Puoi mandarmi il link quando lo hai svolto su github.
	 */

	/*
		struttura cf: AAAAAA YYMDD ZZZZ C
		
		AAA AAA → prime 6 lettere: cognome (3) + nome (3).
		Derivate dalle consonanti e vocali secondo regole precise.
		Non servono a ricavare età o data.
		
		YYMDD → parte centrale: data di nascita e sesso.
		YY = ultime due cifre dell’anno di nascita.
		M = lettera che rappresenta il mese di nascita.
		DD = giorno di nascita.
		
		Per le donne viene aggiunto 40 al giorno.
		Es: 12 → uomo nato il 12; 52 → donna nata il 12.
		
		ZZZZ → codice catastale del comune di nascita (oppure dello Stato estero, se nato fuori Italia).

		C → ultimo carattere di controllo (calcolato da un algoritmo).
	 */
	
	/*
	 	Mappatura delle lettere con la loro corrispondenza mensile
	 
	 	| Mese      | Lettera |
		| --------- | ------- |
		| Gennaio   | A       |
		| Febbraio  | B       |
		| Marzo     | C       |
		| Aprile    | D       |
		| Maggio    | E       |
		| Giugno    | H       |
		| Luglio    | L       |
		| Agosto    | M       |
		| Settembre | P       |
		| Ottobre   | R       |
		| Novembre  | S       |
		| Dicembre  | T       |
	 */
	
	//mio cf → FCIMNL89S30H501L
	
	@Override
	public InfoPersona getEtaAndDataDiNascitaDaCf(String codiceFiscale) throws CodiceFiscaleServiceException {
		Assert.isTrue(StringUtils.isNotBlank(codiceFiscale), "Nessun codice fiscale indicato");
        try {
        	// verifico la lunghezza del codice fiscale, che nel caso di un cf italiano standard è sempre 16 caratteri
        	if (codiceFiscale.length() != 16) {
        	    throw new CodiceFiscaleServiceException("Il codice fiscale deve essere lungo 16 caratteri");
        	}
        	
        	// recupero anno
        	String stringAnno = codiceFiscale.substring(6, 8);
        	// verifico che la stringa sia composta da esattamente due cifre numeriche
            if (!stringAnno.matches("\\d{2}")) {
                throw new CodiceFiscaleServiceException("Dati errati nella posizione dell'anno: " + stringAnno);
            }
            int anno = Integer.parseInt(stringAnno);
            
            // recupero il mese dalla mappatura utilizzata per i mesi nel codice fiscale
            char valoreCfMese = codiceFiscale.charAt(8);
            int mese = getNumeroMese(valoreCfMese);
            if (mese == -1) {
            	String lettereMesiConsentite = "A-B-C-D-E-H-L-M-P-R-S-T";
                throw new CodiceFiscaleServiceException("Dati errati nella posizione del mese. "
                		+ "Valore indicato " + valoreCfMese + 
                		" mentre quelli consentiti sono " + lettereMesiConsentite);
            }

            // recupero giorno
            String stringaGiorno = codiceFiscale.substring(9, 11);
            if (!stringaGiorno.matches("\\d{2}")) {
                throw new CodiceFiscaleServiceException("Dati errati nella posizione del giorno: " + stringaGiorno);
            }
            int giorno = Integer.parseInt(codiceFiscale.substring(9, 11));
            // se il giorno > 31 allora stiamo parlando di una donna, quindi sottraggo 40
            if (giorno > 31) {
            	giorno -= 40;
            }
            if (giorno < 1 || giorno > 31) {
                throw new CodiceFiscaleServiceException(
                    "Valore indicato per il giorno di nascita non valido. " +
                    "Range atteso: 01–31 (uomo) oppure 41–71 (donna). " +
                    "Valore inserito " + stringaGiorno + " interpretato come giorno " + giorno
                );
            }

            // Se anno < anno corrente %100 → 2000+, altrimenti 1900+
            int annoCorrente = LocalDate.now().getYear() % 100;
            int annoCompleto = (anno <= annoCorrente) ? 2000 + anno : 1900 + anno;

            LocalDate dataDiNascita = LocalDate.of(annoCompleto, mese, giorno);
            int eta = Period.between(dataDiNascita, LocalDate.now()).getYears();
            
            InfoPersona response = new InfoPersona();
            response.setDataDiNascita(dataDiNascita);
            response.setEta(eta);

            return response;
        } catch (CodiceFiscaleServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new CodiceFiscaleServiceException("Codice fiscale fornito non valido", e);
        }
    }
	
	private int getNumeroMese(char letteraCorrMese) {
		Map<Character, Integer> mesiMap = new HashMap<>();
		mesiMap.put('A', 1);
		mesiMap.put('B', 2);
		mesiMap.put('C', 3);
		mesiMap.put('D', 4);
		mesiMap.put('E', 5);
		mesiMap.put('H', 6);
		mesiMap.put('L', 7);
		mesiMap.put('M', 8);
		mesiMap.put('P', 9);
		mesiMap.put('R', 10);
		mesiMap.put('S', 11);
		mesiMap.put('T', 12);

		return mesiMap.getOrDefault(letteraCorrMese, -1);
	}

}
