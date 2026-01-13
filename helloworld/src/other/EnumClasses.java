package other;


enum Lappy{
	Macbook(2000),Dell(500),Lenovo(),Asus(1000);
	
	private int price;
	private Lappy(int price) {
		this.price=price;
		System.out.println("in laptop "+this.name());
	}
	private Lappy(){
		price=800;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
}
public class EnumClasses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//        Laptop lap = Laptop.Dell;
        for(Lappy lap:Lappy.values())
        {
        	System.out.println(lap+" : "+ lap.getPrice());
        }
	}

}
