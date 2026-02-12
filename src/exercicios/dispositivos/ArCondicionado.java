package exercicios.dispositivos;

public class ArCondicionado implements Controlavel {
   boolean ligado = false;

   public void ligar(){
        if(ligado){
            System.out.println("O ar condicionado já está ligado");
        } else {
            ligado = true;
            System.out.println("O ar condicionado foi ligado");
        }
    };
    public void desligar(){
        if(!ligado){
            System.out.println("O ar condicionado já está desligado");
        } else {
            ligado = false;
            System.out.println("O ar condicionado foi desligado");
        }
    }
}
