package mathematics.shape;
import static java.lang.System.out;
import java.util.*;
public  abstract class TwoDimenionalShape extends BasicShape {
	public double sidelength;

		public TwoDimenionalShape(){
			out.println("TwoDimenionalShape ");
			sidelength = 1.0;
		}
		
		public TwoDimenionalShape(String shapeName , double sideLen){
			super(shapeName);
			out.println("TwoDimenionalShape [double] ");
			sidelength = sideLen;
		}
		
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