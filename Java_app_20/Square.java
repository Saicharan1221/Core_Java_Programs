package mathematics.shape.twod;
import mathematics.shape.TwoDimenionalShape;

import static java.lang.System.out;
import java.util.*;
public class  Square extends TwoDimenionalShape {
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