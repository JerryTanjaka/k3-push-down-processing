package hei.modele;

public class PieceVendus {
    private Marque marque;
    private Modele modele;
    private int nombrePiece;

    public PieceVendus() {
    }

    public PieceVendus(Marque marque, Modele modele, int nombrePiece) {
        this.marque = marque;
        this.modele = modele;
        this.nombrePiece = nombrePiece;
    }

    public Marque getMarque() {
        return marque;
    }

    public void setMarque(Marque marque) {
        this.marque = marque;
    }

    public Modele getModele() {
        return modele;
    }

    public void setModele(Modele modele) {
        this.modele = modele;
    }

    public int getNombrePiece() {
        return nombrePiece;
    }

    public void setNombrePiece(int nombrePiece) {
        this.nombrePiece = nombrePiece;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((marque == null) ? 0 : marque.hashCode());
        result = prime * result + ((modele == null) ? 0 : modele.hashCode());
        result = prime * result + nombrePiece;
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
        PieceVendus other = (PieceVendus) obj;
        if (marque != other.marque)
            return false;
        if (modele != other.modele)
            return false;
        if (nombrePiece != other.nombrePiece)
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "PieceVendus [marque=" + marque + "| modele=" + modele + "| nombrePiece=" + nombrePiece + "]";
    }


}