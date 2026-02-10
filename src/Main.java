String name;
//    Definieer hier de variabelen
int age;
String email;
String address;
String phone;
Double height;
Double weight;

void main(String[] args) {
    printMenu();
    setName();

//        Roep hier de andere methodes aan
    setAge();
    setEmail();
    setAddress();
    setPhone();
    setHeight();
    setWeight();
    printProfile();
    IO.println("Afsluiten. Tot ziens!");
}

void printMenu() {
    IO.println("======================================");
    IO.println("Welkom bij de profiel app");
    IO.println("Deze app zal het volgende uitvoeren:");
    IO.println(" 1  - Vul naam in");
//        Vul hier het menu aan
    IO.println(" 2  - Vul leeftijd in");
    IO.println(" 3  - Vul emailadres in");
    IO.println(" 4  - Vul adres in");
    IO.println(" 5  - Vul telefoonnummer in");
    IO.println(" 6  - Vul lengte in");
    IO.println(" 7  - Vul gewicht in");
}

void printProfile() {
    IO.println();
    IO.println("----- PROFIEL -----");
    IO.println("Naam: " + name);
//        Print hier de andere variabelen
    IO.println("Leeftijd: " + age);
    IO.println("Emailadres: " + email);
    IO.println("Adres: " + address);
    IO.println("Telefoonnummer: " + phone);
    IO.println("Lengte: " + height);
    IO.println("Gewicht: " + weight);

//        Roep de calculateBMI() methode aan.
    calculateBMI();
    IO.println("-------------------");
}

void calculateBMI() {
    double BMI = weight / ((height / 100) * (height / 100));
    IO.println("Je BMI is " + BMI);
}

void setName() {
    IO.print("Voer je volledige naam in: ");
    String input = IO.readln().trim();
    name = input;
    IO.println("Naam opgeslagen: " + name);
}

//        Schrijf hier de andere methodes
void setAge() {
    IO.print("Voer je leeftijd in: ");
    int input = Integer.parseInt(IO.readln());
    age = input;
    IO.println("Leeftijd opgeslagen: " + age);
}

void setEmail() {
    IO.print("Voer je emailadres in: ");
    String input = IO.readln().trim();
    email = input;
    IO.println("Emailadres opgeslagen: " + email);
}

void setAddress() {
    IO.print("Voer je volledige adres in: ");
    String input = IO.readln().trim();
    address = input;
    IO.println("Adres opgeslagen: " + address);
}

void setPhone() {
    IO.print("Voer je telefoonnummer in: ");
    String input = IO.readln().trim();
    phone = input;
    IO.println("Telefoonnummer opgeslagen: " + phone);
}

void setHeight() {
    IO.print("Voer je lengte in centimeters: ");
    double input = Double.parseDouble(IO.readln());
    height = input;
    IO.println("Lengte opgeslagen: " + height + " cm");
}

void setWeight() {
    IO.print("Voer je gewicht in kg: ");
    double input = Double.parseDouble(IO.readln());
    weight = input;
    IO.println("Gewicht opgeslagen: " + weight + " kg");
}