package practice07;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book("Дюна", "Френк Герберт", 1965, 520.0);
        Book b3 = new Book("Фейк", "Хтось", -5, -100.0);

        b1.printInfo();
        b2.printInfo();
        b3.printInfo();

        System.out.println("Перевірка 2 щавдання");
        Student s1 = new Student("Олег", 19, 4.8);
        Student s2 = new Student("Аня", 12, 4.2);
        Student s3 = new Student("Макс", 20, 9.5);

        s1.printStudent();
        s2.printStudent();
        s3.printStudent();

        System.out.println("Перевірка 3 завдання");
        BankAccount acc = new BankAccount("UA12345", "Іван Петренко", 1000.0);
        acc.printAccount();

        acc.deposit(500.0);
        acc.printAccount();

        boolean ok = acc.withdraw(2000.0);
        System.out.println("Зняття 2000 успішне: " + ok);
        acc.printAccount();

        System.out.println("Перевірка 4 завдання");
        Point2D p1 = new Point2D();
        Point2D p2 = new Point2D(3.0, 4.0);

        p1.printPoint();
        p2.printPoint();

        System.out.println("Відстань p2 до (0;0): " + p2.distanceToOrigin());
        System.out.println("Відстань p1 до p2: " + p1.distanceTo(3.0, 4.0));

        System.out.println("Перевірка 5 завдання");
        Product prod = new Product("Ноутбук", 25000.0, 4, "Електроніка");
        prod.printProduct();

        prod.applyDiscount(20.0);
        prod.printProduct();

        System.out.println("Перевірка 6 завдання");
        Time t = new Time(23, 59, 59);
        System.out.println("До tick: " + t.toUniversalString() + " | " + t.toStandardString());
        t.tick();
        System.out.println("Після tick: " + t.toUniversalString() + " | " + t.toStandardString());

        System.out.println("Перевірка 7 завдання");
        Rectangle rect = new Rectangle(4.0, 6.0);
        Rectangle square = new Rectangle(5.0);

        System.out.println("Прямокутник: площа = " + rect.getArea() + ", периметр = " + rect.getPerimeter() + ", квадрат? " + rect.isSquare());
        System.out.println("Квадрат: площа = " + square.getArea() + ", периметр = " + square.getPerimeter() + ", квадрат? " + square.isSquare());

        System.out.println("Перевірка 8 завдання");
        Employee emp = new Employee(101, "Андрій Коваленко", "Junior Developer", 20000.0);
        emp.printBadge();

        emp.raiseSalary(15.0);
        System.out.println("Після підвищення на 15%:");
        emp.printBadge();
        System.out.println("Новий річний дохід: " + emp.getAnnualSalary() + " грн");

        System.out.println("Перевірка 9 завдання");
        User u1 = new User("admin", "admin@site.com", "ADMIN", true);
        User u2 = new User("ivan", "ivan@gmail.com");
        User u3 = new User("olena");
        User u4 = new User();

        u1.printProfile();
        u2.printProfile();
        u3.printProfile();
        u4.printProfile();

        System.out.println("Перевірка 10 завдання");
        Fraction f1 = new Fraction(6, -8);
        Fraction f2 = new Fraction(5);
        Fraction f3 = new Fraction();

        f1.print();
        System.out.println("f1 як десяткове: " + f1.toDouble());
        f2.print();
        f3.print();

        System.out.println("Перевірка 11 завдання");
        Car car = new Car("Toyota", "Corolla", 2024);
        car.printInfo();

        car.drive(150);       // спроба поїхати з вимкненим двигуном
        car.startEngine();
        car.drive(150);       // поїздка на 150 км
        car.stopEngine();
        car.printInfo();

        System.out.println("Перевірка 12 завдання");
        SmartBulb bFull = new SmartBulb(150, 2000, false);
        SmartBulb bMid = new SmartBulb(80);
        SmartBulb bDef = new SmartBulb();

        bFull.printStatus();
        bMid.printStatus();
        bDef.printStatus();
        System.out.println("Перевірка 13 завдання");
        String sql = new QueryBuilder("users").select("id, name, email").where("age >= 18").build();
        System.out.println(sql);

        System.out.println("Перевірка 14 завдання");
        CoffeeOrder order1 = new CoffeeOrder("Лате", "Large", 2, true);
        CoffeeOrder order2 = new CoffeeOrder("Капучино", "Small");
        CoffeeOrder order3 = new CoffeeOrder("Еспресо");

        order1.printReceipt();
        order2.printReceipt();
        order3.printReceipt();

        System.out.println("Перевірка 15 завдання");
        Box cubeBox = new Box(4.0, "Картон");
        Box copiedBox = new Box(cubeBox);

        cubeBox.printBox();
        copiedBox.printBox();
        System.out.println("Об'єми однакові: " + (cubeBox.getVolume() == copiedBox.getVolume()));

        System.out.println("Перевірка 16 завдання");
        FlightTicket ticket = new FlightTicket("TK-9042", "Олександр Коваль", "PS-101", "Київ", "Варшава");
        ticket.printBoardingPass();

        ticket.assignSeat("14A");
        ticket.printBoardingPass();

        System.out.println("Перевірка 17 завдання");
        MathOperations math = new MathOperations();
        System.out.println(math.add(2, 3));
        System.out.println(math.add(2.5, 4.5));
        System.out.println(math.add(1, 2, 3));
        System.out.println(math.add("Hello", "Java"));
        System.out.println(math.multiply(4, 5));
        System.out.println(math.multiply(2.5, 3.0));
        System.out.println(math.multiply("Ha", 3));

        System.out.println("Перевірка 18 завдання");
        DocumentPrinter printer = new DocumentPrinter();
        printer.print("Привіт, світе");
        printer.print(123);
        printer.print(3.14159, 2);
        printer.print(new String[]{"Перший рядок", "Другий рядок", "Третій рядок"});
        printer.print("важливе повідомлення", true);
        printer.print("Звичайне Повідомлення", false);

        System.out.println("Перевірка 19 завдання");
        AreaCalculator calc = new AreaCalculator();
        System.out.println("Трапеція: " + calc.calculateArea(4.0, 6.0, 5.0, true));



        System.out.println("Перевірка 20 завдання");
        Logger logger = new Logger();
        logger.log("Програму запущено");
        logger.log("WARN", "Низький заряд батареї");
        logger.log("ERROR", 404, "Ресурс не знайдено");
        logger.log("AUTH", "Користувач увійшов у систему", true);

        System.out.println("Перевірка 21 завдання");
        ArraySearcher searcher = new ArraySearcher();
        int[] numbers = {10, 25, 30, 25, 50};
        System.out.println("Індекс 25: " + searcher.find(numbers, 25));
        System.out.println("Індекс 25 з індексу 2: " + searcher.find(numbers, 25, 2));

        String[] words = {"Java", "Spring", "kotlin", "SQL"};
        System.out.println("Пошук 'kotlin' точно: " + searcher.find(words, "kotlin"));
        System.out.println("Пошук 'KOTLIN' без регістру: " + searcher.find(words, "KOTLIN", true));

        System.out.println("Перевірка 22 завдання");
        DateService dateService = new DateService(15, 3, 2024);
        dateService.printDate();
        dateService.add(20);
        dateService.printDate();
        dateService.add(0, 3);
        dateService.printDate();

        System.out.println("Перевірка 23 завдання");
        SalaryCalculator salaryCalculator = new SalaryCalculator();
        System.out.println("Базова ставка: " + salaryCalculator.calculate(20000.0));
        System.out.println("Ставка + премія: " + salaryCalculator.calculate(20000.0, 3500.0));
        System.out.println("Відсотковий бонус з податком: " + salaryCalculator.calculate(20000.0, 15.0, true));
        System.out.println("Відсотковий бонус без податку: " + salaryCalculator.calculate(20000.0, 15.0, false));
        System.out.println("Ставка + понаднормові: " + salaryCalculator.calculate(20000.0, 8, 250.0));

        System.out.println("Перевірка 24 завдання");
        ArrayFilter arrayFilter = new ArrayFilter();
        int[] testArray = {12, 5, 8, 19, 24, 3, 16};
        System.out.println("Більше 10: " + Arrays.toString(arrayFilter.filter(testArray, 10)));
        System.out.println("Діапазон [8; 19]: " + Arrays.toString(arrayFilter.filter(testArray, 8, 19)));
        System.out.println("Парні: " + Arrays.toString(arrayFilter.filter(testArray, true)));
        System.out.println("Непарні: " + Arrays.toString(arrayFilter.filter(testArray, false)));

        System.out.println("Перевірка 25 завдання");
        UserAccount user1 = new UserAccount("marat_k", "marat@example.com");
        UserAccount user2 = new UserAccount("alex_v", "alex@example.com");
        UserAccount user3 = new UserAccount("dana_s", "dana@example.com");

        System.out.println("ID користувача 1: " + user1.getId());
        System.out.println("ID користувача 2: " + user2.getId());
        System.out.println("ID користувача 3: " + user3.getId());
        System.out.println("Наступний доступний ID: " + UserAccount.getNextAvailableId());

        System.out.println("Перевірка 26 завдання");
        for (int i = 1; i <= 6; i++) {
            boolean connected = ServerConfig.connect();
            System.out.println("Користувач " + i + " підключився: " + connected);
            ServerConfig.printServerStatus();
        }
        ServerConfig.disconnect();
        ServerConfig.printServerStatus();

        System.out.println("Перевірка 27 завдання");
        System.out.println("PI = " + MathUtils.PI + ", E = " + MathUtils.E);
        System.out.println("5! = " + MathUtils.factorial(5));
        System.out.println("2^-3 = " + MathUtils.power(2.0, -3));
        System.out.println("НСД(48, 18) = " + MathUtils.gcd(48, 18));
        System.out.println("clamp(150, 0, 100) = " + MathUtils.clamp(150, 0, 100));

        System.out.println("Перевірка 28 завдання");
        System.out.println("1000 грн у USD: " + CurrencyExchange.uahToUsd(1000.0));
        System.out.println("100 USD у грн: " + CurrencyExchange.usdToUah(100.0));
        System.out.println("100 EUR у грн: " + CurrencyExchange.eurToUah(100.0));

        CurrencyExchange.updateRates(42.0, 46.0);
        System.out.println("Після оновлення — 1000 грн у USD: " + CurrencyExchange.uahToUsd(1000.0));
        System.out.println("Після оновлення — 100 USD у грн: " + CurrencyExchange.usdToUah(100.0));
        System.out.println("Після оновлення — 100 EUR у грн: " + CurrencyExchange.eurToUah(100.0));

        System.out.println("Перевірка 29 завдання");
        FleetCar car1 = new FleetCar("VIN1001", 12000.0);
        FleetCar car2 = new FleetCar("VIN1002", 8500.0);
        FleetCar car3 = new FleetCar("VIN1003", 4500.0);

        car1.addTrip(350.0);
        car2.addTrip(120.5);
        car3.addTrip(600.0);

        FleetCar.printFleetSummary();

        System.out.println("Перевірка 30 завдання");
        System.out.println("Паліндром 'А роза упала на лапу Азора': " + StringUtils.isPalindrome("А роза упала на лапу Азора"));
        System.out.println("Реверс 'Java': " + StringUtils.reverse("Java"));
        System.out.println("Голосних у 'Програмування': " + StringUtils.countVowels("Програмування"));
        System.out.println("Маска карти: " + StringUtils.maskCardNumber("4149499312345678"));

        System.out.println("Перевірка 31 завдання");
        GameSession session1 = GameSession.createSession("PlayerOne");
        GameSession session2 = GameSession.createSession("PlayerTwo");
        GameSession session3 = GameSession.createSession("PlayerThree");
        GameSession session4 = GameSession.createSession("PlayerFour");
        System.out.println("4-та сесія: " + session4);
        if (session1 != null) {
            session1.terminate();
        }
        GameSession session5 = GameSession.createSession("PlayerFive");
        System.out.println("5-та сесія після завершення 1-ї: " + (session5 != null ? session5.getSessionToken() : null));



        System.out.println("Перевірка 32 завдання");
        double fallDistance5s = PhysicsEngine.freeFallDistance(5.0);
        double energy1g = PhysicsEngine.restEnergy(0.001);
        double ekExample = PhysicsEngine.kineticEnergy(70.0, 10.0);

        System.out.println("Відстань вільного падіння за 5 с: " + fallDistance5s + " м");
        System.out.println("Енергія спокою 1 г (0.001 кг): " + energy1g + " Дж");
        System.out.println("Кінетична енергія (70 кг, 10 м/с): " + ekExample + " Дж");

        System.out.println("Перевірка 33 завдання");
        LineSegment segment = new LineSegment(0.0, 0.0, 6.0, 8.0);
        segment.printSegment();
        Point mid = segment.getMidPoint();
        System.out.println("Середина відрізка: (" + mid.getX() + "; " + mid.getY() + ")");

        System.out.println("Перевірка 34 завдання");
        ClientAccount ivan = new ClientAccount("UA01IVAN", "Іван", 10000.0);
        ClientAccount maria = new ClientAccount("UA02MARIA", "Марія", 2000.0);

        boolean transferred = ivan.transferTo(maria, 3500.0);
        System.out.println("Переказ успішний: " + transferred);
        ivan.printAccount();
        maria.printAccount();

        System.out.println("Перевірка 35 завдання");
        Engine engine = new Engine("SN-8842", 190);
        CarWithEngine carWithEngine = new CarWithEngine("Toyota", "RAV4", engine);
        carWithEngine.printSpecs();
        carWithEngine.startCar();
        carWithEngine.printSpecs();
        carWithEngine.turnOff();

        System.out.println("Перевірка 36 завдання");
        Processor cpu = new Processor("Ryzen 7 7735HS", 4.75, 11500.0);
        Memory initialRam = new Memory(16, 4800, 2400.0);
        Computer pc = new Computer("Workstation Pro", cpu, initialRam, 3200.0);
        pc.printSpecs();
        System.out.println("Початкова ціна ПК: " + pc.calculateTotalPrice());

        Memory upgradedRam = new Memory(32, 5200, 4600.0);
        pc.upgradeMemory(upgradedRam);
        pc.printSpecs();
        System.out.println("Нова ціна ПК: " + pc.calculateTotalPrice());

        System.out.println("Перевірка 37 завдання");
        Hero knight = new Hero("Лицар", 100, 22, 8);
        Hero orc = new Hero("Орк", 110, 20, 6);

        while (knight.isAlive() && orc.isAlive()) {
            knight.attack(orc);
            if (!orc.isAlive()) {
                break;
            }
            orc.attack(knight);
        }
        Hero winner = knight.isAlive() ? knight : orc;
        System.out.println("Переможець дуелі: " + winner.getName());

        System.out.println("Перевірка 38 завдання");
        ShopProduct sp1 = new ShopProduct(1, "Механічна клавіатура", 2800.0);
        ShopProduct sp2 = new ShopProduct(2, "Ігрова миша", 1700.0);
        ShopProduct sp3 = new ShopProduct(3, "Монітор", 9500.0);

        Customer richCustomer = new Customer("Олег", 6000.0);
        Order shopOrder1 = new Order(richCustomer, 5);
        shopOrder1.addProduct(sp1);
        shopOrder1.addProduct(sp2);
        shopOrder1.checkout();

        Customer poorCustomer = new Customer("Ірина", 3000.0);
        Order shopOrder2 = new Order(poorCustomer, 5);
        shopOrder2.addProduct(sp1);
        shopOrder2.addProduct(sp3);
        shopOrder2.checkout();


        System.out.println("Перевірка 39 завдання");
        Vector3D v1 = new Vector3D(1.0, 0.0, 0.0);
        Vector3D v2 = new Vector3D(0.0, 1.0, 0.0);

        Vector3D sum = v1.add(v2);
        double dot = v1.dotProduct(v2);
        Vector3D cross = v1.crossProduct(v2);
        boolean orthogonal = v1.isOrthogonalTo(v2);

        System.out.println("Сума (1,0,0) + (0,1,0): (" + sum.getX() + "; " + sum.getY() + "; " + sum.getZ() + ")");
        System.out.println("Скалярний добуток: " + dot);
        System.out.println("Векторний добуток: (" + cross.getX() + "; " + cross.getY() + "; " + cross.getZ() + ")");
        System.out.println("Ортогональні: " + orthogonal);

        System.out.println("Перевірка 40 завдання");
        LibraryCatalog catalog = new LibraryCatalog(5);
        catalog.addBook(new BookItem("978-0134685991", "Effective Java", "Joshua Bloch"));
        catalog.addBook(new BookItem("978-0596009205", "Head First Design Patterns", "Eric Freeman"));
        catalog.addBook(new BookItem("978-0132350884", "Clean Code", "Robert C. Martin"));

        catalog.printCatalog();

        boolean firstBorrow = catalog.borrowBook("Clean Code");
        System.out.println("Перша спроба взяти 'Clean Code': " + firstBorrow);
        catalog.printCatalog();

        boolean secondBorrow = catalog.borrowBook("Clean Code");
        System.out.println("Друга спроба взяти 'Clean Code': " + secondBorrow);

    }
}
