public class Main {

    public static class Box<T> {
        private T object;

        public static <T > Box < T > getBox() {
            return new Box<>();
    }

        public T get () {
        return object;
    }

        public void put (T object) {
        this.object = object;
        }
    }

    public static void main(String[] args) {
        Box<String> box = Box.getBox();
        box.put("Vlad");
        System.out.println(box.get());

        Box<Integer> intBox = Box.getBox();
        intBox.put(72);
        System.out.println(intBox.get());

        Box<String> empty = Box.getBox();
        System.out.println(empty.get());
    }
}