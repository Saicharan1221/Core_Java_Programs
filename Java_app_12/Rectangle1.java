package mathametics.twodshapesinheritence;
import mathametics.shapes.BasicTwoDShapes;
public class Rectangle1 extends BasicTwoDShapes{		
	public int length;
	public int breadth; 
	public int sideLen;
	public Rectangle1(int recLength, int recBreadth, String shpName){
		length=recLength;
		breadth=recBreadth;
		shapeName=shpName;
	}
	public double calculationRectangleArea(){
		double area=length*breadth;
		
		return area;
	}
	public double calculationRectanglePerimeter(){
		double perimeter=2*(length*breadth);
		
		return perimeter;
	}	
	
	public int getSideLength(){
		return breadth;
		
	}
		
}