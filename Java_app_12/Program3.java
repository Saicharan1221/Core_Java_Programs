package mathametics.program;

import mathametics.twodshapesinheritence.Square1;
import mathametics.twodshapesinheritence.Rectangle1;
import static java.lang.System.out;
import java.util.*;
class Program3{
	public static void main(String[] args){
		Square1 square=new Square1(6,"SQUARE");
		var areaOFSquare=square.calculationArea();
		var sideLength=square.getSideLength();
		var perimeterOFSquare=square.calculationPerimeter();
		var shapeName=square.getShapeName();
		
		Rectangle1  rectangle=new Rectangle1(6,8,"Rectangle");
		var areaOfRectangle=rectangle.calculationRectangleArea();
		var sideLen=rectangle.getSideLength();
		var perimeterOfRectangle=rectangle.calculationRectanglePerimeter();
		var shapeName1=rectangle.getShapeName();
		
		out.println("Name of Shape : "+shapeName1);
		out.println("Length od shape : "+sideLen);
		out.println("Area : "+areaOfRectangle);
		out.println("Perimeter : "+perimeterOfRectangle);
		
		
		out.println(" Name of Shape : "+shapeName);
		out.println("Length od shape : "+sideLength);
		out.println(" Area : "+areaOFSquare);
		out.println(" Perimeter : "+perimeterOFSquare);
		
		
		
		
		
	}
}	