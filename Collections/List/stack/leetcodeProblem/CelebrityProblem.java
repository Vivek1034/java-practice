import java.util.Stack;

class CelebrityProblem {
    // Function to find the celebrity
    public int celebrity(int M[][], int n) {
        Stack<Integer> st = new Stack<>();

        // Step 1: Push all people to the stack
        for (int i = 0; i < n; i++) {
            st.push(i);
        }

        // Step 2: Eliminate non-celebrities
        while (st.size() > 1) {
            int a = st.pop();
            int b = st.pop();

            if (M[a][b] == 1) {
                // a knows b => a is not celebrity
                st.push(b);
            } else {
                // a doesn't know b => b is not celebrity
                st.push(a);
            }
        }

        // Step 3: Check the potential celebrity
        if (st.isEmpty()) return -1;

        int candidate = st.pop();

        // Row check: candidate should not know anyone
        for (int j = 0; j < n; j++) {
            if (M[candidate][j] == 1) {
                return -1;
            }
        }

        // Column check: everyone should know candidate
        for (int i = 0; i < n; i++) {
            if (i != candidate && M[i][candidate] == 0) {
                return -1;
            }
        }

        return candidate;
    }

    // Main method for testing
    public static void main(String[] args) {
        CelebrityProblem sol = new CelebrityProblem();

        int[][] M = {
            {0, 1, 1},
            {0, 0, 1},
            {0, 0, 0}
        };
        int n = 3;

        int result = sol.celebrity(M, n);
        if (result == -1) {
            System.out.println("No celebrity found.");
        } else {
            System.out.println("Celebrity is person: " + result);
        }
    }
}
