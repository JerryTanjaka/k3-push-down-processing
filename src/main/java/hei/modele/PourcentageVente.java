package hei.modele;
public class PourcentageVente {
    private Marque marque;
    private double pourcentage;

    public PourcentageVente() {
    }

    public PourcentageVente(Marque marque, double pourcentage) {
        this.marque = marque;
        this.pourcentage = pourcentage;
    }

    public void setMarque(Marque marque) {
        this.marque = marque;
    }
    public void setPourcentage(double pourcentage) {
        this.pourcentage = pourcentage;
    }

    public Marque getMarque() {
        return marque;
    }
    public double getPourcentage() {
        return pourcentage;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((marque == null) ? 0 : marque.hashCode());
        long temp;
        temp = Double.doubleToLongBits(pourcentage);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        PourcentageVente other = (PourcentageVente) obj;
        if (marque != other.marque)
            return false;
        if (Double.doubleToLongBits(pourcentage) != Double.doubleToLongBits(other.pourcentage))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "PourcentageVente [marque=" + marque + ", pourcentage=" + pourcentage + "]";
    }

}