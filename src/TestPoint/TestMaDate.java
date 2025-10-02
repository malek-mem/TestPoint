package TestPoint;

public class TestMaDate {
    public static void main(String[] args) {
       
        MaDate d1 = new MaDate(15, 8, 2025);
        MaDate d2 = new MaDate(2024); 
        MaDate d3 = new MaDate(1, 1, 2023);

       
        d2.setJour(31);
        d2.setMois(12);

        
        System.out.println("Dates initiales :");
        System.out.println("d1 : " + d1);
        System.out.println("d2 : " + d2);
        System.out.println("d3 : " + d3);

        
        System.out.println("\nVérification si d1 et d2 coïncident :");
        if (d1.toString().equals(d2.toString())) {
            System.out.println("d1 et d2 coïncident");
        } else {
            System.out.println("d1 et d2 ne coïncident pas");
        }

       
        System.out.println("\nAjout d'un jour à d1 :");
        d1.ajouterUnJour();
        System.out.println(d1);

        
        System.out.println("\nAjout de 40 jours à d3 :");
        d3.ajouterPlusieursJours(40);
        System.out.println(d3);

       
        System.out.println("\nAjout d'un mois à d2 :");
        d2.ajouterUnMois();
        System.out.println(d2);

        
        System.out.println("\nAjout d'une année à d3 :");
        d3.ajouterUnAn();
        System.out.println(d3);

        System.out.println("\nFin du test.");
    }
}