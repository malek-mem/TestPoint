package TestPoint;
public class Point {
    private String Nom;
    private int Abscisse;
    private int Ordonnée;

  
   
    public Point(String nom, int x, int y) {
        Nom = nom;
        Abscisse = x;
        Ordonnée = y;
    }

    
    public Point(int x, int y) {
        Nom = "Inconnu";
        Abscisse = x;
        Ordonnée = y;
    }

    
    public Point(String nom) {
        Nom = nom;
        Abscisse = 0;
        Ordonnée = 0;
    }

    
    public void Affiche() {
        System.out.println(Nom + " (" + Abscisse + ", " + Ordonnée + ")");
    }

    
    public void TranslHoriz(int a) {
        Abscisse += a;
    }

    public void TranslVert(int a) {
        Ordonnée += a;
    }

   
    public void Translation(int a, int b) {
        Abscisse += a;
        Ordonnée += b;
    }

   
    public boolean Coincide(Point p) {
        return (this.Abscisse == p.Abscisse) && (this.Ordonnée == p.Ordonnée);
    }

   
    public String getNom() {
        return Nom;
    }

    public int getAbscisse() {
        return Abscisse;
    }

    public int getOrdonnée() {
        return Ordonnée;
    }

    
    public void setNom(String ch) {
        Nom = ch;
    }

    public void setAbscisse(int a) {
        Abscisse = a;
    }

    public void setOrdonnée(int a) {
        Ordonnée = a;
    }
}