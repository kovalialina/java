package HW1_2;

public class Main {
    public static void main(String[] args){
        User [] users = {
                new User(1, "a", 1, "aaa", "1313545"),
                new User(2, "a", 2, "aaa", "1313545"),
                new User(3, "a", 3, "aaa", "1313545"),
                new User(4, "a", 4, "aaa", "1313545"),
                new User(5, "a", 5, "aaa", "1313545")
        };
        for (User user : users) {
            System.out.println(user);
        }
    }
  

}
