import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;
public class EjercicioIntegrador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continuar = true;
        List<Integer> lista = new ArrayList<>();

        while (continuar) {
            System.out.println("Introduce el nombre del archivo: (enteros.txt)");
            String nombre = sc.nextLine();

            try (BufferedReader br = new BufferedReader(new FileReader(nombre))) {
                String linea;
                System.out.println("-------Posibles errores-------");
                //hacemos otro while para que, aubque salte la excepcion, vuelva a seguir haciendo e programa, haciendo asi que lea todo el fichero
                while(continuar){
                    //metemos este try aquí, ya que tenemos que capturar la excepcion aquí para que no se reinicie el programa entero
                    try{
                        while ((linea = br.readLine()) != null) {
                            linea = linea.trim();
                            int numero = Integer.parseInt(linea);
                            lista.add(numero);
                        }
                        continuar = false;
                    }catch(NumberFormatException e){
                        System.out.println("Hay un valor no entero");
                    }
                }
            }catch (IOException e){
                System.out.println("No existe el archivo");
            }
        }
        System.out.println();
        System.out.println("-------Operaciones-------");
        System.out.println("Media: " + media(lista));
        System.out.println();

        List<Integer> mayores = new ArrayList<>(mayor(lista, media(lista)));
        System.out.println("Valores mayores que la media: " + mayores);
        System.out.println();

        continuar = true;

        while (continuar) {
            System.out.println("Introduce el nombre del fichero de salida:");
            String fin = sc.nextLine();
            try(BufferedWriter escritor = new BufferedWriter(new FileWriter(fin))){
                for (Integer numero : mayores) {
                    escritor.write(numero + "");
                    escritor.newLine();
                }
                continuar = false;
                System.out.println("Valores introducidos");
            }catch(IOException e){
                System.out.println("No existe el fichero, vuelva a intentarlo");
            }
        }
    }

    public static int media(List<Integer> lista){
        int media = 0;
        for (int i : lista) {
            media+=i;
        }
        media = media/lista.size();
        return media;
    }

    public static List<Integer> mayor(List<Integer> lista, int media){
        List<Integer> mayores = new ArrayList<>();
        for (int i : lista) {
            if(i>media){
                mayores.add(i);
            }
        }
        return  mayores;
    }
}