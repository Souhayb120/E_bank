public class Account {
    private int n_compte;
    private double sold_initial;
    private Client client;

    public Account(int n_compte, double sold_initial, Client client) {
        this.n_compte = n_compte;
        this.sold_initial = sold_initial;
        this.client = client;
    }



    public int getN_compte() {
        return n_compte;
    }

    public void setN_compte(int n_compte) {
        this.n_compte = n_compte;
    }

    public double getSold_initial() {
        return sold_initial;
    }

    public void setSold_initial(double sold_initial) {
        this.sold_initial = sold_initial;
    }



    public void depot(){

    }
    public  void retrait(){

    }
    public void afficher_sold(){

    }


    @Override
    public String toString() {
        return "Account{" +
                "n_compte=" + n_compte +
                ", sold_initial=" + sold_initial +
                ", client=" + client +
                '}';
    }
}
