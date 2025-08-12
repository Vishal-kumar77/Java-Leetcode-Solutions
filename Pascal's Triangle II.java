// Problem : Given an integer rowIndex, return the rowIndexth (0-indexed) row of the Pascal's triangle.

// In Pascal's triangle, each number is the sum of the two numbers directly above it

class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> list=new ArrayList<>();
        long i=rowIndex;
        long icj=1;
        for(int j=0;j<=i;j++){
            list.add((int)icj);
            long icjp1=icj*(i-j)/(j+1);
            icj=icjp1;
        }
        return list;
    }
}