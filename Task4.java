//Assignment Task (must Submit)
// Complete the rangeSum method
public class Task4 {

    //===================================TASK#4======================
    // This method takes only three parameters
    // first one is the root of the given tree
    // second one the low range and third one is high range
    // You can use extra helper private static methods as per need
    public static Integer rangeSum( BSTNode root, Integer low, Integer high ){
        return rangeSumHelper(root, low, high, 0);
    }

    private static Integer rangeSumHelper(BSTNode root, Integer low, Integer high, Integer sum) {
        if (root == null) {
            return sum;
        }

        if (root.elem >= low && root.elem <= high) {
            sum += root.elem;
        }

        if (root.elem > low) {
            sum = rangeSumHelper(root.left, low, high, sum);
        }

        if (root.elem < high) {
            sum = rangeSumHelper(root.right, low, high, sum);
        }

        return sum;
        
    }
    //===============================================================


}
