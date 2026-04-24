package tp5;
public class TestAbonnements {
    public static void main(String[] args) {
        Abonnement[] abonnements = new Abonnement[3];
        abonnements[0] = new AbonnementVideo("TIKTOK", 100, 4, true, true);
        abonnements[1] = new AbonnementMusique("YOUTUBE", 80, 2, 25, true);
        abonnements[2] = new AbonnementJeux("GAMEFREE", 120, 3, 60, 50);

        for (Abonnement a : abonnements) {
            a.afficherInfos();
            System.out.println(" pour le Cout: " + a.calculerCoutMensuel());
            System.out.println(" pour le Score: " + a.calculerScoreSatisfaction());}

        Reducible[] reducibles = new Reducible[2];
        reducibles[0] = (Reducible) abonnements[0];
        reducibles[1] = (Reducible) abonnements[1];

        for (Reducible r : reducibles) {
            System.out.println("  pour Réduction 20%: " + r.appliquerReduction(20));
            System.out.println(" pour Réduction 50%: " + r.appliquerReduction(50));}}}