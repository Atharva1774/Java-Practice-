public class encapsulation {
    private int age = 50;

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {
        encapsulation person = new encapsulation();

        if (person.getAge() >= 18) {
            System.out.println("The candidate is eligible for voting");
        } else {
            System.out.println("Not eligible for voting");
        }
    }
}