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
        System.out.println(TreeNode.estimate);

        boolean found = false;
        while(!found){
            Arrays.sort(TreeNode.estimate.toArray());
        }

        ReturnToChikago();
    }
    public static void ReturnToChikago(){
        System.out.println("vodku peredavai i zakusivai");
    }
}