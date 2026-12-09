package Assignment.Assignment6.Q3;

public class Test {

	public static void main(String[] args) {
		BST t1 = new BST();
		t1.addNode(50);
		t1.addNode(40);
		t1.addNode(60);
		t1.addNode(20);
		t1.addNode(10);
		t1.addNode(70);
		
		t1.nonRecursivePreOrder();
		t1.nonRecursiveInOrder();
		t1.nonRecursivePostOrder();
		
		
		
		

	}

}

//50 40 20 10 60 70 
//10 20 40 50 60 70 
//10 20 40 70 60 50 
