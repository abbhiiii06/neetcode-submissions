class Solution {
    public boolean isAnagram(String s, String t) {
        boolean a=false;
        char f[]=s.toCharArray();
        Arrays.sort(f);
        char c[]=t.toCharArray();
        Arrays.sort(c);
        String d=new String(c);
        String b=new String(f);
        if(d.equals(b)){
            a=true;
        }
        return a;

    }
}
