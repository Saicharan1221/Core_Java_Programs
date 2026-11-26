package program.threedshapes;
import static java.lang.System.out;
public class Cylinder{		
	public double  radius;
	public double height;
	public double pi=3.14;
	
	public Cylinder(double cylRadius , double cylHeight ){
		radius=cylRadius;
		height=cylHeight;
	}
	public double calculationVolume(){
		double volume=pi*(radius*radius)*height;
		
		return volume;
	}
	public double calculationSurfaceArea(){
		double surfaceArea=(2*(pi)*radius*height) + (2*(pi)*radius*radius);
		
		return surfaceArea;
	}
	
}