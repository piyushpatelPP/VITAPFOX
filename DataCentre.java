    package vitapfox;


    import java.util.HashMap;

    class User{
        String regNo;
        String name;
        String password;
        public User(String regNo,String name,String password){
           this.regNo=regNo;
           this.name= name;
           this.password=password;
        }
    }
    public class DataCentre {

        private HashMap<String,User> loginfo =new HashMap<>();
       public DataCentre(){
           loginfo.put("24BCB7172",new User("24BCB7172","Piyush","79ySHuB61"));
           loginfo.put("24BCB7131",new User("24BCb7131","Deeptesh","deepu123"));
           loginfo.put("24BCB7121",new User("24BCB7121","Palak","palak123"));
           loginfo.put("24BCB7018",new User("24BCB7018","Bhavna","bhavna123"));

       }
       public String authenticate(String username,String password){
           if(loginfo.containsKey(username)){
               User user= loginfo.get(username);
               if(user.password.equals(password)){
                   return user.name;
               }
           }
           return null;
       }
    }
