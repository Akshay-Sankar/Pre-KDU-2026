package Java_Concert_Ticket_System;

import java.util.*;

public class TicketCategories
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 10 categories: ");

        List<String> categories = new ArrayList<>();
        HashSet<String> uniqueCategories = new HashSet<>();
        Map<String, Integer> categoryCount = new HashMap<>();

        String categoryList = sc.nextLine();

        String[] categoryArray = categoryList.split(",");

        for(int i = 0; i < 10; i++)
        {
            String category = categoryArray[i].strip();
            categories.add(category);
            uniqueCategories.add(category);
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
        }

        System.out.println("ArrayList: " + categories);
        System.out.println("HashSet: " + uniqueCategories);
        System.out.println("HashMap: " + categoryCount);
    }
}
