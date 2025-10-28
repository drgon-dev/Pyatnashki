package Program;
import java.util.ArrayList;
import java.util.List;

public class TreeNode implements Comparable<TreeNode> {
    TreeNode parent;
    ArrayList<TreeNode> children;
    int[][] numbers;
    int layer;
    public static int layerk = 1;
    public static int errork = 1;
    int function;
    static List<TreeNode> estimate = new ArrayList<>();
    TreeNode(TreeNode origin){
        this.parent = origin.parent;
        origin.children.add(this);
        this.layer = origin.layer + 1;

        children = new ArrayList<>();

        this.numbers = new int[3][];
        for(int i = 0; i < 3; i++){
            this.numbers[i] = new int[3];
            for(int j = 0; j < 3; j++){
                this.numbers[i][j] = origin.numbers[i][j];
            }
        }

        ChangeNumbers(origin.CheckRepeat());

        CalcFunction();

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

    /**Вычисляет значение функции приближения к решению */
    void CalcFunction(){
        this.function = СheckErrors() * errork + this.layer * layerk;
    }

    public int СheckErrors(){
        int counter = 0;
        int result = 0;
        for (int[] ints : numbers) {
            for (int anInt : ints) {
                counter++;
                if (anInt != counter)
                    result++;
            }
        }

        if(numbers[2][2] == 0)
            result--;

        return result;
    }

    public int[][] GetNumbers(){
        return numbers;
    }

    public int CountChildren(){
        return children.size();
    }

    /**Проверка на "пройденные" ходы у родителей и потомков, возвращает массив из 4 boolean */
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
            if(tempCords.getSecond() == -1){
                possibilities[2] = false;
            }
        }

        return possibilities;
    }

    /**Смена положения цифр в схеме для создания потомков */
    public void ChangeNumbers(boolean[] input){
        Pair info = ReturnPosition();

        if(input[0]){
            numbers[info.getFirst()][info.getSecond()] = numbers[info.getFirst() - 1][info.getSecond()];
            numbers[info.getFirst() - 1][info.getSecond()] = 0;
            return;
        }
        if(input[1]){
            numbers[info.getFirst()][info.getSecond()] = numbers[info.getFirst() + 1][info.getSecond()];
            numbers[info.getFirst() + 1][info.getSecond()] = 0;
            return;
        }
        if(input[2]){
            numbers[info.getFirst()][info.getSecond()] = numbers[info.getFirst()][info.getSecond() - 1];
            numbers[info.getFirst()][info.getSecond() - 1] = 0;
            return;
        }
        if(input[3]){
            numbers[info.getFirst()][info.getSecond()] = numbers[info.getFirst()][info.getSecond() + 1];
            numbers[info.getFirst()][info.getSecond() + 1] = 0;
            return;
        }
        throw new RuntimeException();
    }

    public String PrintNumbers(){
        String result = "";

        for (int[] row : numbers) {
            for(int number : row){
                result += number;
            }
            result += "\n";
        }

        return result;
    }

    public static void Flush(){
        estimate = new ArrayList<>();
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