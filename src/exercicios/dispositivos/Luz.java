package exercicios.dispositivos;

public class Luz {
    boolean ligado = false;

    public void ligar(){
        if(ligado){
            System.out.println("A luz já está ligada");
        } else {
            ligado = true;
            System.out.println("A luz foi ligada");
        }
    };
    public void desligar(){
        if(!ligado){
            System.out.println("A luz já está desligada");
        } else {
            ligado = false;
            System.out.println("A luz foi desligada");
        }
    }
}
