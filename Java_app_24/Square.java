package com.codegnan.app.javaapp24.mathematics.shape.twoD;
import com.codegnan.app.javaapp24.mathematics.shape.BasicTwoDShapes;
import com.codegnan.app.javaapp24.mathematics.shape.ShapeColor;
import static java.lang.System.out;
public  class Square extends  BasicTwoDShapes implements ShapeColor{
	public Square(String shapeName , double sideLength){
		super(shapeName,sideLength);
	
	}
	public  double calculateArea(){
		double area = getSideLength() * getSideLength();
		return area;
	}
	public  double calculatePerimeter(){
		double perimeter = 4*getSideLength() ;
		return perimeter;
	}
	public String fillColor(String colorName) {
		return colorName;
	}
	
	
	
	
}