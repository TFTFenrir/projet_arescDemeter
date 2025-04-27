package listchooser.src.elements;
import java.util.ArrayList;
import java.util.List;

import listchooser.src.listchooser.InteractiveListChooser;
import listchooser.src.listchooser.ListChooser;
import listchooser.src.listchooser.RandomListChooser;



public class ExampleOfChoice {

	
	public static void runTest (ListChooser<Elements> lc) {
		{
			List<Elements> l = new ArrayList<>();
			l.add(new A());
			l.add(new B());
			l.add(new C());
			l.add(new D());
			l.add(new E());
			l.add(new F());
			l.add(new G());
			l.add(new H());	
			l.add(new I());
			l.add(new J());
			Elements chosenElement = lc.choose("Which element do you choose ?", l);
			System.out.println("You've chosen : " + chosenElement);
			if (chosenElement != null) chosenElement.doSomething();
		}
		
	}
	
	public static void main (String args[]) {
		InteractiveListChooser<Elements> ilc = new InteractiveListChooser<>();
		RandomListChooser<Elements> rlc = new RandomListChooser<>();
		// first test to make random choices
		ExampleOfChoice.runTest(rlc);
		// second test to make interactive choices
		ExampleOfChoice.runTest(ilc);
	}
}
