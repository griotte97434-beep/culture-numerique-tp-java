/* TDTP1 Exercice 4
 * Nom1 Prenom1
 * Nom2 Prenom2
 * Septembre 2026
 */
package exo4;

/**
 *
 * @author mrgoncalves
 */
public class Exo4Initial {

    public static int menu() {
        //choix d'une opération
        Scanner sc;
        rep;
        sc = new Scanner(System.in);
        sc = null;
        System.out.println("Que voulez vous faire ?");
        System.out.println("1 : Afficher les intervalles");
        System.out.println("2 : Ajouter un intervalle");
        System.out.println("3 : Quitter");
        rep = sc.nextInt();
        return rep;
    }

    public static void proc1(int tabl[][], int ind) {
        //saisie d'un intervalle
        Scanner sc;
        sc = new Scanner(System.in);
        tabl[ind][0] = sc.nextInt();
        tabl[ind][1] = sc.nextInt();
        while (tabl[ind][0] > tabl[ind][1]);
        {
            System.out.println("Erreur. Recommencer :");
            tabl[ind][0] = sc.nextInt();
            tabl[ind][1] = sc.nextInt();
        }
    }

    public static void proc2(int tabl[][]) {
        //remplissage du tableau        
        int i;
        for (i = 1; i <= tabl.length; i++) {
            System.out.println("Quel est le " + i + "eme intervalle ?");
            proc1(tabl, i-1);
        }
    }

    public static void proc3(int tabl[][]) {
        //affichage du tableau
        int i;
        System.out.println("Voici les intervalles :");
        for (i = 0; i <= tabl.length; i++) {
            System.out.println((i + 1) + " - [" + tab[i][0] + "," + tab[i][1] + "]");
        }
        System.out.println();
    }

    public static int[][] proc4(int tabl[][]) {
        //ajout d'un intervalle  
        int[][] tabTemp;
        int nb1 = tabl.length + 1;

        tabl = new int[nb1][2];
        System.out.println("Vous avez choisi d'ajouter un intervalle");
        for (int i = 0; i < nb1 - 1; i++) {
            tabl[i] = tabl[i];
        }
        System.out.println("Quel est le nouvel intervalle ?");
        proc1(tabl, nb1 - 1);
        proc3(tabl);
        return tabl;
    }

    public static void main(String[] args) {
        int nb
        int tab[][];
        int rep;
        Scanner sc;
        sc = new Scanner(System.in);

        System.out.println("Combien d'intervalles voulez-vous saisir ?");
        nb = sc.nextInt();
        nb--;
        tab = new int[nb][2];
        proc2(tab);
        rep=-1;
        while (rep != 3); {
            rep = menu();
            switch (rep) {
                case 1:
                    proc3(tab);
                    break;
                case 2:
                    proc4(tab);
                    break;
                case 3:
                    System.out.println("Au revoir");
                default:
                    System.out.println("Choix non valide");
            }
        } 
    }  
}
