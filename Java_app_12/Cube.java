package mathametics.threedshapesinheritence;
import mathametics.shapes.BasicThreeDShapes;
import static java.lang.System.out;
public class Cube extends BasicThreeDShapes{		
	public double side;
	
	public Cube(double cbSide, String shpName){
		side=cbSide;
		shapeName=shpName;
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