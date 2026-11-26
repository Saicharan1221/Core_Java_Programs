package com.codegnan.app.javaapp24.program;
import com.codegnan.app.javaapp24.mathematics.shape.twoD.Square;
import static java.lang.System.out;
public class MainProgram{
	public static void main(String[] args){
		Square square =new Square("SQUARE",6);
		
		var shapeName=square.getShapeName();
		var sideLength=square.getSideLength();
		var area=square.calculateArea();
		var perimeter= square.calculatePerimeter();
		var colorName =square.fillColor("BLUE");
		out.println("color Name : "+colorName);
		out.println("Shape Name : "+shapeName);
		out.println("side Length: "+sideLength);
		out.println("Area of the "+shapeName+" : "+area);
		out.println("perimeter of the "+shapeName+" : "+perimeter);
		
		
	}
	
}