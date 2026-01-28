
package BackRoom;


public class Account {
    private final String username;
    private final String password;
    private final String firstname;
    private final String lastname;
    
    public Account(String user, String password, String firstname, String lastname){
        username = user;
        this.password = password;
        this.firstname = firstname;
        this.lastname = lastname;
    }
    
    String getAcc_data(){
        return username + "\n" + password + "\n" + firstname + "\n" + lastname;
    }
    
    String getfullname(){
        return firstname + " " + lastname;
    }
    
    String getPassword(){
        return password;
    }
    
    String getUsername(){
        return username;
    }
}
