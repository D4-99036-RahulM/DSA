package Assignment.Assignment6.Q2;

public class BST {

	static class Node{
		int data;
		Node left;
		Node right;
		
		Node(int value){
			data = value;
			left = null;
			right = null;
		}
	}
	
	Node root;
	BST(){
		root = null;
	}
	
	//Add new node
	public void addNode(int value) {
		Node newnode = new Node(value);
		if(root==null) {
			root = newnode;
		}
		else {
			Node trav = root;
			while(true) {
				if(value>trav.data) {
					if(trav.right==null) {
						trav.right = newnode;
						return;
					}
					trav=trav.right;
				}
				else {
					if(trav.left==null) {
						trav.left = newnode;
						return;
					}
					trav=trav.left;
				}
			}
		}
	}
	
	
	//Clear the tree
	public void clearBST() {
		root = null;
	}
	
	
	//search node
	public Node searchNode(int value) {
		Node trav = root;
		while(trav!=null) {
			if(trav.data == value) {
				return trav;
			}
			else if(trav.data>value) {
				trav = trav.left;
			}
			else {
				trav=trav.right;
			}
		}
		
		return null;
	}
	
	
	//Traversal
	private void preOrder(Node n) {
		if(n==null) {
			return;
		}
		System.out.print(n.data+" ");
		preOrder(n.left);
		preOrder(n.right);
	}
	
	public void preOrder() {
		preOrder(root);
	}
	
	private void inOrder(Node n) {
		if(n==null) {
			return;
		}
		
		inOrder(n.left);
		System.out.print(n.data+" ");		
		inOrder(n.right);
	}
	
	public void inOrder() {
		inOrder(root);
	}
	
	
	
	private void postOrder(Node n) {
		if(n==null) {
			return;
		}
		
		postOrder(n.left);				
		postOrder(n.right);
		System.out.print(n.data+" ");
	}
	
	public void postOrder() {
		postOrder(root);
	}
	
	
	public void findDepth(int value) {
		int count=0;
		if(root==null) {
			System.out.println("Tree is Empty --> ");
		}
		if(root.data == value) {
			System.out.println("This is root Node, Level = "+count);
			return;
		}
		else {
			Node trav = root;
			while(trav!=null) {
				if(trav.data==value) {
					System.out.println("Level of Node is --> "+count);
					return;
				}
				else if(trav.data>value) {
					count++;
					trav = trav.left;
					
				}
				else {
					count++;
					trav = trav.right;
					
				}
				
			}
			System.out.println("Node Not Found");
		}
	}
	
	
	
	
	public int HeightNode(Node temp) {
		if(temp == null) {
			return 0;
		}
		int h=0;
		int hr = HeightNode(temp.right);
		int hl = HeightNode(temp.left);
		h = Math.max(hr, hl);
		return h+1;
	}
	
	
	
	
}
