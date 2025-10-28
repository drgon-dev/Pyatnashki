package Program;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[][] numbers = new int [3][];
        numbers[0] = new int[]{2, 4, 3};
        numbers[1] = new int[]{1, 8, 5};
        numbers[2] = new int[]{7, 0, 6};

        TreeNode root = new TreeNode(numbers);
        root.CalcFunction();

        boolean valid = false;
        boolean found = false;
        int counter = 0;
        while(!found){
            Object[] elements = TreeNode.estimate.toArray();
            Arrays.sort(elements);
            System.out.println("количество элементов дерева поиска решений: " + elements.length);

            while(!valid){
                TreeNode temp = (TreeNode) elements[counter];
                boolean[] info = temp.CheckRepeat();

                if(temp.СheckErrors() == 0){
                    System.out.println("Решение найдено!!!");
                    found = true;
                    valid = true;
                }
                else if(!(info[0] || info[1] || info[2] || info [3])){
                    counter++;
                }
                else{
                    TreeNode newChild = new TreeNode(temp);
                    newChild.PrintNumbers();
                    valid = true;
                }
            }

            valid = false;
            counter = 0;
        }
        System.out.println("КПД " + (1 / (float) TreeNode.estimate.toArray().length * 100) + "%" );
    }
}