package mathematics.shape.twod;
import mathematics.shape.TwoDimenionalShape;

import static java.lang.System.out;
import java.util.*;
public class  Square extends TwoDimenionalShape {
	
	
		public Square() {
			out.println("Square 1 ");
			setShapeName("Square");
		}
		public Square(String shapeName , double sideLen){
			super(shapeName ,sideLen);
			out.println("Square [String] [double] ");
			//sidelength = sideLen;
		}
		/*public Square(String shapeName , double sideLength) {
			out.println("Square 2");
				setShapeName("Quartz Tile");
				setSideLength(6);
		}*/
		
		@Override
		public double calculationArea() {
			double area= getSideLength()*getSideLength();
			return area;
		}
		@Override
		public  double calculationPerimeter()  {
			double perimeter=4*getSideLength();
			return perimeter;
			
		}
	
}