package com.bst;

public class BinaryTree {
	
	static class Node {
		
		int data;
		Node left;
		Node right;
		
		public Node(int data)
		{
			this.data = data;
		}
		
		public static Node insert(Node root, int value)
		{
			if(root == null)
			{
				root = new Node(value);
			}
			else if(root.data > value)
			{
				root.left = insert(root.left, value);
			}
			else
			{
				root.right = insert(root.right, value);
			}
			return root;
			
		}
		
		public static void display(Node root)
		{
			if(root == null)
			{
				return;
			}
			display(root.left);
			System.out.println(root.data);
			display(root.right);
			
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int val[] = {2,4,1,45,22,39};
		Node root = null;
		
		for(int i = 0; i < val.length; i++)
		{
			root = Node.insert(root, val[i]);
		}
		Node.display(root);
	}

}
