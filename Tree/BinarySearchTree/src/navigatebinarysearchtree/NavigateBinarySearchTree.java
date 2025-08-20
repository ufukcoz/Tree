
package navigatebinarysearchtree;


public class NavigateBinarySearchTree {

  
    public static void main(String[] args) {
        
        TreeYapisi b=new TreeYapisi();
        
        b.root=b.insert(b.root, 10);
          b.root=b.insert(b.root, 8);
          b.root=b.insert(b.root, 15);
            b.root=b.insert(b.root, 5);
          b.root=b.insert(b.root, 12);
          b.root=b.insert(b.root, 20);
           b.root=b.insert(b.root, 9);
         
        System.out.print ("preOrder : ");
        b.preOrder(b.root);
        
        System.out.println();
        
        System.out.print ("inOrder : ");
        b.inOrder(b.root);
        
        System.out.println();
        
        System.out.print ("postOrder : ");
        b.postOrder(b.root);
        
        System.out.println("yukseklik : "+b.height(b.root));
        System.out.println("eleman sayisi : "+b.size(b.root));
        
     
        b.root=b.delete(b.root, 10);
        b.root=b.delete(b.root, 20);
        b.inOrder(b.root);
    }
    
}
