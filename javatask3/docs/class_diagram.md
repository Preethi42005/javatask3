# Class Diagram

```
+----------------+      1      * +----------------+
|     Library    |----------------|      Book      |
+----------------+                 +----------------+
| - books: List<Book>              | - isbn: String |
| - members: List<Member>          | - title: String|
+----------------+                 | - author:String|
| + addBook(...)                   | - genre:String |
| + addMember(...)                 | - available:bool|
| + searchBooksByTitle(...)        +----------------+
| + searchBooksByAuthor(...)       | + getIsbn()    |
| + borrowBook(...)                | + getTitle()   |
| + returnBook(...)                | + isAvailable()|
+----------------+                 +----------------+
                                    
                                     *
                                    1
                               +----------------+
                               |     Member     |
                               +----------------+
                               | - memberId:String |
                               | - name:String     |
                               | - contact:String  |
                               | - borrowedBooks: List<Book> |
                               +----------------+
                               | + borrowBook(...) |
                               | + returnBook(...) |
                               +----------------+
```
