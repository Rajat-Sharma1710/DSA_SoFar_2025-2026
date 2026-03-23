package com.bitManipulation;

public class powerOf4 {
    public static void main(String[] args) {
        char[][] grid = {{'X','Y','X','Y','.','Y'},{'Y','.','.','X','.','X'},{'X','.','.','.','.','X'}};
        int ans = numberOfSubmatrices(grid);
        System.out.println(ans);
    }

    public static int numberOfSubmatrices(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Pair[][] cntPair = new Pair[n][m];
        if(grid[0][0] == 'X'){
            cntPair[0][0] = new Pair(1, 0);
        } else if(grid[0][0] == 'Y'){
            cntPair[0][0] = new Pair(0, 1);
        } else {
            cntPair[0][0] = new Pair(0, 0);
        }

        int ans = 0;
        for(int j = 1; j < m; j++){
            int prevX = cntPair[0][j - 1].x;
            int prevY = cntPair[0][j - 1].y;
            if(grid[0][j] == 'X'){
                cntPair[0][j] = new Pair(prevX + 1, prevY);
            } else if(grid[0][j] == 'Y'){
                cntPair[0][j] = new Pair(prevX, prevY + 1);
            } else {
                cntPair[0][j] = new Pair(prevX, prevY);
            }

            if(cntPair[0][j].x > 0 && (cntPair[0][j].x == cntPair[0][j].y)) ans++;
        }



        for(int i = 1; i < n; i++){
            int prevX = cntPair[i - 1][0].x;
            int prevY = cntPair[i - 1][0].y;
            if(grid[i][0] == 'X'){
                cntPair[i][0] = new Pair(prevX + 1, prevY);
            } else if(grid[i][0] == 'Y'){
                cntPair[i][0] = new Pair(prevX, prevY + 1);
            } else {
                cntPair[i][0] = new Pair(prevX, prevY);
            }

            if(cntPair[i][0].x > 0 && (cntPair[i][0].x == cntPair[i][0].y)) ans++;
        }

        for(int i = 1; i < n; i++){
            for(int j = 1; j < m; j++){
                int prevXUpper = cntPair[i - 1][j].x;
                int prevYUpper = cntPair[i - 1][j].y;

                int prevXLeft = cntPair[i][j - 1].x;
                int prevYLeft = cntPair[i][j - 1].y;
                if(grid[i][j] == 'X'){
                    cntPair[i][j] = new Pair(prevXUpper + prevXLeft + 1, prevYLeft + prevYUpper);
                } else if(grid[i][j] == 'Y'){
                    cntPair[i][j] = new Pair(prevXUpper + prevXLeft, prevYUpper + prevYLeft + 1);
                } else {
                    cntPair[i][j] = new Pair(prevXUpper + prevXLeft, prevYUpper + prevYLeft);
                }
                cntPair[i][j].x -= cntPair[i-1][j-1].x;
                cntPair[i][j].y -= cntPair[i-1][j-1].y;
                if(cntPair[i][j].x > 0 && (cntPair[i][j].x == cntPair[i][j].y)) ans++;
            }
        }

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                Pair p = cntPair[i][j];
                if(p!= null)
                    System.out.print(p.x + "," + p.y + " ");
                else
                    System.out.print("null");
            }
            System.out.println();
        }

        return ans;
    }
}

class Pair{
    int x, y;
    Pair(int x, int y){
        this.x = x;
        this.y = y;
    }
}