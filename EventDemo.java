import java.util.Scanner;

public class EventDemo {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Event first = new Event();
        Event second = new Event();
        Event third = new Event();

        getEventData(input, first, 1);
        getEventData(input, second, 2);
        getEventData(input, third, 3);

        System.out.println();
        displayEvent(first);
        displayEvent(second);
        displayEvent(third);

        System.out.println();
        compareEvents(first, second);
        compareEvents(first, third);
        compareEvents(second, third);

        input.close();
    }

    public static void getEventData(Scanner input, Event event, int number) {
        System.out.print("Enter event number for event " + number + " >> ");
        event.setEventNumber(input.nextLine());
        System.out.print("Enter number of guests for event " + number + " >> ");
        event.setGuests(Integer.parseInt(input.nextLine().trim()));
    }

    public static void displayEvent(Event event) {
        System.out.println("Event number " + event.getEventNumber()
                + ", guests: " + event.getGuests()
                + ", price per guest: $" + event.getPricePerGuest()
                + ", total price: $" + event.getPrice());
    }

    public static Event getLargerEvent(Event one, Event two) {
        if (one.getGuests() >= two.getGuests()) {
            return one;
        } else {
            return two;
        }
    }

    public static void compareEvents(Event one, Event two) {
        Event larger = getLargerEvent(one, two);
        System.out.println("Event " + one.getEventNumber() + " has " + one.getGuests() + " guests");
        System.out.println("Event " + two.getEventNumber() + " has " + two.getGuests() + " guests");
        System.out.println("The larger event is " + larger.getEventNumber()
                + " with " + larger.getGuests() + " guests");
        System.out.println();
    }
}