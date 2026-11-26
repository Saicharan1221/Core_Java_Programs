package mathametics.twodshapes;
import static java.lang.System.out;
public class Rectangle{		
	public int length;
	public int breadth; 
	public String shapeName;
	public int sideLen;
	public Rectangle(int recLength, int recBreadth, String shpName){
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
	public String getShapeName(){
		return shapeName;
		
	}
	public int getSideLength(){
		return breadth;
		
	}
		
}