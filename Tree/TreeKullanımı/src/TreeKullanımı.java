
package treekullanımı;

public class TreeKullanımı {

    public static void main(String[] args) {
        
        Tree b=new Tree();
        b.root=b.insert(b.root, 10);
          b.root=b.insert(b.root, 15);
          b.root=b.insert(b.root, 8);
            b.root=b.insert(b.root, 12);
          b.root=b.insert(b.root, 20);
          b.root=b.insert(b.root, 4);
          
          System.out.println("rootun datasi : " +b.root.data);
          System.out.println("rootun sagindaki datasi : "+b.root.right.data);
          System.out.println("rootun solunun solunun datasi : "+b.root.left.left.data);
        
        
        
        
    }
    
}
