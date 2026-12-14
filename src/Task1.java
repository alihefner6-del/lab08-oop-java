public class Task1 {
    public static void main(String[] args) {
        Box<String> name = new Box<>("Alice");
        Box<Integer> age = new Box<>(20);
        Box<Double> empty = new Box<>(null);

        System.out.println(name);
        System.out.println(age.get() + 1);
        System.out.println(empty.isEmpty());
    }
}