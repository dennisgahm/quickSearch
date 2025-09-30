import java.util.ArrayList;
import java.util.Random;

public class Runner
{
    //if we have a list of numbers, how do we sort them
    // we have 0 3 2 5 9 1
    // and we have to move each number the least number of times
    public static void main(String[] args)
    {
	//creates a nums array of random ints
	boolean[] boolArray = new boolean[10];
	int[] nums = new int[10];
	Random rand = new Random();

	int count = 0;
	while (count != 10) {
	    int num = rand.nextInt(10);
	    if (boolArray[num] == false) {
		boolArray[num] = true;
		nums[count] = num;
		count++;
	    }
	}

	//print all the ints on new line
	for (int i = 0; i < 10; i++)
	    {
		System.out.println("" + nums[i]);
	    }

	//start AI sorting

	//choose a number to move
	  //do this by evaluating the f=g+h
	  //the g is the number of moves made to get here
	  //the h is the number of moves to get to the correct location
	
	//then move left or right

	ArrayList<int[]> arrList = new ArrayList<int[]>(); //this is the search path (g)
	arr.add(nums);

	//loop is the search
	//end the loop when last element/array is sorted
	while (isSorted(arr.get(arr.size() - 1)))
	    {
		int g = arr.size();
		//get h values for neighbors
		//then choose neighbor
		//for all numbers
		//check
		int[] curNums = arr.get(arr.size()-1);

		//gets hValues for all int in the array
		//remember hValue of 0 should be ignored
		int[] hValues = new int[10];
		//i is the number in focus
		//purpose of this loop is to calculate all the hValues for each int or index
		for (int i = 0; i < 10; i++)
		    {
			int curI = -1;
			for (int i2 = 0; i2 < 10; i2++)
			    {
				if (curNums[i2] == i) {
				    curI = i2;
				}
			    }
			
			hValues[i] = Math.abs(curI - i);
		    }

		//calculates the minHValue that we will choose for expansion
		int minHValue = -1;
		int minHValueI = -1;
		for (int i = 0; i < 10; i++)
		    {
			int hValue = hValues[i];
			if (hValue == 0)
			    continue;
			if (minHValue > hValues[i]) {
			    minHValue = hValues[i];
			    minHValueI = i;
			    break;
			}
		    }
		//if there is no minHValue this means that the problem is solved
		if (minHValueI == -1)
		    break;

		//swap left or swap right
		//procedure:
		
	    }
    }

    public boolean isSorted(int[] values)
    {
	for (int i = 0; i < 10; i++)
	    {
		if (values[i] != i)
		    return false;
	    }
	return true;
    }
}
