class Solution {
    public int[] solution(int n, String[] words) {
        int[] answer = new int[2];

        int a = -1;
        int b = -1;
        
        for(int i=1; i<words.length; i++) {
            boolean f = false;
            String prev = words[i -1];
            String now = words[i];
            
            String[] prev_arr = prev.split("");
            String[] now_arr = now.split("");
            if(!prev_arr[prev.length() -1].equals(now_arr[0])) {
                System.out.println(prev + " " + now);
                a = i / n;
                b = i % n;
                break;
            } else {
                for(int j=0; j<=i; j++) {
                if(i == j) continue;
                if(words[i].equals(words[j])) {
                    System.out.println(prev + " " + now);
                    a = i / n;
                    b = i % n;
                    f = true;
                    break;
                    }
                }
                if(f) break;
            }
        }
        if(a == -1 && b == -1) {
            answer[0] = answer[1] = 0;
        } else {
            answer[0] = b + 1;
            answer[1] = a + 1;
        }
        return answer;
    }
}