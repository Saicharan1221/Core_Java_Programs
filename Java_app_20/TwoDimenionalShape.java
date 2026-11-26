package mathematics.shape;
import static java.lang.System.out;
import java.util.*;
public abstract class TwoDimenionalShape extends BasicShape {
	public double sidelength;


		public void setSideLength(double sideLen) {
			sidelength = sideLen;
		}
		
		public double getSideLength() {
			return sidelength;
		}
		
		public abstract double calculationArea();
		public abstract double calculationPerimeter();
		
		/*public double calculationArea() {
			return 0.0;
			
		}
		
		public  double calculationPerimeter() {
			return 0.0;
			
		}*/
		
		
	
}