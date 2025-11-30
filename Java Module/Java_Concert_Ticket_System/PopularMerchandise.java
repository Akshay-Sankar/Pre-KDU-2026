package Java_Concert_Ticket_System;


import java.io.*;
import java.nio.Buffer;
import java.util.*;

public class PopularMerchandise
{
    public static void main(String[] args)
    {
        try
        {
            InputStream is = PopularMerchandise.class.getResourceAsStream("items.csv");

            if (is == null) {
                System.out.println("File not found!");
                return;
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is));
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
