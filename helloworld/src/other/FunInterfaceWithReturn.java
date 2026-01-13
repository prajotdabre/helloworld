package other;

@FunctionalInterface
interface Add{
	int add(int i,int j);
}
public class FunInterfaceWithReturn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//	   Add nums = (i,j)->return i+j; no need to mention return
       Add nums = (i,j)->i+j;
       System.out.println(nums.add(3, 4));
	}

}
