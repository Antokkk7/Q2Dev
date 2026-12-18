public class MarsRover {

    int x,y = 0;
    String[] orientations = {"N","E", "S", "O"};
    int indice_orientation = 0;


    public void move(String commandes) {
        for (String commande : commandes.split("")) {
            if (commande.equals("M")){
                if(orientations[indice_orientation].equals("O")){
                    x = ( x + 9 ) % Mars.SIZEPLANET;
                }else {
                    y = (y  + 1) % Mars.SIZEPLANET;
                }
            }
            if (commande.equals("R")){
                indice_orientation = (indice_orientation + 1) % 4;
            }
            if (commande.equals("L")){
                indice_orientation = (indice_orientation + 3) % 4;
            }
        }
    }


    public String position() {
        return x + "," + y + "," + orientations[indice_orientation];
    }
}
