public class Main {
    public static void main(String[] args) {

   Persone persone = new Persone(3,"souhayb hadi",12);
   Client client = new Client(persone,23);

        Account account = new Account(23,10,client);
        System.out.println(account);
    }

}