public class StringOperations {
    public static void main(String[] args) {
        String name = "Caleb";
        System.out.println(name);

        String AamZ = "A"+name.substring(1,name.length()-1)+"Z";
        System.out.println(AamZ);

        String web = "www.wonhee.com";
        System.out.println(web);

        String web1331 = web.substring(4, web.length()-4)+"1331";
        System.out.println(web1331);
    }
}