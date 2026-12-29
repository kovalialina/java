package HW1_3;

public class Main {
    public static void main(String[] args) {

        User[] users = {
                new User(1, 1, "sbsb", "email", "body"),
                new User(2, 2, "dcb", "email", "body"),
                new User(3, 3, "xbsa", "email", "body"),
                new User(4, 4, "xbdf", "email", "body"),
                new User(5, 5, "sdbda", "email", "body"),
        };
        for (User user : users) {
            System.out.println(user);
        }

    }
}
