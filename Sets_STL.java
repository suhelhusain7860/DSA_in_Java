
import java.util.HashMap;

public class Sets_STL {
    public static void main(String[] args) {
      // TreeSet<Integer> set = new TreeSet<>(); // Balanced BST
    //   HashSet<Integer> set = new HashSet<>();
    //   set.add(77); set.add(65); set.add(2); set.add(2);
    //   set.add(11); set.add(45); set.add(5); set.add(77);
    //   System.out.println(set.size());
    //   System.out.println(set);
    //   System.out.println((set.contains(21)+" "+set.contains(18)));
    //   set.remove(21);
    //   System.out.println((set.contains(21)));
    //   System.out.println(set.size());
    

    // HashMap<String,Integer> map = new HashMap<>();
    // map.put("Raghav", 25); map.put("Abhinav Sir", 35); //add
    // map.put("Vivek", 17); map.put("Deepika",19);
    // for(String key: map.keySet()){
    //     System.out.print(key+" "+map.get(key));
    // }
    // System.out.println(map+" "+map.size());
    // System.out.println(map.containsKey("Vivek"));
    // System.out.println(map.remove("vivek"));
    // System.out.println(map+" "+map.size());
    // System.out.println(map+" "+map.size());
    // map.put("Deepika",23);
    // System.out.println(map+" "+ map.size());
    // System.out.println(map.containsKey("Vivek"));





public boolean isSubset(int a [], int b[]){
    //a[] = [11,1,13,21,3,7,3],
    //b[] = [11,3,7,1,7]
    //no
    HashMap<Integer,Integer>aMap = new HashMap<>();
    for(int ele:a){
        if(aMap.containsKey(ele)){
            int fre = aMao.get(ele);
            aMao.put(ele, Freq+1);

        }
        else aMap.put(ele,1);
    }
    else aMap.put(ele,1);
}
HashMap<Interger, Integer>bMap = new HashMap<>();
for(int ele:b){
    int Freq = bMap.get(ele);
    bMap.put(ele,Freq+1);
}
else bMap.put(ele,1);
for(intele:bMao, keySet()){
    int freq = bMap.get(ele);
    int aFreq = aMap.get(ele);
    if(aFreq<Freq) return false;



}
return true;
       

    }
    
}
