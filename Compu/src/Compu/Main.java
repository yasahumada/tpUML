package Compu;

import Compu.Computadora;

public class Main {

    public static void main(String[] args) {
        Propietario propietario = new Propietario("Alicia Ahumada", "40123456");
        Computadora compu = new Computadora("HP", "SN-987654", "ASUS Prime B450", "AMD B450");
        compu.setPropietario(propietario);

        System.out.println(compu);
    }

    private static class compu {

        public compu() {
        }
    }
}