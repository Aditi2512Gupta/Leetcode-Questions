class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;

        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                if (idx == s.length() || s.charAt(idx) != word.charAt(i))
                    return false;
                idx++;
            }

            if (idx == s.length())
                return true;
        }

        return false;

    }
}

// class Solution {
//     public boolean isPrefixString(String s, String[] words) {
//         StringBuilder sb = new StringBuilder();

//         for (String word : words) {
//             sb.append(word);

//             if (sb.toString().equals(s))
//                 return true;

//             if (sb.length() > s.length())
//                 return false;
//         }

//         return false;
//     }
// }
