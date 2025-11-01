import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.util.Comparator;
import java.util.Iterator;
public class Test {
    public static void main(String[] args){
        //Instantiating two lists
        ArrayList<String> animalAL = new ArrayList<>(500);
        LinkedList<String> animalLL = new LinkedList<>();
        try{
            //populating two lists with data from text file
            Scanner read = new Scanner(new File("animals.txt"));
            while(read.hasNextLine()){
                String animal = read.nextLine();
                animalAL.add(animal);
                animalLL.add(animal);
        }
        read.close();
        }catch(FileNotFoundException e){
            System.out.println("File not found");
        }
        int cTotalAL, rTotalAL, aTotalAL;
        cTotalAL = rTotalAL = aTotalAL = 0;

        int cTotalLL, rTotalLL, aTotalLL;
        cTotalLL = rTotalLL = aTotalLL = 0;

        for(int i=0;i<20;i++){
            int randomIndex = (int)(Math.random()*animalAL.size());
            String randomAnimal = animalAL.get(randomIndex);
            animalAL.contains(randomAnimal);
            animalAL.remove(randomAnimal);
            animalAL.add(randomIndex,randomAnimal);

            animalLL.contains(randomAnimal);
            animalLL.remove(randomAnimal);
            animalLL.add(randomIndex,randomAnimal);

            System.out.printf("%-30s\t%-10d\t%-10d\t%-10d\t%-10d\t%-10d\t%-10d\n",randomAnimal,
            ArrayList.cIterations, LinkedList.cIterations,
            ArrayList.rIterations, LinkedList.rIterations,
             ArrayList.aIterations, LinkedList.aIterations);
            cTotalAL+=ArrayList.cIterations;
            rTotalAL+=ArrayList.rIterations;
            aTotalAL+=ArrayList.aIterations;

            cTotalLL+=LinkedList.cIterations;
            rTotalLL+=LinkedList.rIterations;
            aTotalLL+=LinkedList.aIterations;
            
        }
        System.out.printf("%-30s\t%-10d\t%-10d\t%-10d\t%-10d\t%-10d\t%-10d\n", "Average",
        cTotalAL/20, cTotalLL/20,
        rTotalAL/20, rTotalLL/20,
        aTotalAL/20, aTotalLL/20);
        // testing sort
        animalAL.sort(null); // natural ordering: alphabetical
        animalLL.sort(null);
        System.out.println("\nArrayList Sorted Alphabetically\n");
        print(animalAL.iterator());
        System.out.println("\nLinkedList Sorted Alphabetically\n");
        print(animalLL.iterator());
        int NOALIterations = ArrayList.sIterations;
        int NOLLIterations = LinkedList.sIterations;


        class ComparatorByLength implements Comparator<String>{
            public int compare(String s1,String s2){
                return s1.length()-s2.length();
            }
        }

        animalAL.sort(new ComparatorByLength()); //ordering by length
        animalLL.sort(new ComparatorByLength());
        System.out.println("\nArrayList Sorted by Length\n");
        print(animalAL.iterator());
        System.out.println("\nLinkedList Sorted by Length\n");
        print(animalLL.iterator());
        System.out.printf("%-15s\t%-10d\t%-10d\n","ArrayList",NOALIterations,ArrayList.sIterations);
        System.out.printf("%-15s\t%-10d\t%-10d\n","LinkedList",NOLLIterations,LinkedList.sIterations);


    }

    public static <E> void print(Iterator<E> iter){
        while(iter.hasNext()){
            System.out.println(iter.next());
        }
    }
}
