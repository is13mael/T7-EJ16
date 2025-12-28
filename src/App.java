public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = new int[20];

        for(int i = 0; i < numeros.length; i++){
            numeros[i] = (int)(Math.random()*401);
        }

        for(int i = 0; i < numeros.length; i++){
            System.out.print(numeros[i] + " ");
        }

        System.out.println();

        System.out.print("¿Qué números quiere resaltar? (1- los múltiplos de 5, 2- los múltiplos de 7): ");
        int opcion = Integer.parseInt(System.console().readLine());

        //Array con número resaltado
        for(int i = 0; i < numeros.length; i++){
            //Resaltar múltiplos de 5
            if (opcion == 1) {
                if (numeros[i] % 5 == 0) {
                    System.out.print("["+ numeros[i]+"] ");
                }else{
                    System.out.print(numeros[i] + " ");
                }
            }else if(opcion == 2){
            //Resaltar múltiplos de 7
                if (numeros[i] % 7 == 0) {
                    System.out.print("["+ numeros[i] +"] ");
                }else{
                    System.out.print(numeros[i] + " ");
                }
            }
        }
        System.out.println();
    }
}