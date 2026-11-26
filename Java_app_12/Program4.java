package mathametics.program;

import mathametics.threedshapesinheritence.Cube;
import mathametics.threedshapesinheritence.Cylinder;
import static java.lang.System.out;
import java.util.*;
class Program4{
	public static void main(String[] args){
		Scanner sc =new Scanner(System.in);
		
		
		Cube cube=new Cube(),"cube");
		var volume=cube.calculationVolume();
		var surface=cube.calculationSurface();
		var shapeName=cube.getShapeName();
	
		Cylinder cylinder=new Cylinder(4,5,"cylinder");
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