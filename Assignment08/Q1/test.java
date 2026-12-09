package Assignment.Assignment8.Q1;

public class test {

	public static void main(String[] args) {
		Heap h1 = new Heap(10);
		h1.addElement(50);
		h1.addElement(30);
		h1.addElement(10);
		h1.addElement(5);
		h1.addElement(70);
		h1.addElement(1);
		h1.addElement(25);
		
		for(int i =0;i<7;i++) {
			System.out.println(h1.delete());
		}
		
		

	}

}
