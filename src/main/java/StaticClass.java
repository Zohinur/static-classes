public class StaticClass {
    private StaticClass(){}
    public static String  format(String firstName, String lastName) {
        return firstName + " "+ lastName;
    }
    public static String format(String preFix, String firstName, String middleName, String lastName, String Suffix) {
            return lastName + ", " + preFix + " " +  firstName + " " + middleName + ", " + Suffix;
    }
    public static String format(String fullName) {
          String name = "";
           String[] parts = fullName.split(" ");
           if(parts.length == 5) {
               String preFix = parts[0];
               String firstName = parts[1];
               String middleName = parts[2];
               String lastName = parts[3];
               String suffix = parts[4];
               name = lastName + " " + preFix + " " +firstName+ " "+ middleName + ", " +suffix;
               return name;
           }else if (parts.length == 4) {

               String firstName = parts[0];
               String middleName = parts[1];
               String lastName = parts[2];
               String suffix = parts[3];
               name = lastName + " "  +firstName+ " "+ middleName + ", " +suffix;
               return name;
           }else if (parts.length == 2) {

               String firstName = parts[0];
               String lastName = parts[1];
               name = lastName + " " +firstName;
               return name;
           }
           return name;
    }
    //Dr, ahmed B johnson, year up
    //Johnson, Dr Ahmed B, year up
}

