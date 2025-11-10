public class Book {
    private String name;
    private String author;
    private int ID;
    private int count;

    Book(String bookname,int bookid,String bookauthor,int bookcount) {
        this.name = bookname;
        this.author = bookauthor;
        this.ID = bookid;
        this.count = bookcount;
    }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getCount() {
            return count;
        }

        public void setCount(int count) {
            this.count = count;
        }

        public int getID() {
            return ID;
        }

        public void setID(int ID) {
            this.ID = ID;
        }

        public void setAuthor(String author){
            this.author=author;
        }

        public String getAuthor(){
            return author;
        }

        public void book_details(){
            System.out.println("ID: "+ID+"Name: "+name+"Count: "+count+"Author: "+author);

    }
}
