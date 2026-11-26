package mathametics.program;
import mathametics.twodshapes.Rectangle;
import static java.lang.System.out;
import java.util.*;
class Program2{
	public static void main(String[] args){
		Rectangle  rectangle=new Rectangle(6,8,"Rectangle");
		var areaOfRectangle=rectangle.calculationRectangleArea();
		var sideLen=rectangle.getSideLength();
		var perimeterOfRectangle=rectangle.calculationRectanglePerimeter();
		var shapeName=rectangle.getShapeName();
		
		out.println("Name of Shape : "+shapeName);
		out.println("Length od shape : "+sideLen);
		out.println("Area : "+areaOfRectangle);
		out.println("Perimeter : "+perimeterOfRectangle);
		
		
		
		
	}
}	