public class Point {
    private int x;
    private int y;

    // Constructeur
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    
    public void afficher() {
        System.out.println("(" + x + ", " + y + ")");
    }
}


//programme pricipal
public class TestMatricePoints {

    public static void main(String[] args) {

        // Création de la matrice (2 tableaux : taille 2 et 3)
        Point[][] matriceDePoints;
        matriceDePoints = new Point[2][];

        matriceDePoints[0] = new Point[2];
        matriceDePoints[1] = new Point[3];

        
        Point p1 = new Point(10, 15);
        Point p2 = new Point(11, 16);
        Point p3 = new Point(12, 17);
        Point p4 = new Point(13, 18);
        Point p5 = new Point(14, 19);

        matriceDePoints[0][0] = p1;
        matriceDePoints[0][1] = p2;

        matriceDePoints[1][0] = p3;
        matriceDePoints[1][1] = p4;
        matriceDePoints[1][2] = p5;

    
        System.out.println("Contenu de la matrice de points :");
        for (int i = 0; i < matriceDePoints.length; i++) {
            for (int j = 0; j < matriceDePoints[i].length; j++) {
                matriceDePoints[i][j].afficher();
            }
        }
    }
}
