package user;
public class UserService { 

    private final AuthService auth = new AuthService();

    public boolean register(String n,String e,String p,String phone){
        return auth.register(n,e,p,phone);
    } 
    
    public boolean login(String e,String p){
        return auth.login(e,p);} 
    }





    