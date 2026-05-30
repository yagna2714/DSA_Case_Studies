import java.util.*;

class Patient {
    int patientId, age, height;
    String name, disease;
    Patient left, right;

    Patient(int patientId, String name, int age, String disease) {
        this.patientId = patientId;
        this.name      = name;
        this.age       = age;
        this.disease   = disease;
        height         = 1;
    }
}

class AVLTree {

    int height(Patient node) {
        return (node == null) ? 0 : node.height;
    }

    int getBalance(Patient node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }

    Patient rightRotate(Patient y) {
        Patient x  = y.left;
        Patient T2 = x.right;
        x.right = y;  y.left  = T2;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        return x;
    }

    Patient leftRotate(Patient x) {
        Patient y  = x.right;
        Patient T2 = y.left;
        y.left  = x;  x.right = T2;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        return y;
    }

    Patient insert(Patient node, int id, String name, int age, String disease) {
        if (node == null) return new Patient(id, name, age, disease);
        if (id < node.patientId)
            node.left  = insert(node.left,  id, name, age, disease);
        else if (id > node.patientId)
            node.right = insert(node.right, id, name, age, disease);
        else return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);

        if (balance > 1  && id < node.left.patientId)   return rightRotate(node);
    
        if (balance < -1 && id > node.right.patientId)  return leftRotate(node);
      
        if (balance > 1  && id > node.left.patientId)   { node.left  = leftRotate(node.left);   return rightRotate(node); }
       
        if (balance < -1 && id < node.right.patientId)  { node.right = rightRotate(node.right); return leftRotate(node);  }
        return node;
    }

    Patient minValueNode(Patient node) {
        Patient current = node;
        while (current.left != null) current = current.left;
        return current;
    }

    Patient delete(Patient root, int id) {
        if (root == null) return root;
        if (id < root.patientId)       root.left  = delete(root.left,  id);
        else if (id > root.patientId)  root.right = delete(root.right, id);
        else {
            if (root.left == null || root.right == null) {
                root = (root.left != null) ? root.left : root.right;
            } else {
                Patient s = minValueNode(root.right);
                root.patientId = s.patientId; root.name = s.name;
                root.age = s.age; root.disease = s.disease;
                root.right = delete(root.right, s.patientId);
            }
        }
        if (root == null) return root;
        root.height = 1 + Math.max(height(root.left), height(root.right));
        int balance = getBalance(root);
        if (balance > 1  && getBalance(root.left)  >= 0) return rightRotate(root);
        if (balance > 1  && getBalance(root.left)  <  0) { root.left  = leftRotate(root.left);   return rightRotate(root); }
        if (balance < -1 && getBalance(root.right) <= 0) return leftRotate(root);
        if (balance < -1 && getBalance(root.right) >  0) { root.right = rightRotate(root.right); return leftRotate(root);  }
        return root;
    }

    void inorder(Patient root) {
        if (root != null) {
            inorder(root.left);
            System.out.printf("ID: %-5d Name: %-12s Age: %-4d Disease: %s%n",
                              root.patientId, root.name, root.age, root.disease);
            inorder(root.right);
        }
    }

    Patient search(Patient root, int id) {
        if (root == null || root.patientId == id) return root;
        return (id < root.patientId) ? search(root.left, id) : search(root.right, id);
    }
}

public class HospitalAVL {
    public static void main(String[] args) {
        AVLTree tree = new AVLTree();
        Patient root  = null;

        root = tree.insert(root, 105, "Rahul",  25, "Fever");
        root = tree.insert(root, 102, "Anjali", 30, "Diabetes");
        root = tree.insert(root, 110, "Kiran",  40, "Asthma");
        root = tree.insert(root, 101, "Sneha",  35, "Covid");
        root = tree.insert(root, 108, "Ravi",   50, "BP");
        root = tree.insert(root, 103, "Meera",  28, "Typhoid");
        root = tree.insert(root, 107, "Arjun",  45, "Fracture");

        System.out.println("Patient Records in Sorted Order:");
        tree.inorder(root);

        System.out.println("\nSearching Patient ID 108:");
        Patient result = tree.search(root, 108);
        if (result != null)
            System.out.println("Patient Found: " + result.name + " | Disease: " + result.disease);
        else
            System.out.println("Patient Not Found");

        System.out.println("\nDeleting Patient ID 102 (Discharged)...");
        root = tree.delete(root, 102);

        System.out.println("\nUpdated Patient Records after Deletion:");
        tree.inorder(root);
    }
}
