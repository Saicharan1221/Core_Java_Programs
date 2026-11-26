package program.threedshapes;
import static java.lang.System.out;
public class Cube{		
	public double side;
	
	public Cube(double cbSide){
		side=cbSide;
	}
	public double calculationVolume(){
		double volume= side*side*side;
		
		return volume;
	}
	public double calculationSurface(){
		double surfaceArea= 6.0*side*side;
		
		return surfaceArea;
	}
	
}