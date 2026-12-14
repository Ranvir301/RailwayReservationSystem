package user;
public class RegistrationController { private final RegistrationService service=new RegistrationService(); public boolean register(String n,String e,String p,String phone){return service.register(n,e,p,phone);} }
