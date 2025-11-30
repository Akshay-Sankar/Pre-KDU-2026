package Java_Concert_Ticket_System;


import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.Buffer;
import java.util.*;

public class PopularMerchandise
{
    public static void main(String[] args)
    {
        try
        {
            BufferedReader br = new BufferedReader(new FileReader("D:\\Kickdrum\\KDU Related\\Pre KDU\\pre-kdu-training\\Java_Concert_Ticket_System\\items.csv"));

            Map<String, Integer> itemCount = new HashMap<>();
            PriorityQueue<String> minHeap = new PriorityQueue<>(
                    Comparator.comparingInt(itemCount::get)
            );
            String line;

            while((line = br.readLine()) != null)
            {
                String[] items = line.split(",");

                for(String item: items)
                {
                    itemCount.put(item, itemCount.getOrDefault(item, 0) + 1);
                }

                for (String key : itemCount.keySet())
                {
                    minHeap.offer(key);

                    if (minHeap.size() > 3)
                        minHeap.poll();
                }


                while (!minHeap.isEmpty())
                {
                    String key = minHeap.poll();
                    System.out.println(key + " -> " + itemCount.get(key));
                }
            }



        }
        catch (IOException e)
        {
            System.out.println(e.getMessage());
        }

    }
}
