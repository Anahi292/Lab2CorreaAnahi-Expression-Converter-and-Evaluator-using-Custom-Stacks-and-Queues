package model;
public class Stack {
 private Node top; 
 public Stack() {
     top = null;
 }
 public boolean isEmpty() {
     return top == null;
 }
 // METODO PARA APILAR UN ELEMENTO
 public void push(Object element) {
     Node newNode = new Node(element);
     newNode.setNext(top);
     top = newNode;
 }
 // METODO PARA DESAPILAR
 public Object pop() throws Exception {
     if (isEmpty()) {
         throw new Exception("STACK IS EMPTY, CANNOT POP.");
     }
     Object temp = top.getElement();
     top = top.getNext();
     return temp;
 }
 // DEVUELVE EL ELEMENTO EN LA CIMA SIN SACARLO
 public Node peek() {
     return top;
 }
 // VACIA LA PILA
 public void clear() {
     while (!isEmpty()) {
         top = top.getNext();
     }
 }
}