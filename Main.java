public class Main {
    public static void main(String[] args) {
        // Create an array that can store Graduate objects
        Graduate[] grads = new Graduate[3];

        // Populate the array with Graduate instances
        grads[0] = new Graduate("Alice", "123-456-7890", "alice@example.com", "Acme Corp", "Engineer", 2020, "@alice");
        grads[1] = new Graduate("Bob", "234-567-8901", "bob@example.com", "Beta LLC", "Analyst", 2019, "@bob");
        grads[2] = new Graduate("Cara", "345-678-9012", "cara@example.com", "Gamma Inc", "Manager", 2018, "@cara");

        // Print each graduate (requires Graduate.toString for readable output)
        for (Graduate g : grads) {
            System.out.println(g);
        }
    }
}