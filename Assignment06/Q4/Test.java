package Assignment.Assignment6.Q4;

public class Test {

	public static void main(String[] args) {
		BST t1 = new BST();
		t1.addNodeR(50);
		t1.addNodeR(40);
		t1.addNodeR(60);
		t1.addNodeR(20);
		t1.addNodeR(10);
		t1.addNodeR(70);
		
		BST.Node n = t1.searchNodeR(700);
		if(n==null) {
			System.out.println("Value not found");
		}
		else {
			System.out.println("Value Found");
		}
		
//		t1.nonRecursivePreOrder();
//		t1.nonRecursiveInOrder();
//		t1.nonRecursivePostOrder();
//		
		
		
		

	}

}

//50 40 20 10 60 70 
//10 20 40 50 60 70 
//10 20 40 70 60 50 
