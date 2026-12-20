class Solution {
    public String simplifyPath(String path) {
        Stack<String> st = new Stack<>();

        for (String part : path.split("/")) {
            if (part.equals("..")) {
                if (!st.isEmpty()) st.pop();
            } else if (!part.isEmpty() && !part.equals(".")) {
                st.push(part);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (String dir : st) {    
            sb.append("/").append(dir);
        }
        return sb.length() == 0 ? "/" : sb.toString();
    }
}