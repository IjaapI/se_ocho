
package semana.pkg8p;

public class Semana8p {

    public static void main(String[] args) {
     

        Vehiculo auto = new Auto();
        Vehiculo bici = new Bicicleta();
        Vehiculo moto = new Moto();

        auto.arrancar();
        auto.frenar();

        System.out.println();

        bici.arrancar();
        bici.frenar();

        System.out.println();

        moto.arrancar();
        moto.frenar();

    }
    
}
