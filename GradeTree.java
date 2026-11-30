class GradeTree {
    private LetterGradeNode root;

    // Insert a new node into the BST
    public void insert(double threshold, String grade) {
        root = insertRec(root, threshold, grade);
    }

    private LetterGradeNode insertRec(LetterGradeNode root, double threshold, String grade) {
        if (root == null) {
            root = new LetterGradeNode(threshold, grade);
            return root;
        }

        if (threshold < root.threshold) {
            root.left = insertRec(root.left, threshold, grade);
        } else if (threshold > root.threshold) {
            root.right = insertRec(root.right, threshold, grade);
        }
        return root;
    }

    // Find the letter grade for the highest threshold that is <= finalNumberGrade
    // (a "floor" search). Works for any insertion order.
    public String getLetterGrade(double finalNumberGrade) {
        return getLetterGradeRec(root, finalNumberGrade, "F"); // "F" is the default grade
    }

    private String getLetterGradeRec(LetterGradeNode root, double finalNumberGrade, String bestSoFar) {
        if (root == null) {
            return bestSoFar;
        }

        if (finalNumberGrade >= root.threshold) {
            // This threshold is met, but a higher one in the right subtree might be too
            return getLetterGradeRec(root.right, finalNumberGrade, root.grade);
        }

        // This threshold is too high, so check the lower thresholds in the left subtree
        return getLetterGradeRec(root.left, finalNumberGrade, bestSoFar);
    }
}
