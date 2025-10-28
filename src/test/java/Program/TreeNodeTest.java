package Program;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TreeNodeTest {
    @Test
    public void CheckingRepeatZeroTest(){
        int[][] numbers = new int [3][];
        numbers[0] = new int[]{2, 4, 3};
        numbers[1] = new int[]{1, 0, 5};
        numbers[2] = new int[]{7, 8, 6};

        TreeNode node = new TreeNode(numbers);

        boolean[] result = node.CheckRepeat();

        for (boolean b : result) {
            Assertions.assertTrue(b);
        }
    }

    @Test
    public void CheckingRepeatUpTest(){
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

        node.children.add(node2);

        boolean[] result = node.CheckRepeat();
        boolean[] temp = new boolean[]{false,false,true,true};
        for (int i = 0; i < result.length; i++){
            Assertions.assertEquals(temp[i], result[i]);
        }
    }

    @Test
    public void CheckForStepsTest(){
        int[][] numbers = new int [3][];
        numbers[0] = new int[]{2, 4, 3};
        numbers[1] = new int[]{1, 8, 5};
        numbers[2] = new int[]{7, 0, 6};
        TreeNode node = new TreeNode(numbers);

        boolean[] result = TreeNode.CheckForSteps(node.ReturnPosition());
        boolean[] temp = new boolean[]{true,false,true,true};
        for(int i = 0; i < result.length; i++){
            Assertions.assertEquals(temp[i], result[i]);
        }
    }
    @Test
    public void ChangeNumbersTest(){
        int[][] numbers = new int [3][];
        numbers[0] = new int[]{2, 4, 3};
        numbers[1] = new int[]{1, 8, 5};
        numbers[2] = new int[]{7, 0, 6};
        TreeNode node = new TreeNode(numbers);

        TreeNode newChild = new TreeNode(node);

        int[][] numbersRight = new int [3][];
        numbersRight[0] = new int[]{2, 4, 3};
        numbersRight[1] = new int[]{1, 0, 5};
        numbersRight[2] = new int[]{7, 8, 6};

        for(int i = 0; i < numbers.length; i++){
            for(int j = 0; j < numbers[i].length; j++){
                Assertions.assertEquals(numbersRight[i][j], newChild.numbers[i][j]);
            }
        }
    }

    @Test
    public void UniqueDataTest(){
        int[][] numbers = new int [3][];
        numbers[0] = new int[]{2, 4, 3};
        numbers[1] = new int[]{1, 8, 5};
        numbers[2] = new int[]{7, 0, 6};
        TreeNode node = new TreeNode(numbers);

        TreeNode node2 = new TreeNode(node);

        Assertions.assertNotEquals(node.numbers, node2.numbers);
    }

    @Test
    public void CheckingErrorsTest(){
        int[][] numbers = new int [3][];
        numbers[0] = new int[]{1, 2, 3};
        numbers[1] = new int[]{4, 5, 6};
        numbers[2] = new int[]{7, 8, 0};
        TreeNode node = new TreeNode(numbers);

        Assertions.assertEquals(0, node.СheckErrors());
    }
}
