package org.example;

import java.util.stream.IntStream;

public class DataAnalyzer
{
    public int maximumUsingForLoop(int[] nums)
    {
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] > max)
            {
                max = nums[i];
            }
        }
        return max;
    }
    public int minimumUsingForLoop(int[] nums)
    {
        int min = Integer.MAX_VALUE;
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] < min)
            {
                min = nums[i];
            }
        }
        return min;
    }
    public int sumUsingForLoop(int[] nums)
    {
        int sum = 0;
        for(int i = 0; i < nums.length; i++)
        {
            sum += nums[i];
        }
        return sum;
    }

    public double averageUsingForLoop(int[] nums)
    {
        int sum = 0;
        for(int i = 0; i < nums.length; i++)
        {
            sum += nums[i];
        }
        return (double)sum/nums.length;
    }

    // Using Streams
    public int maximumUsingStream(int[] nums)
    {
        return IntStream.of(nums).max().orElse(Integer.MIN_VALUE);
    }
    public int minimumUsingStream(int[] nums)
    {
        return IntStream.of(nums).min().orElse(Integer.MAX_VALUE);
    }
    public int sumUsingStream(int[] nums)
    {
        return IntStream.of(nums).sum();
    }
    public double averageUsingStream(int[] nums)
    {
        return IntStream.of(nums).average().orElse(0);
    }


}
