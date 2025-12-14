//Before starting to work on this design the Tree in the Tester code 
// Complete the sumOfLeaves method
public class Task2 {

    //===================================TASK#2===================================
    // This method takes only 2 parameters
    // 1st one is root
    // 2nd one is an Integer
    // You'll need to find the path from the root to a node containing the Integer
    // return the path as a String
    public static String findPath(BSTNode root, Integer key) {
        return findPathHelper(root, key) == null ? "No Path Found" : findPathHelper(root, key);
    }
    
    private static String findPathHelper(BSTNode root, Integer key) {
        if (root == null) {
            return null;
        }
    
        if (root.elem.equals(key)) {
            return root.elem.toString();
        }
    
        if (key < root.elem) {
            String leftPath = findPathHelper(root.left, key);
            if (leftPath != null) {
                return root.elem + " " + leftPath;
            }
        } else {
            String rightPath = findPathHelper(root.right, key);
            if (rightPath != null) {
                return root.elem + " " + rightPath;
            }
        }
    
        return null;
    }
    
    
    
    //============================================================================

}
