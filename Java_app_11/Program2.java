package program;
import program.twodshapes.Rectangle;
import program.twodshapes.Square;
import program.threedshapes.Cube;
import program.threedshapes.Cylinder;
import static java.lang.System.out;
import java.util.*;
class Program2{
	public static void main(String[] args){
		Scanner sc =new Scanner(System.in);
		out.print("Enter the value1 :");
		double value1=sc.nextDouble();
		out.print("Enter the value2 :");
		double value2=sc.nextDouble();
		
		Rectangle rectangle=new Rectangle(value1,value2);
		double resultArea=rectangle.calculationArea();
		out.println(" rectangle Area :"+resultArea);
		double resultPerimeter=rectangle.calculationPerimeter();
		out.println("rectangle perimeter : "+resultPerimeter);
		
		Square square=new Square(value1);
		double resultArea1=square.calculationArea();
		out.println(" square Area :"+resultArea1);
		
		Cube cube=new Cube(value1);
		double resultVol=cube.calculationVolume();
		out.println("cube volume :"+resultVol);
		double resultSur=cube.calculationSurface();
		out.println("cube surface : "+resultSur);
		
		Cylinder cylinder=new Cylinder(value1,value2);
		double resultVolume1=cylinder.calculationVolume();
		out.println("Cylinder  Volume :"+resultVolume1);
		double resultSurface1=cylinder.calculationSurfaceArea();
		out.println("cylinder surfaceArea : "+resultSurface1);
		
		
	}
}	