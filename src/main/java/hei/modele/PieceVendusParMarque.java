package hei.modele;
public class PieceVendusParMarque {
    private int KIA;
    private int HYUNDAI;
    private int DAEWOO;

    public PieceVendusParMarque() {
    }

    public PieceVendusParMarque(int kIA, int hYUNDAI, int dAEWOO) {
        KIA = kIA;
        HYUNDAI = hYUNDAI;
        DAEWOO = dAEWOO;
    }

    public int getKIA() {
        return KIA;
    }

    public void setKIA(int kIA) {
        KIA = kIA;
    }

    public int getHYUNDAI() {
        return HYUNDAI;
    }

    public void setHYUNDAI(int hYUNDAI) {
        HYUNDAI = hYUNDAI;
    }

    public int getDAEWOO() {
        return DAEWOO;
    }

    public void setDAEWOO(int dAEWOO) {
        DAEWOO = dAEWOO;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + KIA;
        result = prime * result + HYUNDAI;
        result = prime * result + DAEWOO;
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
        PieceVendusParMarque other = (PieceVendusParMarque) obj;
        if (KIA != other.KIA)
            return false;
        if (HYUNDAI != other.HYUNDAI)
            return false;
        if (DAEWOO != other.DAEWOO)
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "PieceVendusParMarque [KIA=" + KIA + ", HYUNDAI=" + HYUNDAI + ", DAEWOO=" + DAEWOO + "]";
    }

}