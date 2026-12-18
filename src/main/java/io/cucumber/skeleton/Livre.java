package io.cucumber.skeleton;

public class Livre {

    private int tome;

    Livre(){
        this.tome = 1;
    }

    Livre(int tome){
        this.tome = tome;
    }

    public int getTome () {
        return this.tome;
    }

    public double price() {
        return 8.0;
    }
}
