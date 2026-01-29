import java.util.Scanner;

public class cont {
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        int edad=17;
        boolean bandera = false;
        if(edad>=18){
            bandera= true;
        }


        String usuariopredeterminado ="Miguel";
        String usuarioingresado ="Miguel";

        if (usuariopredeterminado.equals(usuarioingresado)){
            System.out.println("AAA");
        }
        //Estamos en la linea 1500
        if(bandera == true ){
            System.out.println("Puedes votar");
        }

        System.out.println("No puedes votar");
    }
}
