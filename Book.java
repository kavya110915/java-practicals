//Develop a library management system where user can add, delete, search, and update books.
//Use vectors or ArrayList and HashMaps from the collection framework and accept the required input from the user.
//The java Collection framework provides classes and interfaces for storing and manipulating groups of objects.
//An ArrayList is a dynamic resizeable array implementation of the List interface count in the java.util package. Unlike standard java arrays, which have a fixed length, an ArrayList automatically grows or shrinks in size as elements are added or removed.
//Key characteristics: 
// 1) Dynamic Size: It expands automatically by creating large internal array and copying elements over when its capacity is reached.
// 2) Object Storage only: It cannot store primitive types like int, char, or double directly. Instead, it uses their corresponding wrapper classes like Integer, Character via Unboxing.
// 3) Index-based access: Elements are stored in contiguous memory locations allowing fast constant time O(1) random access using 0 waste.
//Common operations: 
// 1) add - listname.add(element); - appends an element to the end of the list. Time complexity O(1).
// 2) insert - listname.add(index, element); - insert an element at a specific index. Time complexity O(n).
// 3) access - listname.get(index); - retrieves the elements at the specified index. Time complexity O(1).
// 4) modify/update - listname.set(index, newElement); - it replaces the element at the specified index. Time complexity O(1).
// 5) remove/delete - listname.remove(index); - deletes the element at the index and shifts remaining items. Time complexity O(n).
// 6) size - listname.size(); - returns the number of elements currently present in the list. Time complexity O(1).
// 7) clear - listname.clear(); - removes all elements from the list. Time complexity O(n).

class Book {
    int id;
    String title;
    String author;

    Book(int id, String t, String a) {
        this.id = id;
        title = t;
        author = a;
    }
}