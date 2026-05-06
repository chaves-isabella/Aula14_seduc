import static java.lang.IO.*;
void main() {
    float ladoa = Float.parseFloat(readln("Digite o valor do lado A do triângulo: "));
    float ladob = Float.parseFloat(readln("Digite o valor do lado B do triângulo: "));
    float ladoc = Float.parseFloat(readln("Digite o valor do lado C do triângulo: "));


    if (ladoa + ladob >= ladoc || ladob + ladoc >= ladoa || ladoc + ladoa >= ladob) {
        if (ladoa == ladob && ladob == ladoc) {
            println("Triângulo Equilátero");
        } else if (ladoa == ladob || ladoa == ladoc || ladob == ladoc) {
            println("Triângulo Isósceles");
        } else {
            println("Triângulo EScaleno");
        }
    } else {
        println("Isso não é um triângulo");
    }
}