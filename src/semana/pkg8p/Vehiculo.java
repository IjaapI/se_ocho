
package semana.pkg8p;

public interface Vehiculo {
    void arrancar(); 
    void frenar();
}


class Auto implements Vehiculo {
    @Override
    public void arrancar() {
        System.out.println("El auto enciende su motor y arranca.");
    }

    @Override
    public void frenar() {
        System.out.println("El auto frena con el sistema ABS.");
    }
}


class Bicicleta implements Vehiculo {
    @Override
    public void arrancar() {
        System.out.println("El ciclista empieza a pedalear para avanzar.");
    }

    @Override
    public void frenar() {
        System.out.println("La bicicleta frena usando las zapatas de freno.");
    }
}

class Moto implements Vehiculo {
    @Override
    public void arrancar() {
        System.out.println("La moto arranca con un giro de llave y aceleracion.");
    }

    @Override
    public void frenar() {
        System.out.println("La moto frena con el freno delantero y trasero.");
    }
}