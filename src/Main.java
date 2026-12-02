public class Main {

    @FunctionalInterface
    public interface NumberGenerator<T extends Number> {
        boolean cond(T arg);
    }

    public static NumberGenerator<? super Number> getGenerator() {
        return arg -> arg.intValue() > 0;
    }

    public static void main(String[] args) {
        NumberGenerator<? super Number> generator = getGenerator();

        System.out.println(generator.cond(1));
        System.out.println(generator.cond(6));
        System.out.println(generator.cond(0));
        System.out.println(generator.cond(-5));
        System.out.println(generator.cond(-8));
    }
}