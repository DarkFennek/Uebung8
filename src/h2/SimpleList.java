package h2;

public class SimpleList {

	private Node head;

	public SimpleList() {
		head = new Node(Integer.MIN_VALUE);
	}

	public Node getFirst() {
		return head.next;
	}

	public Node getLast() {
		Node current = head;
		while (current.next != null) {
			current = current.next;
		}
		return current == head ? null : current;
	}

	public void append(int newValue) {
		Node newNode = new Node(newValue);
		Node last = getLast();
		if (last == null) {
			head.next = newNode;
		} else {
			last.next = newNode;
		}
	}

	public Node findFirst(int value) {
		Node current = head.next;
		while (current != null) {
			if (current.value == value) {
				return current;
			}
			current = current.next;
		}
		return null;
	}

	public boolean insertAfter(int prevValue, int newValue) {
		Node prev = findFirst(prevValue);
		if (prev == null) {
			return false;
		}
		Node newNode = new Node(newValue);
		newNode.next = prev.next;
		prev.next = newNode;
		return true;
	}

	public boolean delete(int value) {
		Node prev = head;
		Node current = head.next;
		while (current != null && current.value != value) {
			prev = current;
			current = current.next;
		}
		if (current == null) {
			return false;
		}
		prev.next = current.next;
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		Node current = head.next;
		boolean first = true;
		while (current != null) {
			if (!first)
				sb.append(", ");
			sb.append(current.value);
			first = false;
			current = current.next;
		}
		return sb.toString();
	}
}
