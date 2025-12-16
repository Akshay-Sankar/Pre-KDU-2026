import java.util.Objects;

public class Ticket
{
    private String type;
    private String section;
    private int price;

    Ticket()
    {

    }

    Ticket(String t, String s, int p)
    {
        this.type = t;
        this.section = s;
        this.price = p;
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (!(obj instanceof Ticket other)) return false;

        return type == other.type &&
                Objects.equals(section, other.section) && Objects.equals(price, other.price);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(type, price, section);
    }

    public String getType() { return type; }

    public void setType(String type) { this.type = type; }

    public String getSection() { return section; }

    public void setSection(String section) { this.section = section; }

    public int getPrice() { return price; }

    public void setPrice(int price) { this.price = price; }


}
