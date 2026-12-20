class Solution {
    public String encode(List<String> strs) {
        StringBuilder s = new StringBuilder();
        for (String sr : strs) {
            s.append(sr.length());
            s.append('#');
            s.append(sr);
        }
        return s.toString();
    }

    public List<String> decode(String str) {
        List<String> s = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '#') {
                j++;
            }
            int l = Integer.parseInt(str.substring(i, j));
            int start = j + 1;
            s.add(str.substring(start, start + l));
             i = l + start;
        }
        return s;
    }
}

