import static java.lang.IO.*;
void main() {
    float peso = Float.parseFloat(readln("Digite seu peso: "));
    float altura = Float.parseFloat(readln("Digite sua altura: "));

    float imc = peso / altura * 2;

    if (imc < 16){
        println("Magreza leve");
    }
    else if (imc == 16 || imc < 17){
        println("Magreza moderada");
    }
    else if (imc == 17 || imc < 18.5){
        println("Magreza leve");
    }
    else if (imc == 18.5 || imc < 25){
        println("Saudável");
    }
    else if (imc == 25 || imc < 30){
        println("Sobrepeso");
    }
    else if (imc == 30 || imc < 35){
        println("Obesidade grau I");
    }
    else if (imc == 35 || imc < 40){
        println("Obesidade grau II");
    }
    else {
        println("Obesidade grau III");
    }
}