package Assignment.Assignment7.Q2;

import java.util.ArrayDeque;
import java.util.HashSet;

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
	

	
	//Add new node
	public void addNodeR(Node n,int value) {
		Node newnode = new Node(value);
		if(n==null) {
			root = newnode;
			return;
		}
		else {
			if(value>n.data) {
				if(n.right == null) {
					n.right = newnode;
				}
				else {
					addNodeR(n.right,value);
				}
			}
			else{
				if(n.left == null) {
					n.left = newnode;
				}
				else {
					addNodeR(n.left,value);
				}
			}
		}
	}
	
	public void addNodeR(int value) {
		addNodeR(root,value);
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

	public Node searchNodeR(Node n,int value) {
		Node trav = null;
		if(n==null) {
			return null;
		}
		if(n.data == value) {
			return n;
		}
		else if(value>n.data) {
			trav = searchNodeR(n.right,value);
		}
		else {
			trav = searchNodeR(n.left,value);
		}
		
		
		return trav;
	}
	
	public Node searchNodeR(int value) {
		Node trav = searchNodeR(root,value);
		return trav;
	}
	
	
	public void successorNode(int value) {
		Node temp = searchNode(value);
		if(temp == null) {
			System.out.println("No Value found");
		}
		else {
			if(temp.right!=null) {
				temp = temp.right;
				while(temp.left!=null) {
					temp = temp.left;
				}
				System.out.println("Successor is -> "+temp.data);
			}
			else {
				System.out.println("Node is Leaf Node , No Successor");
			}
		}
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
	
	
	
	public void nonRecursivePreOrder() {
		ArrayDeque<Node>s = new ArrayDeque<>();
		if(root==null) {
			return;
		}
		s.push(root);
		
		while(!s.isEmpty()) {
			Node temp = s.pop();
			System.out.print(temp.data+" ");
			if(temp.right!=null) {
				s.push(temp.right);
			}
			if(temp.left!=null) {
				s.push(temp.left);
			}
		}
		System.out.println();
	}
	
	public void nonRecursiveInOrder() {
		ArrayDeque<Node>s = new ArrayDeque<>();
		Node trav = root;
		while(!s.isEmpty() || trav!=null) {
			
			while(trav!=null) {
				s.push(trav);
				trav = trav.left;
			}
			
			if(!s.isEmpty()) {
				trav = s.pop();
			}
			System.out.print(trav.data+" ");
			if(trav!=null) {
				trav = trav.right;
			}
		}
		System.out.println();
	}
	

	public void nonRecursivePostOrder() {
		ArrayDeque<Node>s = new ArrayDeque<>();
		HashSet<Node> mem  = new HashSet<>();
		Node trav = root;
		while(!s.isEmpty() || trav!=null) {
			
			while(trav!=null) {
				mem.add(trav); 
				s.push(trav);
				
				trav = trav.left;
			}
			
			if(!s.isEmpty()) {
				trav = s.pop();
			}
			
				if(trav!=null ) {
					if(trav.right!=null && !mem.contains(trav.right)) {
						s.push(trav);
						trav = trav.right;
						
					}
					else {
						System.out.print(trav.data+" ");
						trav = null;
					}
					
				}
				
				
			
			
		}
		System.out.println();
	}
	
	
	public void deleteNode(int value,Node parent,Node trav) {	
		
		if(trav==null) {
			System.out.println("No value founded");
			return;
		}
		else if(trav.data==value) {
			if(trav.right==null) {
				if(trav==root) {
					root = trav.left;
				}
				else if(trav==parent.left) {
					parent.left = trav.left;
				}
				else {
					parent.right = trav.left;
				}
			}
			else if(trav.left==null) {
				if(trav==root) {
					root = trav.right;
				}
				else if(trav==parent.left) {
					parent.left = trav.right;
				}
				else {
					parent.right = trav.right;
				}
			}
			else {
				Node pred = trav.left;
				parent = trav;
				while(pred.right!=null) {
					parent = pred;
					pred = pred.right;
				}
				trav.data = pred.data;
				if(pred == parent.left) {
					parent.left=pred.left;
				}
				else {
					parent.right = pred.left;
				}
				
			}
		}
		else if(value>trav.data) {
			deleteNode(value,trav,trav.right);
		}
		else{
			deleteNode(value,trav,trav.left);
		}		
		
	}
	
	public void deleteNode(int value) {
		deleteNode(value,null,root);
	}
	
	
}
