package Assignment.Assignment6.Q2;

public class Test {

	public static void main(String[] args) {
		BST t1 = new BST();
		t1.addNode(50);
		t1.addNode(40);
		t1.addNode(60);
		t1.addNode(20);
		t1.addNode(10);
		t1.addNode(70);
		
		t1.preOrder();
		System.out.println();
		t1.inOrder();
		System.out.println();
		t1.postOrder();
		System.out.println();
		t1.findDepth(70);
		
		System.out.println("Height of node is --> "+t1.HeightNode(t1.searchNode(40)));
		

	}

}

//50 40 20 10 60 70 
//10 20 40 50 60 70 
//10 20 40 70 60 50 
//Level of Node is --> 2