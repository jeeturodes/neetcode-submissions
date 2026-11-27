class Solution {

    public String encode(List<String> strs) {
        StringBuilder encodeStr= new StringBuilder(strs.size()*3);
        for(String str: strs) {
            encodeStr.append(str.length());
            encodeStr.append("#");
            encodeStr.append(str);
        }
        return encodeStr.toString();
    }

    public List<String> decode(String str) {
        List<String> decodedStr = new ArrayList<>();
        int length = 0;
        int i=0;
        int indexOfHash = 0;
        while(i<str.length()) {
            indexOfHash = str.indexOf('#', i);
            length = Integer.parseInt(str.substring(i, indexOfHash));
            decodedStr.add(str.substring(indexOfHash + 1, indexOfHash+1+length));
            i = indexOfHash+1+length;
        }
        return decodedStr;
    }
}
