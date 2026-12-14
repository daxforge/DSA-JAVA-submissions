class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        List<Integer> result = new ArrayList<>();
        int startingRow = 0;
        int endingRow = m-1;
        int startingCol = 0;
        int endingCol = n-1;

        while(startingRow<=endingRow && startingCol<=endingCol){
            //row wise left to right -> startingRow print krni h, from startingcol to endingcol
            for(int col = startingCol; col<=endingCol; col++){
                result.add(matrix[startingRow][col]);
            }
                startingRow++;
            
            //col wise top to bottom -> endingCol print krna h,from starting row to ending row
            for(int row=startingRow; row<=endingRow; row++){
                result.add(matrix[row][endingCol]);
            } 
            endingCol--;
        
            //rowwise right to left ->endingRow print krni h,from endingcol to startingRow
            if(startingRow <= endingRow){
                for(int col=endingCol; col>=startingCol; col--){
                    result.add(matrix[endingRow][col]);
                }
                endingRow--;
            }
            
            //col wise bottom to top -> startingCol print krna h,from endingRow To startingRow
            //valid startingCol Present h ya nahi
            if(startingCol <= endingCol){
                for(int row=endingRow; row>=startingRow; row--){
                    result.add(matrix[row][startingCol]);
                }
                startingCol++;
            }
        }
        return result;
    }
}