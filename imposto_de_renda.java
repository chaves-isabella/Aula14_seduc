import static java.lang.IO.*;
    void main() {
        float salario = Float.parseFloat(readln("Digite o valor do seu salario: "));

        float inss = 0;
        float irrf = 0;

        // INSS
        if (salario <= 1320) {
            inss = salario * 0.075f;
        }
        else if (salario <= 2571.29) {
            inss = salario * 0.09f;
        }
        else if (salario <= 3856.94) {
            inss = salario * 0.12f;
        }
        else {
            inss = salario * 0.14f;
        }

        // IRRF
        if (salario <= 2112) {
            irrf = 0;
        }
        else if (salario <= 2826.65) {
            irrf = salario * 0.075f;
        }
        else if (salario <= 3751.05) {
            irrf = salario * 0.15f;
        }
        else if (salario <= 4664.68) {
            irrf = salario * 0.225f;
        }
        else {
            irrf = salario * 0.275f;
        }

        float total = salario - inss - irrf;

        print("Salario: R$ " + salario + "\n");
        print("INSS: R$ " + inss + "\n");
        print("IRRF: R$ " + irrf + "\n");
        print("Salario liquido: R$ " + total);

    }
