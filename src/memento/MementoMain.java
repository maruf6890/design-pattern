package memento;

public class MementoMain {
    public static void main(String[] args) {
        Originator originator = new Originator();
        originator.setState("State 1");
        System.out.println("Current State: " + originator.getState());

        HIstory caretaker = new HIstory();
        caretaker.push(originator.save());

        originator.setState("State 2");
        System.out.println("Current State: " + originator.getState());
        originator.restore(caretaker.pop());
        System.out.println("Restored State: " + originator.getState());
    }
}
