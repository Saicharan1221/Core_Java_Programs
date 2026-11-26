package mathematics.shape;
import static java.lang.System.out;
import java.util.*;
public class BasicShape {
	
	public String shapeName;
		public BasicShape(){
			out.println("Basic Shape 1 ");
			shapeName="QUARTZ";
			
		}
	
		public BasicShape(String shpName){
			out.println("Basic Shape 2 [STring] ");
			shapeName=shpName;
			
		}
		public void setShapeName(String shpName) {
			shapeName = shpName;
		}
		
		public String getShapeName() {
			return shapeName;
			
		}
	
}	