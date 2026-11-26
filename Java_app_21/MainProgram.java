package mathematics.program;
import mathematics.shape.twod.Square;
import static java.lang.System.out;
public class MainProgram{
	public static void main(String[] args){
		//Square square =new Square();
		Square square =new Square("Granite Tile",6.0);
		//square.setShapeName("QUARTE TILE");
		//square.setSideLength(6);
		
		double squareArea=square.calculationArea();
		double squarePerimeter=square.calculationPerimeter();
		
		String shapeName=square.getShapeName();
		double shapeSideLength=square.getSideLength();
		
		out.println("shape Name : "+shapeName);
		out.println("Length : "+shapeSideLength);
		out.println("Area : "+squareArea);
		out.println("perimeter : "+squarePerimeter);
		
		//out.println(squareArea);
		
		
	}
	
}