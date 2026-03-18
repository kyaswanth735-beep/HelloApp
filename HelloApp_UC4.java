/**@auther yaswanth
 * @version 3.0
 */
public class HelloApp_UC4{
    public static void main(String[] args){
        StringBuilder name =new StringBuilder();
        for (int i=0;i<args.length;i++){
            name.append(args[i]);
            if(i<args.length-1){
                name.append(", ");
            }
        }
        System.out.println(name.toString());
        
    }
}