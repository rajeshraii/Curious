// String game
public class StringSearchArray{
    public static int search(String[] names, String target) {
        if(target==""){
            System.out.println("Target cant be empty");
            return 0;
        }
        for (int i = 0; i < names.length; i++) {
            if (names[i].equals(target)) {
                System.out.println("Found at index:"+ i);
                break;
            }
            else {
                System.out.println("Not Found");
                break;
            }
        }
        return 0;
    }
    public static void newsearch(String[] names){
        if (names.length == 0){
            System.out.println("array is empty");
        }
        for(int i=0;i<names.length;i++){
            for(int j=0;j<names[i].length();j++){
                System.out.println(names[i].charAt(j));
            }
        }
    }

    public static void main(String[] args) {
        String[] names = {"Claude", "ChatGPT", "Grok", "Kimi AI", "Perplexity", "Gemini"};
        String target = "";
        //search(names,target);
        //newsearch(names);
    }
}

//25-08-2026
//Today I learnt hoe String works: in that
//1.How to decalre the String.
// 2. How to fetch each character in a String also many String in an array.
//3.How to call the method.
//4.how for loops works for a String.
//5.Difference between the arrayname.length and arrayname[index].length().
//6. How equals used to check the wether the String is equal or not.