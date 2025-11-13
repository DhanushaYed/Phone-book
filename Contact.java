public class Contact {
    String name;
    enum Type{
        Home,Office;
    }
    Type t;
    int phnum;
    Contact(String name, Type t, int phnum) {
        this.name = name;
        this.t = t;
        this.phnum = phnum;
    }
}
