import static java.lang.IO.*;
void main() {
    int dia = Integer.parseInt(readln("Digite um número de 1 a 7 para exibir dia da semana: "));
     if (dia == 1){
         println("Domingo");
     }
     else if (dia == 2){
         println("Segunda");
     }
     else if (dia == 3){
         println("Terça");
     }
     else if (dia == 4){
         println("Quarta");
     }
     else if (dia == 5){
         println("Quinta");
     }
     else if (dia == 6){
         println("Sexta");
     }
     else if (dia == 7){
         println("Sábado");
     }
     else {
         println("Opção inválida!");
     }

}