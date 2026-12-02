package geometrie;

    public class Triangle extends Forme {
        private double coteA;
        private double coteB;
        private double coteC;

        public Triangle(double coteA, double coteB, double coteC, Point position) {
            super(position);

            // TODO : valider coteA, coteB, coteC > 0 et l'inégalité triangulaire
            if( coteA > 0  ){
                if ( coteA  >  coteB + coteC){
                    throw new IllegalArgumentException(" Cote A  n'est pas egale a Cote B ou cote C");
                }
            }
            if( coteB > 0  ){
                if ( coteB  > coteA + coteC){
                    throw new IllegalArgumentException(" Cote A  n'est pas egale a Cote B ou cote C");
                }
            }if( coteC > 0  ){
                if ( coteC  >coteA + coteB){
                    throw new IllegalArgumentException(" Cote A  n'est pas egale a Cote B ou cote C");
                }
            }
        }

        @Override
        public double calculerPerimetre() {
            return coteA + coteB + coteC;
        }

        @Override
        public double calculerAire() {
            double s = calculerPerimetre() / 2.0;
            return Math.sqrt(s * (s - coteA) * (s - coteB) * (s - coteC));
        }

}
