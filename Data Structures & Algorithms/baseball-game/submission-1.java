class Solution {
    public int calPoints(String[] operations) {
        List<Integer> list = new ArrayList<>();
        for (String op : operations) {
            int n = list.size();
            if (op.equals("+")) {
                list.add(list.get(n - 1) + list.get(n - 2));
            } else if (op.equals("D")) {
                list.add(list.get(n - 1) * 2);
            } else if (op.equals("C")) {
                list.remove(n - 1); 
            } else {
                list.add(Integer.parseInt(op));
            }
        }
        int sum = 0;
        for (int e : list) sum += e;
        return sum;
    }
}