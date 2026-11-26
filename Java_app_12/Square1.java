package mathametics.twodshapesinheritence;
import mathametics.shapes.BasicTwoDShapes;
import static java.lang.System.out;
public class Square1 extends BasicTwoDShapes{		
	public int  side;
	public Square1(int sqSide , String shpName ){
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
		public int getSideLength(){
			return side;
		
	}
		
}