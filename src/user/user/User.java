package user;
public class User { private int userId; private String name,email,phone,role;
 public User(int id,String n,String e,String p,String r){userId=id;name=n;email=e;phone=p;role=r;}
 public int getUserId(){return userId;} public String getName(){return name;} public String getEmail(){return email;} public String getPhone(){return phone;} public String getRole(){return role;}
}
