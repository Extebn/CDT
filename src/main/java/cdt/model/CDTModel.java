package cdt.model;

public class CDTModel {

	
	 private static final double ANIO = 360 ;
	 
	 
	    public double calcularGanancia(double inversion, double interes, double plazo) {
	        return inversion * (interes * (plazo / ANIO));
	    }
	    
	    
	    public double calcularValorFuturo(double inversion, double ganancia) {
	        return inversion + ganancia;
	    }
	    
	    public double calcularImpuesto(double ganancia) {
	        return ganancia * 0.04;
	    }
}
