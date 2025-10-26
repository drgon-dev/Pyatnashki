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

    /**Возвращает пару значений - координаты пустой ячейки */
    public static Pair ReturnPosition(int[][] input){
        Pair result = new Pair();

        for(int i = 0; i < input.length; i++){
            for(int j = 0; j < input[i].length; j++){
                if(input[i][j] == 0){
                    result.setFirst(i);
                    result.setSecond(j);
                }
            }
        }
        return result;
    }

    /**Возвращает 4 значения: возможность двигать вверх, вниз, влево и вправо */
    boolean[] CheckForSteps(Pair input){
        boolean[] result = new boolean[4];

        switch (input.getFirst()){
            case 0:
                result[1] = true;
                break;
            case 3:
                result[0] = true;
                break;
            default:
                result[0] = true;
                result[1] = true;
        }

        switch(input.getSecond()){
            case 0:
                result[3] = true;
                break;
            case 3:
                result[2] = true;
                break;
            default:
                result[2] = true;
                result[3] = true;
                break;
        }

        return result;
    }

}