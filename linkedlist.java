import java.util.*;
class linkedlist
{
	public static void main(String args[])
	{
		Scanner scanner = new Scanner(System.in);
		list ls = new list();
		int ch;
		do{
			System.out.println("-----------------------------------");
			System.out.println("1.Insert");
			System.out.println("2.Update");
			System.out.println("3.Delete");
			System.out.println("4.Search");
			System.out.println("5.Display");
			System.out.println("0.Exit");
			System.out.println("-----------------------------------");
			System.out.println("Enter your choice");
			ch = scanner.nextInt();
			switch(ch)
			{
				case 1:
					System.out.println("Insert the value : ");
					int value1 = scanner.nextInt();
					ls.addNode(value1);
					//ls.addNode(20);
					//ls.addNode(30);
					break;
					
				case 3:
					System.out.println("Enter position : ");
					int value2 = scanner.nextInt();
					ls.deleteNode(value2);
					
				
				case 5:
					ls.display();
					break;
					
				default :
					System.out.println("Invalid choice");
					break;
			}
		}while(ch != 0);		
		
	}
}
class list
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
	
	int size = 0;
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
	
	void deleteNode(int pos)
	{
		Node temp = head;
		Node prevNode = null;
		
		if(pos < 1 || pos > size+1)
		{
			System.out.println("Invalid Position");
		}
		else if(pos == 1)
		{
			head = head.next;
			size--;
		}
		else
		{
			for(int i = 1; i < pos; i++)
			{
				prevNode = temp;
				temp = temp.next;
			}
			prevNode.next = temp.next;
			size--;
		}
		
	}
	
	void display()
	{
		Node current = head;
		
		if(current == null)
		{
			System.out.println("List is Empty");
		}
		else
		{
			while(current != null)
			{
				System.out.println(" "+current.data);
				current = current.next;
				size ++;
			}
			System.out.println("Total Nodes : "+size);
		}
	}
	
}