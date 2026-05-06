import static java.lang.IO.*;
void main() {
    float consumo = Float.parseFloat(readln("Digite o valor do consumo de água por m3: "));

    if (consumo <= 10){
        println("Valor a pagar: R$ 44,95");
    }
    else if (consumo <= 20){
        println("Valor a pagar :" + 8.75 * consumo);
    }
    else if (consumo <= 50){
        println("Valor a pagar: " + consumo + 16.76);
    }
    else {
        println("Valor a pagar: " + consumo * 17.46);
    }
}