package Program;

import com.sun.source.tree.Tree;

import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int[][] numbers = new int [3][];
        numbers[0] = new int[]{2, 4, 3};
        numbers[1] = new int[]{1, 8, 5};
        numbers[2] = new int[]{7, 0, 6};

        TreeNode root = new TreeNode(numbers);
        root.CalcFunction();
        System.out.println(TreeNode.estimate);

        boolean valid = false;
        boolean found = false;
        int counter = 0;
        while(!found){
            Object[] elements = TreeNode.estimate.toArray();
            Arrays.sort(elements);

            while(!valid){
                TreeNode temp = (TreeNode) elements[counter];
                switch(temp.CountChildren()){
                    case 1:
                        break;
                    case 2:
                        break;
                    default:
                        counter++;
                        break;
                }
            }

            valid = false;
            counter = 0;
        }

        ReturnToChikago();
    }
    public static void ReturnToChikago(){
        System.out.println("vodku peredavai i zakusivai");
    }
}