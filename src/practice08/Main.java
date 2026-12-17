package practice08;

public class Main {
    public static void main(String[] args) {
        System.out.println("Перевірка 1 завдання");
        Student student = new Student("Марат", 1, 91.5);
        System.out.println(student);

        System.out.println("Перевірка 2 завдання");
        Product monitor = new Product("A-101", "Монітор", 6499.5, 4);
        Product keyboard = new Product("A-102", "Клавіатура", -500.0, -2);
        System.out.println(monitor);
        System.out.println(keyboard);

        System.out.println("Перевірка 3 завдання");
        Circle c1 = new Circle(5.0);
        Circle c2 = new Circle(-3.0);
        c2.setRadius(0.0);
        System.out.println(c1);
        System.out.println(c2);

        System.out.println("Перевірка 4 завдання");
        CardWallet wallet = new CardWallet("4149 4993 1234 4589", "1234", 12500.0);
        System.out.println(wallet);
        System.out.println("Зміна PIN (невірний старий): " + wallet.changePin("0000", "9876"));
        System.out.println("Зміна PIN (вірний старий): " + wallet.changePin("1234", "9876"));
        System.out.println(wallet);

        System.out.println("Перевірка 5 завдання");
        SensorNode sensor = new SensorNode("SENS-01", 21.4, 0.6);
        System.out.println(sensor);

        System.out.println("Перевірка 6 завдання");
        double[] sourceTemps = {12.5, 14.0, 18.2, 15.3};
        WeatherDay weatherDay = new WeatherDay("2026-12-17", sourceTemps);
        sourceTemps[0] = -99.0;
        System.out.println(weatherDay);
        System.out.println("Мін: " + weatherDay.getMinTemp() + ", Макс: " + weatherDay.getMaxTemp());

        System.out.println("Перевірка 7 завдання");
        IntRange range = new IntRange(25, 5);
        System.out.println(range);
        System.out.println("Містить 15: " + range.contains(15));

        System.out.println("Перевірка 8 завдання");
        InvoiceItem item = new InvoiceItem("SSD NVMe 1TB", 2, 2400.0, 10.0);
        System.out.println("Позиція чека: " + item);

        System.out.println("Перевірка 9 завдання");
        Employee emp = new Employee("Олена", 25000.0);
        Developer dev = new Developer("Ігор", 48000.0, "Java");
        System.out.println(emp);
        System.out.println(dev);

        System.out.println("Перевірка 10 завдання");
        Dog dog = new Dog("Рекс", 3, 24.5, "Вівчарка");
        Cat cat = new Cat("Мурчик", 2, 4.2, true);
        System.out.println(dog);
        System.out.println(dog.fetchStick());
        System.out.println(cat);
        System.out.println(cat.purr());

        System.out.println("Перевірка 11 завдання");
        PassengerCar passCar = new PassengerCar("Mazda", 210, 55.0, 5);
        CargoTruck truck = new CargoTruck("Volvo", 120, 400.0, 20.0);
        System.out.println(passCar);
        System.out.println(truck);
        System.out.println("Витрата пального на 100 км при повному завантаженні: " +
                truck.calculateFullLoadFuelConsumption(100.0) + " л");

        System.out.println("Перевірка 12 завдання");
        Rectangle rect = new Rectangle(4.0, 5.0);
        Box3D box = new Box3D(4.0, 5.0, 3.0);
        System.out.println(rect);
        System.out.println(box);

        System.out.println("Перевірка 13 завдання");
        UniversityStudent uniStudent = new UniversityStudent("Марат Костін", 2009, "ST-101", "КНД-11", 2000);
        Professor prof = new Professor("Олександр Задонцев", 1980, "Доцент", 24);
        System.out.println(uniStudent + " | Вік у 2026: " + uniStudent.getAge(2026));
        System.out.println(prof + " | Вік у 2026: " + prof.getAge(2026));

        System.out.println("Перевірка 14 завдання");
        Smartphone phoneFull = new Smartphone("Samsung", 24999.0, 256, true);
        Smartphone phoneMid = new Smartphone("Google", 18500.0, 128);
        Smartphone phoneMin = new Smartphone("Xiaomi");
        System.out.println(phoneFull);
        System.out.println(phoneMid);
        System.out.println(phoneMin);

        System.out.println("Перевірка 15 завдання");
        PrintedBook printedBook = new PrintedBook("Effective Java", "Joshua Bloch", 2018, 416, "Тверда");
        AudioBook audioBook = new AudioBook("Clean Code", "Robert C. Martin", 2008, 685, "Олександр Коваленко");
        System.out.println(printedBook);
        System.out.println(audioBook);

        System.out.println("Перевірка 16 завдання");
        Gamer casualGamer = new Gamer("balbes", 1450);
        ProEsportsPlayer proPlayer = new ProEsportsPlayer("ace", 6200, "NAVI", 125000.0, 5);
        System.out.println(casualGamer);
        System.out.println(proPlayer);

        System.out.println("Перевірка 17 завдання");
        StaffMember staff = new StaffMember("Аліна", 22000.0);
        Manager manager = new Manager("Богдан", 35000.0, 8000.0);
        SalesPerson sales = new SalesPerson("Кирило", 18000.0, 120000.0, 5.0);
        System.out.println(staff);
        System.out.println(manager);
        System.out.println(sales);

        System.out.println("Перевірка 18 завдання");
        StandardTransfer localTransfer = new StandardTransfer(5000.0);
        InternationalTransfer intlTransfer = new InternationalTransfer(5000.0, "DE");
        System.out.println(localTransfer);
        System.out.println(intlTransfer);

        System.out.println("Перевірка 19 завдання");
        Ticket regularTicket = new Ticket("Концерт", 1200.0);
        StudentTicket studentTicket = new StudentTicket("Концерт", 1200.0, "ST-8899");
        VipTicket vipTicket = new VipTicket("Концерт", 1200.0, true, 800.0);
        System.out.println(regularTicket);
        System.out.println(studentTicket);
        System.out.println(vipTicket);

        System.out.println("Перевірка 20 завдання");
        Weapon sword = new Weapon("Сталевий меч", 25);
        EnchantedSword flameSword = new EnchantedSword("Клинок Світанку", 25, "Вогонь", 12, 3);
        System.out.println(sword);
        System.out.println(flameSword);

        System.out.println("Перевірка 21 завдання");
        Parcel normalParcel = new Parcel("TRK-001", 3.5);
        FragileParcel fragileParcel = new FragileParcel("TRK-002", 4.0, true, 10000.0);
        System.out.println(normalParcel);
        System.out.println(fragileParcel);

        System.out.println("Перевірка 22 завдання");
        EcoHeater ecoHeater = new EcoHeater("EcoHeat-2000", 2000.0, true);
        System.out.println(ecoHeater + " | За 6 год: " + ecoHeater.getDailyConsumptionKWh(6) + " кВт*год");
        ecoHeater.setEcoModeActive(false);
        System.out.println(ecoHeater + " | За 6 год: " + ecoHeater.getDailyConsumptionKWh(6) + " кВт*год");

        System.out.println("Перевірка 23 завдання");
        Point2D p2d = new Point2D(3.0, 4.0);
        Point3D p3d = new Point3D(3.0, 4.0, 12.0);
        System.out.println("Point2D " + p2d + " -> відстань до (0,0): " + p2d.distanceToOrigin());
        System.out.println("Point3D " + p3d + " -> відстань до (0,0,0): " + p3d.distanceToOrigin());

        System.out.println("Перевірка 24 завдання");
        Coffee espresso = new Coffee("Середнє обсмаження", 60, 45.0);
        LatteWithAddons latte = new LatteWithAddons("Світле обсмаження", 250, 75.0, "рослинне", 2);
        System.out.println(espresso);
        System.out.println(latte);

        System.out.println("Перевірка 25 завдання");
        AlchemistHero alchemist = new AlchemistHero("Alchemist", 550, 25, 18);
        System.out.println(alchemist);
        System.out.println(alchemist.chemicalRage());
        System.out.println(alchemist);

        System.out.println("Перевірка 26 завдання");
        ElectricCar ev = new ElectricCar("Tesla Model 3", 2024, 346, 4, 75.0, 510);
        System.out.println(ev);

        System.out.println("Перевірка 27 завдання");
        CashbackPlatinumCard platinumCard = new CashbackPlatinumCard("Марат", 15000.0, 5000.0, 3.0);
        System.out.println("Оплата 2000: " + platinumCard.pay(2000.0));
        System.out.println("Оплата 7000 (перевищує ліміт): " + platinumCard.pay(7000.0));
        System.out.println(platinumCard);

        System.out.println("Перевірка 28 завдання");
        CustomTerminal terminal = new CustomTerminal();
        System.out.println(terminal.authorizeUser("marat_dev"));

        System.out.println("Перевірка 29 завдання");
        ImmutableServerCredentials creds = new ImmutableServerCredentials("api.example.com", 8443, "sk-live-99999");
        System.out.println(creds);

        System.out.println("Перевірка 30 завдання");
        Segment1D seg = new Segment1D(4.0);
        Square2D sq = new Square2D(4.0);
        Cube3D cube = new Cube3D(4.0);
        System.out.println(seg);
        System.out.println(sq);
        System.out.println(cube);

        System.out.println("Перевірка 31 завдання");
        PostgraduateStudent pgStudent = new PostgraduateStudent(
                105, "pg@duikt.edu.ua", "АСП-1", 92.5,
                "Оптимізація розподілених систем", "Проф. Коваленко");
        System.out.println(pgStudent);

        System.out.println("Перевірка 32 завдання");
        ControlledSubstance medAdult = new ControlledSubstance("Препарат-Х", 320.0, false, "LIC-778", 21);
        ControlledSubstance medMinor = new ControlledSubstance("Препарат-Х", 320.0, false, "LIC-778", 16);
        System.out.println(medAdult + " | Можна продати з рецептом: " + medAdult.canSell(true));
        System.out.println(medMinor + " | Можна продати з рецептом: " + medMinor.canSell(true));
        System.out.println(medAdult + " | Можна продати без рецепта: " + medAdult.canSell(false));

        System.out.println("Перевірка 33 завдання");
        ArithmeticProgression arith = new ArithmeticProgression(2.0, 3.0);
        GeometricProgression geom = new GeometricProgression(2.0, 3.0);
        System.out.println(arith);
        System.out.println(geom);

        System.out.println("Перевірка 34 завдання");
        int[] marks = {80, 90, 75, 95};
        double[] weights = {1.0, 2.0, 1.0, 3.0};
        GradeSheet plainSheet = new GradeSheet("Марат", marks);
        WeightedGradeSheet weightedSheet = new WeightedGradeSheet("Марат", marks, weights);
        System.out.println(plainSheet);
        System.out.println(weightedSheet);

        System.out.println("Перевірка 35 завдання");
        LinearFunction linear = new LinearFunction(2.0, 3.0);
        QuadraticFunction quad = new QuadraticFunction(1.0, -4.0, 3.0);
        System.out.println(linear + " | f(5) = " + linear.evaluate(5.0));
        System.out.println(quad + " | f(5) = " + quad.evaluate(5.0));

        System.out.println("Перевірка 36 завдання");
        double[] history = {100.0, 120.0, 110.0};
        DiscountedWarehouseItem saleItem = new DiscountedWarehouseItem(
                "Гантелі 10 кг", 6, history, "Залишки сезону", 20.0);
        System.out.println(saleItem);

        System.out.println("Перевірка 37 завдання");
        VipCinemaHall vipHall = new VipCinemaHall("VIP Hall 1", 3, 4, 200.0, 90.0);
        vipHall.bookSeat(0, 1);
        vipHall.bookSeat(2, 2);
        vipHall.bookSeat(2, 3);
        System.out.println(vipHall);

        System.out.println("Перевірка 38 завдання");
        TeamLead lead = new TeamLead("Максим", 65000.0, "Java", 5);
        lead.addTeamMember(new Developer("Анна", 42000.0, "Java"));
        lead.addTeamMember(new Developer("Денис", 45000.0, "Kotlin"));
        System.out.println(lead);

        System.out.println("Перевірка 39 завдання");
        ShieldedPaladin paladin = new ShieldedPaladin("Артур", 100, 5, 40);
        System.out.println(paladin);
        paladin.takeDamage(25);
        System.out.println(paladin);
        paladin.takeDamage(30);
        System.out.println(paladin);

    }
}
