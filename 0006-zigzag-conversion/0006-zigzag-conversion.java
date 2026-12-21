class Solution {
    public String convert(String s, int numRows) {

        if (numRows == 1)
            return s;

        StringBuilder[] rows = new StringBuilder[numRows];

        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int row = 0;
        boolean down = false;

        for (char ch : s.toCharArray()) {

            rows[row].append(ch);

            if (row == 0 || row == numRows - 1) {
                down = !down;
            }

            if (down == true) {
                row++;
            } else {
                row--;
            }
        }

        StringBuilder ans = new StringBuilder();

        for (StringBuilder r : rows) {
            ans.append(r);
        }

        return ans.toString();
    }
}