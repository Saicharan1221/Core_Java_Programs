package mathametics.twodshapes;
import static java.lang.System.out;
public class Square{		
	public int  side;
	public String shapeName;
	public int sideLen;
	public Square(int sqSide, String shpName){
		side=sqSide;
		shapeName=shpName;
		
		
	}
	public double calculationArea(){
		double area=side*side;
		
		return area;
	}
	public double calculationPerimeter(){
		double perimeter=4*side;
		
		return perimeter;
	}
	public double calculationSquareArea(){
		double perimeter=4*side;
		
		return perimeter;
	}
	public double calculationSquarePerimeter(){
		double perimeter=4*side;
		
		return perimeter;
	}
	
		public String getShapeName(){
			return shapeName;
		
	}
		public int getSideLength(){
			return side;
		
	}
		
}