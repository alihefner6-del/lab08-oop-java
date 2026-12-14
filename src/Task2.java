public class Task2 {
    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("Bishkek", 1_100_000);
        System.out.println(p);
        System.out.println(p.swap());

        var q = Pair.of("x", 3.14);
        System.out.println(q);
    }
}