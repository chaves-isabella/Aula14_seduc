import static java.lang.IO.*;
void main() {
    float consumo = Float.parseFloat(readln("Digite o valor do consumo de água por m3: "));

    if (consumo <= 10){
        println("Valor a pagar: R$ 7,59");
    }
    else if (consumo <= 20){
        println("Valor a pagar :" + 1.31 * consumo);
    }
    else if (consumo <= 30){
        println("Valor a pagar: " + consumo + 4.64);
    }
    else if (consumo <= 50){
        println("Valor a pagar: " + consumo * 6.62);
    }
    else {
        println("Valor a pagar: " + consumo * 7.31);
    }
}