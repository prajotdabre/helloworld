package other;


// @Deprecated - class level
// @SafeVarags - method
// @Transient - hibernate
// @Retention - set level(compiler) - makes no sense after compilation

// resolves bugs - logical issues
// better to solve errors at compile-time instead of runtime
class Ashow{
	public void showData() {
		System.out.println("in A show");
	}
}

class Bshow extends Ashow{
	@Override
	public void showData() {
		System.out.println("in B show");
	}
}
public class Annotation {
    public static void main(String[] a) {
    	Bshow b1 = new Bshow();
    	b1.showData();
    }
}
