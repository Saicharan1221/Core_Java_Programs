package mathametics.threedshapes;
import mathametics.shapes.BasicThreeDShapes;
import static java.lang.System.out;
public class Cube extends BasicThreeDShapes{		
	public double side;
	
	public Cube(double cbSide){
		super("cube");
		side=cbSide;
		//shapeName="Cube";
		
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