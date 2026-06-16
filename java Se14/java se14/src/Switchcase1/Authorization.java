package Switchcase1;

public class Authorization {
    //facebook page authority 
    //user 1: Admin --> Do everything (posting delete post)
    //user2: Editor --> do every thinh ( Posting deleting post , see)
    //user3: Viewer --> see post

    public static void main(String[] args) {
        String userRole = "admin";

        switch (userRole) {
            case "admin":
                
                break;

            case "editor":
                break;
        
            default:
                System.out.println("Welcome guest!{SWITCH CASE}");
                break;
        }
        //if else block
        if (userRole == "admin"){
            System.out.println("Welcome, admin!");
        }
        else if (userRole == "Editor"){
            System.out.println("Welcome, Editor!");
        }
        else {
            System.out.println("Welcome, guest!");
        }
        
    }
}
