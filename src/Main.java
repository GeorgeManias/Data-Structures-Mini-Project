import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Question1
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (i % 2 == 0) {
                result.add(list.get(i));
            }
        }
        System.out.println(result);


        //Question2
        ArrayList<String> list1= new ArrayList<>();
        list1.add("red");
        list1.add("green");
        list1.add("blue");
        list1.add("yellow");

        ArrayList<String> list2 = new ArrayList<>();
        list2.add("blue");
        list2.add("yellow");
        list2.add("pink");

        list1.retainAll(list2);
        System.out.println(list2);


        //Question3
        Queue<Integer> queue1 = new LinkedList<>();
        queue1.add(1);
        queue1.add(2);
        queue1.add(3);
        queue1.add(4);
        queue1.add(5);

        Stack<Integer> stack1= new Stack<>();

        while (!queue1.isEmpty()){
            stack1.push(queue1.remove());
        }

        while(!stack1.isEmpty()){
            queue1.add(stack1.pop());
        }
        System.out.println(queue1);


        //Question4
        String sentence = "java is fun and java is powerful";
        String[] words= sentence.split(" ");

        HashSet<String> uniqueWords= new HashSet<>();

        for (String word: words){
            uniqueWords.add(word);
        }

        System.out.println(uniqueWords);

    }
}

/*
1.Remove Every Second Element from a List
Given an ArrayList<Integer>, remove every second element (index 1, 3, 5…) and display
the final list.
Example:
Input → [10, 20, 30, 40, 50]
Output → [10, 30, 50]


2.Find Common Elements of Two Lists
Take two ArrayList<String> and find the common elements using retainAll().
Example:
List1 → [red, green, blue, yellow]
List2 → [blue, yellow, pink]
Output → [blue, yellow]

3. Reverse a Queue using Stack
Insert 5 integers into a Queue<Integer>, then reverse the order using a Stack<Integer>.
Example:
Input Queue → [1, 2, 3, 4, 5]
Output Queue → [5, 4, 3, 2, 1]
4. Unique Words with Set
Take a sentence and store each word in a HashSet<String> to print unique words.
Example:
Input → "java is fun and java is powerful"
Output → [java, is, fun, and, powerful]
