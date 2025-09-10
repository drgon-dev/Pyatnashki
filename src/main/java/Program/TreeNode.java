package Program;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TreeNode implements Comparable<TreeNode> {
    TreeNode parent;
    ArrayList<TreeNode> children;
    int[][] numbers;
    int layer;
    int function;
    static List<TreeNode> estimate = new ArrayList<TreeNode>();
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
    }
    void AddChild(TreeNode child){
        this.children.add(child);
        child.parent = this;
        child.layer = this.layer + 1;
    }
//    void SetParent(TreeNode parent){
//        this.parent = parent;
//        parent.AddChild(this);
//    }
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