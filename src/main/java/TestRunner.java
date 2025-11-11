public class TestRunner {
    public static void main(String[] args) {
        run("Addition.add(2,3)", Addition.add(2, 3) == 5);
        run("Addition.add(-1,1)", Addition.add(-1, 1) == 0);
        run("Addition.add(0,0)", Addition.add(0, 0) == 0);

        run("Subtraction.sub(5,3)", Subtraction.sub(5, 3) == 2);
        run("Subtraction.sub(-1,-1)", Subtraction.sub(-1, -1) == 0);
        run("Subtraction.sub(0,5)", Subtraction.sub(0, 5) == -5);
    }

    static void run(String name, boolean ok) {
        if (ok) System.out.println("[PASS] " + name);
        else System.out.println("[FAIL] " + name);
    }
}
