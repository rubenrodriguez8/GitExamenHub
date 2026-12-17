/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examengitm26.pkg2;

/**
 *
 * @author Ruben NUEVO
 */
public class CocheRC {
     // atributos de la clase coche teledirigido
    int velocidad;
    String direccion;
    int bateria;

    // constructores
    CocheRC() {
        velocidad = 0;
        direccion = "Recto";
        bateria = 100;
    }

    CocheRC(int velocidad, String direccion, int bateria) {
        this.velocidad = velocidad;
        this.direccion = direccion;
        this.bateria = bateria;
    }


 int acelerar() {
        if (bateria > 0) {
            if (velocidad + 10 <= 100) {
                velocidad = velocidad + 10;
            } else {
                 velocidad = 100;
            }
            bateria = bateria - 5;
        }
        return velocidad;
    }

    int frenar() {
        if (velocidad - 10 >= 0) {
            velocidad = velocidad - 10;
        } else {
            velocidad = 0;
        }
        return velocidad;
    }

    String girar(String nuevaDireccion) {
        if (nuevaDireccion.equalsIgnoreCase("Izquierda") 
                || nuevaDireccion.equalsIgnoreCase("Derecha") 
                || nuevaDireccion.equalsIgnoreCase("Recto")) {
            this.direccion = nuevaDireccion;
        }
        return direccion;
    }


 void mostrarEstado() {
        System.out.println("COCHE RC -> Velocidad: " + velocidad + " km/h | Dirección: " + direccion + " | Batería: " + bateria + "%");
 }
}
 


    
            