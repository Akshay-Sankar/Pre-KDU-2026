import java.util.*;

public class TicketComparer
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Ticket ticketOne = new Ticket("VIP", "A", 500);
        Ticket ticketTwo = new Ticket("VIP", "A", 500);

        Set<Ticket> tickets = new HashSet<>();

        tickets.add(ticketOne);
        tickets.add(ticketTwo);

        System.out.println(tickets);

        /*
        Set<Ticket> uniqueTickets = new HashSet<>();

        for(Ticket t: tickets)
        {
            if(uniqueTickets.isEmpty())
            {
                uniqueTickets.add(t);
            }
            else
            {
                boolean check = true;
                for(Ticket u: uniqueTickets)
                {
                    // if(t.equals(u))
                    if(t.getPrice() == u.getPrice() && t.getType().equals(u.getType()) && t.getSection().equals(u.getSection()))
                        check = false;
                }

                if(check)
                    uniqueTickets.add(t);
            }
        }

        System.out.println(uniqueTickets);
        */
    }
}
