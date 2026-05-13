import static java.lang.IO.*;
void main() {
        float n1 = Float.parseFloat(readln());
        float n2 = Float.parseFloat(readln());
        float n3 = Float.parseFloat(readln());
        float n4 = Float.parseFloat(readln());

        float m = (n1+n2+n3+n4)/4;

        print("Media: " + m + "\n");

        if (m >= 9) print("A");
        else if (m >= 7.5) print("B");
        else if (m >= 6) print("C");
        else if (m >= 4) print("D");
        else print("E");

        if (m >= 6) print("\naprovado");
        else print("\nreprovado");
    }
