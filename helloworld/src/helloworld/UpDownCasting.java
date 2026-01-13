package helloworld;


class Up{
	public void show1() {
		System.out.println("in A show");
	}
}
class Down extends Up{
	public void show2() {
		System.out.println("in B show");
	}
}
public class UpDownCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Up obj = new Down(); 
//        upcasting - implicit, behind the scenes
        obj.show1();
		Down obj1 = (Down) obj; 
		// downcasting
		obj1.show2();
	}

}
