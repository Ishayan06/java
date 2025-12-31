public class first {

    static class SalesPerson {
        private int id;
        private String name;

        public SalesPerson(int id, String name) {
            this.id = id;
            this.name = name;}

        public int getId() {
            return id;
     }

     public void display() {
            System.out.println("Sales Person ID: " + id);
            System.out.println("Name: " + name);
        }
    }

    static class Sale {
        private int dayofmonth;
        private double amountofsale;
        private int s_id;

        public Sale(int dayofmonth, double amountofsale, int s_id) {
            this.dayofmonth = dayofmonth;
            this.amountofsale = amountofsale;
            this.s_id = s_id;
        }

        public int gets_id() {
            return s_id;
        }

        public void display() {
            System.out.println("Day of Month: " + dayofmonth);
            System.out.println("Amount of Sale: $" + amountofsale);
            System.out.println("Sales Person ID: " + s_id);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        SalesPerson[] persons = new SalesPerson[5];
        persons[0] = new SalesPerson(1, "harry");
        persons[1] = new SalesPerson(2, "sumit");
        persons[2] = new SalesPerson(3, "suman");
        persons[3] = new SalesPerson(4, "ishayan");
        persons[4] = new SalesPerson(5, "rupam");

        for (int i = 0; i < 5; i++) {
            persons[i].display();
            System.out.println();
            if (i == 4) {
                break;
            }
            Sale[] transactions = new Sale[]{new Sale(10, 1000, 1), new Sale(15, 2000, 6), new Sale(20, 3000, 3)};

            boolean isValid = false;

            for (Sale transaction : transactions) {
                isValid = false;

                for (SalesPerson person : persons) {
                    if (transaction.gets_id() == person.getId()) {
                        isValid = true;
                        break;
                    }
                }

                if (isValid) {
                    transaction.display();
                } else {
                    System.out.print("\nError - Invalid ");
                    transaction.display();
                    System.out.print("\nTransaction not processed.");
                }
            }
        }
    }
}
