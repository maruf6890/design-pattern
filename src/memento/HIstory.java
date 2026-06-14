package memento;


import java.util.Stack;

public class HIstory {
        private Stack<Memento> history= new Stack<>();

        public void push(Memento m) {
           history.push(m);
        }

        public Memento pop() {
            return history.pop();
        }
}
