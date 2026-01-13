public class Client extends Persone {
    private Persone persone;
    private double n_client ;

    public Client( Persone persone, double n_client) {
        super(persone.getId(), persone.getName(), persone.getAge());

        this.persone = persone;
        this.n_client = n_client;
    }


    @Override
    public String toString() {
        return "Client{" +
                "persone=" + persone +
                ", n_client=" + n_client +
                '}';
    }
}
