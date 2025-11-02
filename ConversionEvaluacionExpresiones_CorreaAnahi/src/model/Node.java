package model;

//ESTA CLASE REPRESENTA UN NODO DE LA PILA
public class Node {
 private Object element; // GUARDA EL DATO
 private Node next;      // APUNTA AL SIGUIENTE NODO

 public Node(Object element) {
     this.element = element;
     this.next = null;
 }

 public Object getElement() {
     return element;
 }

 public void setElement(Object element) {
     this.element = element;
 }

 public Node getNext() {
     return next;
 }

 public void setNext(Node next) {
     this.next = next;
 }
}