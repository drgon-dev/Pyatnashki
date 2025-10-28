package Program;
import java.util.ArrayList;
import java.util.List;

public class TreeNode implements Comparable<TreeNode> {
    TreeNode parent;
    ArrayList<TreeNode> children;
    int[][] numbers;
    int layer;
    int function;
    static List<TreeNode> estimate = new ArrayList<>();
    TreeNode(TreeNode origin){
        this.parent = origin.parent;
        this.children = origin.children;
        this.numbers = origin.numbers;
        this.function = origin.function;
        this.layer = origin.layer;
        estimate.add(this);
    }

    TreeNode(int[][] input){
        this.numbers = input;
        layer = 0;
        estimate.add(this);
        children = new ArrayList<>();
    }

    /**Возвращает пару значений - координаты пустой ячейки */
    public Pair ReturnPosition(){
        Pair result = new Pair();

        for(int i = 0; i < numbers.length; i++){
            for(int j = 0; j < numbers[i].length; j++){
                if(numbers[i][j] == 0){
                    result.setFirst(i);
                    result.setSecond(j);
                }
            }
        }
        return result;
    }

    /**Возвращает 4 значения: возможность двигать вверх, вниз, влево и вправо */
    public static boolean[] CheckForSteps(Pair input){
        boolean[] result = new boolean[4];

        switch (input.getFirst()){
            case 0:
                result[1] = true;
                break;
            case 2:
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
            case 2:
                result[2] = true;
                break;
            default:
                result[2] = true;
                result[3] = true;
                break;
        }

        return result;
    }

    void AddChild(TreeNode child){
        this.children.add(child);
        child.parent = this;
        child.layer = this.layer + 1;
    }

    /**Вычисляет значение функции приближения к решению */
    void CalcFunction(){
        this.function = checkErrors(this.numbers) + this.layer;
    }

    static int checkErrors(int[][] input){
        int counter = 0;
        int result = 0;
        for (int[] ints : input) {
            for (int anInt : ints) {
                counter++;
                if (anInt != counter)
                    result++;
            }
        }
        return result;
    }

    public int CountChildren(){
        return children.size();
    }

    /**Проверка на повторы у родителей или потомков, возвращает массив из 4 boolean */
    public boolean[] CheckRepeat(){
        Pair cords = ReturnPosition();
        boolean[] possibilities = CheckForSteps(cords);
        Pair tempCords;

        if(parent != null) {
            tempCords = parent.ReturnPosition();
            tempCords = tempCords.subtract(cords);
            if (tempCords.getFirst() == 1) {
                possibilities[1] = false;
            }
            if (tempCords.getFirst() == -1) {
                possibilities[0] = false;
            }
            if (tempCords.getSecond() == 1) {
                possibilities[3] = false;
            }
            if (tempCords.getFirst() == -1) {
                possibilities[2] = false;
            }
        }

        if(children == null)
            return possibilities;

        for(TreeNode node : children) {
            tempCords = node.ReturnPosition();
            tempCords = tempCords.subtract(cords);

            if(tempCords.getFirst() == 1){
                possibilities[1] = false;
            }
            if(tempCords.getFirst() == -1){
                possibilities[0] = false;
            }
            if(tempCords.getSecond() == 1){
                possibilities[3] = false;
            }
            if(tempCords.getFirst() == -1){
                possibilities[2] = false;
            }
        }

        return possibilities;
    }

    @Override
    public int compareTo(TreeNode other){
        this.CalcFunction();
        other.CalcFunction();
        if(this.function == other.function)
            return 0;
        if(this.function < other.function)
            return -1;
        return 1;
    }
}