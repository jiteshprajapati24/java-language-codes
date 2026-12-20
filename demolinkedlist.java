import java.util.*;
class demolinkedlist
{
	public static void main(String args[])
	{
		linkedlist l1 = new linkedlist();
		l1.addNode(10);
		l1.addNode(20);
		l1.addNode(30);
		l1.addNode(40);
		l1.addNode(50);
		l1.display();
	}
}
class linkedlist
{
	class Node
	{
		int data;
		Node next;
		Node(int data)
		{
			this.data = data;
			this.next = null;
		}
	}
	
	Node head = null;
	Node tail = null;
	
	void addNode(int data)
	{
		Node newNode = new Node(data);
		
		if(head == null)
		{
			head = newNode;
			tail = newNode;
		}
		else
		{
			tail.next = newNode;
			tail = newNode;
		}
	}
	
	void display()
	{
		Node current = head;
		
		if(current == null)
		{
			System.out.println("Empty");
		}
		else
		{
			while(current != null)
			{
				System.out.println(current.data);
				current = current.next;
			}
		}
	}
}