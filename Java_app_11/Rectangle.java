package program.twodshapes;
import static java.lang.System.out;
public class Rectangle{		
	public double  length;
	public double breath;
	public Rectangle(double recLength , double recBreath){
		length=recLength;
		breath=recBreath;
	}
	public double calculationArea(){
		double area=length*breath;
		
		return area;
	}
	public double calculationPerimeter(){
		double perimeter=2*(length*breath);
		
		return perimeter;
	}
	
}