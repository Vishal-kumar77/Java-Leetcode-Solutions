// Problem : Given an integer numRows, return the first numRows of Pascal's triangle.

// In Pascal's triangle, each number is the sum of the two numbers directly above it 


class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> listOfList=new ArrayList<>();

        for(int i=0;i<numRows;i++){
            List<Integer> innerlist=new ArrayList<>();
            int icj=1;
            for(int j=0;j<=i;j++){
                innerlist.add(icj);
                int icjp1=icj*(i-j)/(j+1);
                icj=icjp1;
            }
            listOfList.add(innerlist);
        }
        return listOfList;
    }
}