package program;
import mathametics.threedshapes.Cube;
import mathametics.threedshapes.Cylinder;
import static java.lang.System.out;
import java.util.*;
class Program1{
	public static void main(String[] args){
		Cube cube=new Cube(6);
		var volume=cube.calculationVolume();
		var surface=cube.calculationSurface();
		var shapeName=cube.getShapeName();
	
		Cylinder cylinder=new Cylinder(4,5);
		var volume1=cylinder.calculationVolume();
		var surface1=cylinder.calculationSurfaceArea();
		var shapeName1=cube.getShapeName();
		
		out.println("Name of Shape : "+shapeName1);
		out.println("volume : "+volume1);
		out.println("surface : "+surface1);
		
		out.println("Name of Shape : "+shapeName);
		out.println("volume : "+volume);
		out.println("surface : "+surface);

		
		
	}
}	