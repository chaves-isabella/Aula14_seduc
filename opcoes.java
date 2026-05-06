import static java.lang.IO.*;
void main() {
    int opcoes = Integer.parseInt(readln("Digite a opção desejada: "));

    if (opcoes == 1){
        println("Você selecionou a opção 1");
    }
    else if (opcoes == 2){
        println("Você selecionou a opção 2");
    }
    else if (opcoes == 3){
        println("Você selecionou a opção 3");
    }
    else if (opcoes == 4){
        println("Você selecionou sair");
    }
    else {
        println("Opção inválida!!!");
    }
    println("Fim do programa!");
}