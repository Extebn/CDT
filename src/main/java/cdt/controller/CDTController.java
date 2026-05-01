package cdt.controller;

import java.io.Serializable;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import cdt.model.CDTModel;

@Named("cdtController")
@ViewScoped
public class CDTController implements Serializable {

    private double inversion;
    private double interes;
    private double plazo;

    private double ganancia;
    private double valorFuturo;
    private double impuesto;

    private CDTModel model = new CDTModel();

    public void calcular() {
        ganancia = model.calcularGanancia(inversion, interes, plazo);
        valorFuturo = model.calcularValorFuturo(inversion, ganancia);
        impuesto = model.calcularImpuesto(ganancia);
    }

	public double calcularGanancia(double inversion, double interes, double plazo) {
		return model.calcularGanancia(inversion, interes, plazo);
	}

	public double calcularValorFuturo(double inversion, double ganancia) {
		return model.calcularValorFuturo(inversion, ganancia);
	}

	public double calcularImpuesto(double ganancia) {
		return model.calcularImpuesto(ganancia);
	}

	public int hashCode() {
		return model.hashCode();
	}

	public boolean equals(Object obj) {
		return model.equals(obj);
	}

	public String toString() {
		return model.toString();
	}

	public double getInversion() {
		return inversion;
	}

	public void setInversion(double inversion) {
		this.inversion = inversion;
	}

	public double getInteres() {
		return interes;
	}

	public void setInteres(double interes) {
		this.interes = interes;
	}

	public double getPlazo() {
		return plazo;
	}

	public void setPlazo(double plazo) {
		this.plazo = plazo;
	}

	public double getGanancia() {
		return ganancia;
	}

	public void setGanancia(double ganancia) {
		this.ganancia = ganancia;
	}

	public double getValorFuturo() {
		return valorFuturo;
	}

	public void setValorFuturo(double valorFuturo) {
		this.valorFuturo = valorFuturo;
	}

	public double getImpuesto() {
		return impuesto;
	}

	public void setImpuesto(double impuesto) {
		this.impuesto = impuesto;
	}

	public CDTModel getModel() {
		return model;
	}

	public void setModel(CDTModel model) {
		this.model = model;
	}
	
	

    
}