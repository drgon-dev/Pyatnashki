package Program;

import org.junit.Assert;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;

public class TreeNodeTest {
    @Test
    public void CheckingRepeatZero(){
        int[][] numbers = new int [3][];
        numbers[0] = new int[]{2, 4, 3};
        numbers[1] = new int[]{1, 0, 5};
        numbers[2] = new int[]{7, 8, 6};

        TreeNode node = new TreeNode(numbers);

        boolean[] result = node.CheckRepeat();

        for (int i = 0; i < result.length; i++){
            Assertions.assertEquals(true, result[i]);
        }
    }

    @Test
    public void CheckingRepeatUp(){
        int[][] numbers = new int [3][];
        numbers[0] = new int[]{2, 4, 3};
        numbers[1] = new int[]{1, 8, 5};
        numbers[2] = new int[]{7, 0, 6};
        TreeNode node = new TreeNode(numbers);

        int[][] numbers2 = new int [3][];
        numbers2[0] = new int[]{2, 4, 3};
        numbers2[1] = new int[]{1, 0, 5};
        numbers2[2] = new int[]{7, 8, 6};
        TreeNode node2 = new TreeNode(numbers2);

        node.AddChild(node2);

        boolean[] result = node.CheckRepeat();
        boolean[] temp = new boolean[]{false,false,true,true};
        for (int i = 0; i < result.length; i++){
            Assertions.assertEquals(temp[i], result[i]);
        }
    }
}
