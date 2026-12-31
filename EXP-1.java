class Book { String title; String author; double price;

Book() {
title = "java basics"; author = "unknown"; price = 200;
}


Book(String t, String a) { title = t;

author = a; price = 150;
}


Book(String t, String a, double p) { title = t;
author = a; price = p;
}


void display() {
System.out.println("book title:" + title); System.out.println("author:" + author); System.out.println("price:" + price);
}


public static void main(String[] args) { Book b = new Book();
b.display();


Book b1 = new Book("python", "Raman"); b1.display();

Book b2 = new Book("data structures", "Ram", 270); b2.display();
}
}
