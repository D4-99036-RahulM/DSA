package Assignment.Assignment7.Q2;

public class Test {

	public static void main(String[] args) {
		BST t1 = new BST();
		t1.addNodeR(50);
		t1.addNodeR(40);
		t1.addNodeR(60);
		t1.addNodeR(20);
		t1.addNodeR(10);
		t1.addNodeR(70);
		
		
		

		t1.nonRecursiveInOrder(); //10 20 40 50 60 70 
		t1.deleteNode(70);
		t1.nonRecursiveInOrder();//10 20 40 50 60 

	
		
		
		

	}

}

 
