package other;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class StreamAPI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Stream is an interface, introduced in 1.8
      List<Integer> nums = Arrays.asList(4,5,7,2);
      // gets nums values
//      Stream<Integer> s1 = nums.stream();
//      Stream<Integer> s2 = s1.filter(n->n%2==0);
//      Stream<Integer> s3 = s2.map(n->n*2);
//      int res = s3.reduce(0,(c,e)->c+e);
//      System.out.println(res);
      Consumer<Integer> con;
//      nums.forEach(n->System.out.println(n));
      
//      s1.forEach(n->System.out.println(n));
//        s3.forEach(n->System.out.println(n));
      // filter gets you a new stream
      // reduce gets you a single int value, not old stream
      // stream cant be reused
      
//      Consumer<Integer> con = new Consumer<Integer>() {
//    	  public void accept(Integer n)
//    	  {
//    		  System.out.println(n);
//    	  }
//      };
      
        Predicate<Integer> p = n->n%2==0;
        Function<Integer,Integer> fun = n->n=n*2;
        int res = nums.stream()
        .filter(p)
        .map(fun)
        .reduce(0,(c,e)->(c+e));
        
        System.out.println(res);
        
        Stream<Integer> sortedValues = nums.stream()
        		.filter(n->n%2==0)
        		.sorted();
        sortedValues.forEach(n->System.out.println(n));
     // nums.parallelstream works with multiple thread
        // works with filter, not with sort
      
}
	}


