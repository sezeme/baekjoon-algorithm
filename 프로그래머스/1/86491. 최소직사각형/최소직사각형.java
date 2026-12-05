class Solution {
    public int solution(int[][] sizes) {
        int answer = 0;
        // 더 큰걸 앞으로 빼기.
        for(int[] size : sizes) {
            if(size[0] < size[1]) {
                int tmp = size[0];
                size[0] = size[1];
                size[1] = tmp;
            }
        }
        
        
        // [0]끼리 비교해서 최댓값
        // [1]끼리 비교해서 최댓값 구하기
        int width = 0;
        int height = 0;
        for(int[] size : sizes) {
            width = Math.max(width, size[0]);
            height = Math.max(height, size[1]);
        }
        
        
        return width * height;
    }
}