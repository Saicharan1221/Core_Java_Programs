package mathametics.program;
import mathametics.twodshapes.Square;
import static java.lang.System.out;
import java.util.*;
class Program1{
	public static void main(String[] args){
		Square square=new Square(6,"SQUARE");
		var areaOFSquare=square.calculationArea();
		var sideLength=square.getShapeName();
		var perimeterOFSquare=square.calculationPerimeter();
		var shapeName=square.getShapeName();
		
		out.println(" Name of Shape : "+shapeName);
		out.println("Length od shape : "+sideLength);
		out.println(" Area : "+areaOFSquare);
		out.println(" Perimeter : "+perimeterOFSquare);
		
		
		
		
	}
}	