class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str.length()).append("#").append(str);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> strList = new ArrayList<>();

        for (int i = 0; i < str.length();) {
            // 1. get the first #
            int index = str.indexOf("#", i);

            // 2. get the length
            int length = Integer.parseInt(str.substring(i, index));

            // 3. get start and the end
            int start = index + 1;
            int end = start + length;

            // 4. add
            String piece = str.substring(start, end);
            strList.add(piece);

            i = end;
        }

        
        return strList;
    }
}
