
 // Hélio Cassimiro de Souza Neto
 // Matrícula: 1261940735

 public class App {
 
 public static int contarPares(int num[]){
   
   int contadorPares = 0;

     for(int i= 0; i < num.length; i++){

       if (num[i] % 2 == 0) {    
        contadorPares ++;         
        }
       } 

   System.out.println("Numero de pares: " + contadorPares); 
   return contadorPares;
 }   

    public static void main(String[] args) throws Exception {

       int num[] = {1, 3, 6, 9, 13, 12, 16};
        contarPares(num);





    }
}
