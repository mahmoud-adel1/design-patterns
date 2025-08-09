package package1;

public class Main {
    public static void main(String[] args) {
        SortingContext context = new SortingContext();

        context.setSortingStrategy(new SelectionSort());
        context.performSort(new int[]{3,2,1});

        context.setSortingStrategy(new InsertionSort());
        context.performSort(new int[]{3,2,1});

        context.setSortingStrategy(new BubbleSort());
        context.performSort(new int[]{3,2,1});



    }
}
