
//practical no:10 Library Management System- develop a library management system where user can add , delete , search and update books 
//use vectors or array list and hash map from the collection framework and accept required input from the user
//The java collection framework provides classes and interfaces for storing and manipulating groups of objects
//A array list is a dynamic resizable array implementation of th list interface found in the java.util package unlike standard java arrays which have a 
//fixed length an array list automatically grows or shrinks in size as elements added or removed  
//Key characteristics:
//1. Dynamic Size - expands automatically while creating a large internal array and copying elements over when its capacity is reached 
//2. object storage only - it cannot store primitive types like int, char, or double directly instead it uses their corresponding wrapper classes like 
//Integer, Character, and Double via autoboxing and unboxing
//3. Index waste access - elements are stored in contiguous memory locations allowing fast constat=nt time 0(1) access to elements via their index
//4. Common Operations - add -> list listname.add(element) appends an element to the end of the list time complexity is 0(1) 
//insert -> list.add(index, element) inserts an element at a specific index time complexity is 0(n)
//remove -> list.remove(index) deletes the element at the index and shifts remaining items time complexity is 0(n)
//access -> list.get(index) retrieves a element at a specified index time complexity is 0(1)
//update -> list.set(index, element) replaces the element at a specified index time complexity is 0(1)
//size -> list.size() returns the number of elements currently present in the list time complexity is 0(1)
//clear -> list.clear() removes all elmements from the list time complexity is 0(n)
class Book{
    int id;
    String title;
    String author;
    Book(int id,String title,String author){
        this.id=id;
        this.title=title;
        this.author=author;
    }
}