package practice09;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Перевірка 1 завдання");
        ImmutableGeoPoint kyiv = new ImmutableGeoPoint(50.4501, 30.5234);
        ImmutableGeoPoint shifted = kyiv.shift(1.2, -0.8);
        ImmutableGeoPoint clamped = new ImmutableGeoPoint(120.0, -250.0);
        System.out.println(kyiv);
        System.out.println(shifted);
        System.out.println(clamped);

        System.out.println("Перевірка 2 завдання");
        double[] external = {12.5, 13.0, 14.2};
        LabMeasurement lab = new LabMeasurement("Замір напруги", external);
        external[0] = 999.9;
        double[] fromGetter = lab.getSamples();
        fromGetter[1] = -777.7;
        System.out.println(lab);
        System.out.println("Повторний виклик getSamples(): " + Arrays.toString(lab.getSamples()));

        System.out.println("Перевірка 3 завдання");
        CryptoVault vault = new CryptoVault("bc1qxy2kgdygjrsqtzq2n0yrf2493p83kkfjhx0wlh", "galaxy orbit star", 2.5);
        System.out.println("Переказ до розблокування: " + vault.sendBtc(0.5, "bc1qreceiver"));
        System.out.println("Розблокування: " + vault.unlock("galaxy orbit star"));
        System.out.println("Переказ після розблокування: " + vault.sendBtc(0.5, "bc1qreceiver"));
        vault.lock();
        System.out.println(vault);

        System.out.println("Перевірка 4 завдання");
        ClosedInterval firstInterval = new ClosedInterval(10.0, 2.0);
        ClosedInterval secondInterval = new ClosedInterval(6.0, 14.0);
        System.out.println(firstInterval);
        System.out.println(secondInterval);
        System.out.println("Інтервали перетинаються: " + firstInterval.overlaps(secondInterval));

        System.out.println("Перевірка 5 завдання");
        RgbColor colorA = new RgbColor(255, 120, -10);
        RgbColor colorB = new RgbColor(50, 180, 255);
        System.out.println(colorA);
        System.out.println("Інверсія: " + colorA.invert());
        System.out.println("Змішування: " + colorA.mixWith(colorB));

        System.out.println("Перевірка 6 завдання");
        HighSecuritySafe safe = new HighSecuritySafe(4321, 5000.0);
        System.out.println("Невірний PIN #1: " + safe.takeCash(1111, 500.0));
        System.out.println("Невірний PIN #2: " + safe.takeCash(2222, 500.0));
        System.out.println("Поповнення вірним PIN: " + safe.putCash(4321, 1500.0));
        System.out.println("Зняття вірним PIN: " + safe.takeCash(4321, 1000.0));
        System.out.println(safe);

        System.out.println("Перевірка 7 завдання");
        double[] polyCoeffs = {3.0, -2.0, 1.0};
        EncapsulatedPolynomial poly = new EncapsulatedPolynomial(polyCoeffs);
        polyCoeffs[0] = 999.0;
        System.out.println(poly + " | P(2) = " + poly.evaluate(2.0));

        System.out.println("Перевірка 8 завдання");
        String[] initialAllergies = {"Пеніцилін", "Арахіс"};
        MedicalRecord record = new MedicalRecord("PAT-1024", "Костін Марат", 2, true, initialAllergies);
        initialAllergies[0] = "Змінено ззовні";
        System.out.println(record);
        System.out.println("Алергія на пеніцилін: " + record.hasAllergyTo("пеніцилін"));
        System.out.println("Алергія на лактозу: " + record.hasAllergyTo("лактоза"));

        System.out.println("Перевірка 9 завдання");
        CompositeCircle circle = new CompositeCircle(0.0, 0.0, 5.0);
        Point2D insidePoint = new Point2D(3.0, 4.0);
        Point2D outsidePoint = new Point2D(6.0, 0.0);
        System.out.println(circle);
        System.out.println("Точка " + insidePoint + " всередині: " + circle.containsPoint(insidePoint));
        System.out.println("Точка " + outsidePoint + " всередині: " + circle.containsPoint(outsidePoint));

        System.out.println("Перевірка 10 завдання");
        Automobile car = new Automobile("Mazda 3", "Бензин", 2000);
        car.accelerate(40.0);
        System.out.println("Без запуску двигуна: " + car);
        car.startEngine();
        car.accelerate(60.0);
        System.out.println("Після запуску та розгону: " + car);

        System.out.println("Перевірка 11 завдання");
        SmartDevice phone = new SmartDevice("Pixel", 5000, 15, 6.4, 85);
        phone.watchVideo(30);
        System.out.println(phone);

        System.out.println("Перевірка 12 завдання");
        Point2D startPt = new Point2D(0.0, 0.0);
        Point2D endPt = new Point2D(6.0, 8.0);
        LineSegment segment = new LineSegment(startPt, endPt);
        System.out.println(segment);

        System.out.println("Перевірка 13 завдання");
        BankAccount familyAccount = new BankAccount("UA213223130000026007233566001", 10000.0);
        PlasticCard cardOne = new PlasticCard("4149 49** **** 1111", "08/28", familyAccount);
        PlasticCard cardTwo = new PlasticCard("4149 49** **** 2222", "08/28", familyAccount);
        System.out.println("Оплата з картки 1: " + cardOne.payAtTerminal(1200.0));
        System.out.println("Оплата з картки 2: " + cardTwo.payAtTerminal(2500.0));
        System.out.println("Баланс спільного рахунку: " + familyAccount.getBalance());

        System.out.println("Перевірка 14 завдання");
        HeroCharacter hero = new HeroCharacter("ShadowBlade", 20);
        WeaponItem blade = new WeaponItem("Клинок Тіні", 15, 20);
        hero.equip(blade);
        System.out.println("Удар 1: " + hero.attack() + " | " + hero);
        System.out.println("Удар 2: " + hero.attack() + " | " + hero);
        System.out.println("Удар 3 (зброя зношена): " + hero.attack() + " | " + hero);

        System.out.println("Перевірка 15 завдання");
        DeliveryAddress addr1 = new DeliveryAddress("Київ", "Солом'янська", 12);
        DeliveryAddress addr2 = new DeliveryAddress("Львів", "Шевченка", 5);
        ParcelOrder order = new ParcelOrder("ORD-771", 2.4, addr1);
        System.out.println("Зміна адреси до відправки: " + order.changeDestination(addr2));
        order.markAsShipped();
        System.out.println("Зміна адреси після відправки: " + order.changeDestination(addr1));
        System.out.println(order);

        System.out.println("Перевірка 16 завдання");
        ClimateController climate = new ClimateController(17.5, 2.0, 21.0);
        climate.regulate();
        System.out.println("Холодно в кімнаті: " + climate);
        climate.updateSensorTemp(21.2);
        System.out.println("Температура досягла цільової: " + climate);

        System.out.println("Перевірка 17 завдання");
        Polyline polyLine = new Polyline(6);
        polyLine.addVertex(0.0, 0.0);
        polyLine.addVertex(3.0, 0.0);
        polyLine.addVertex(3.0, 4.0);
        System.out.println(polyLine);

        System.out.println("Перевірка 18 завдання");
        ShoppingOrder orderCart = new ShoppingOrder(10);
        orderCart.addItem("Кава зернова", 350.0, 1);
        orderCart.addItem("Кава зернова", 350.0, 2);
        orderCart.addItem("Протеїн", 1450.0, 1);
        System.out.println(orderCart);

        System.out.println("Перевірка 19 завдання");
        Bookshelf shelf = new Bookshelf("Програмування", 5);
        shelf.putBook(new BookItem("Effective Java", "Joshua Bloch", 416));
        shelf.putBook(new BookItem("Clean Code", "Robert Martin", 464));
        shelf.putBook(new BookItem("Java Основи", "Автор", 220));
        System.out.println(shelf);
        System.out.println("Найдовша книга: " + shelf.findLongestBook());

        System.out.println("Перевірка 20 завдання");
        Playlist playlist = new Playlist("Вечірній лоу-фай", 5);
        playlist.addTrack(new AudioTrack("Утро", "Дайте танк (!)", 198));
        playlist.addTrack(new AudioTrack("Абсент", "CUPSIZE", 164));
        System.out.println(playlist);

        System.out.println("Перевірка 21 завдання");
        DataCenterCluster cluster = new DataCenterCluster("Warsaw-1", 4);
        cluster.addNode(new ServerNode("10.0.0.1", 64, 56, true));
        cluster.addNode(new ServerNode("10.0.0.2", 128, 32, true));
        System.out.println("Розгортання 16 ГБ: " + cluster.deployContainer(16));
        System.out.println(cluster);

        System.out.println("Перевірка 22 завдання");
        UniversityCourse course = new UniversityCourse("ООП на Java", 5);
        course.addModule(new CourseModule("Інкапсуляція", 15, 15, 50.0));
        course.addModule(new CourseModule("Композиція та абстракція", 15, 15, 50.0));
        System.out.println(course);

        System.out.println("Перевірка 23 завдання");
        PassengerTrain train = new PassengerTrain("Київ - Львів", 5);
        train.attachCarriage(new TrainCarriage(1, "Інтерсіті", 60, 42));
        train.attachCarriage(new TrainCarriage(2, "Купе", 36, 20));
        System.out.println("Бронювання 3 квитків у вагон №2: " + train.bookTicketsInCarriage(2, 3));
        System.out.println(train);

        System.out.println("Перевірка 24 завдання");
        EquationSystem system = new EquationSystem(4);
        system.addEquation(new LinearEquation(2.0, 3.0, 12.0));
        system.addEquation(new LinearEquation(1.0, -1.0, 1.0));
        System.out.println(system);
        System.out.println("Розв'язок (3.0, 2.0): " + system.checkSolution(3.0, 2.0));
        System.out.println("Розв'язок (1.0, 1.0): " + system.checkSolution(1.0, 1.0));

        System.out.println("Перевірка 25 завдання");
        AbstractShape circleShape = new CircleShape("Синій", 5.0);
        AbstractShape rectShape = new RectangleShape("Зелений", 4.0, 6.0);
        System.out.println(circleShape);
        System.out.println(rectShape);

        System.out.println("Перевірка 26 завдання");
        AbstractPowerPlant solar = new SolarPowerPlant("Сонячна-1", 50.0, 0.8);
        AbstractPowerPlant wind = new WindPowerPlant("Вітрова-2", 40.0, 12.0);
        System.out.println(solar + " | Прибуток за добу: " + solar.calculateDailyProfit(150.0));
        System.out.println(wind + " | Прибуток за добу: " + wind.calculateDailyProfit(150.0));

        System.out.println("Перевірка 27 завдання");
        AbstractEmployee salaried = new SalariedEmployee(1, "Олена", 30000.0, 5000.0);
        AbstractEmployee hourly = new HourlyContractor(2, "Марат", 170, 250.0);
        System.out.println(salaried);
        System.out.println(hourly);

        System.out.println("Перевірка 28 завдання");
        AbstractSequence harmonic = new HarmonicSequence();
        AbstractSequence squares = new SquareNumbersSequence();
        System.out.println(harmonic);
        System.out.println(squares);

        System.out.println("Перевірка 29 завдання");
        AbstractTransaction domestic = new DomesticTransfer("TX-101", 800.0);
        AbstractTransaction crypto = new CryptoTransfer("TX-102", 12000.0, 45.0);
        System.out.println(domestic);
        System.out.println(crypto);

        System.out.println("Перевірка 30 завдання");
        Solid3D goldSphere = new Sphere3D("Золото", 19300.0, 0.1);
        Solid3D steelCylinder = new Cylinder3D("Сталь", 7850.0, 0.2, 0.5);
        System.out.println(goldSphere);
        System.out.println(steelCylinder);

        System.out.println("Перевірка 31 завдання");
        AbstractSensor pressure = new PressureSensor("Трубопровід А", 1.0, 6.0, 5.2, 1.05);
        AbstractSensor radiation = new RadiationSensor("Сектор Б", 0.0, 0.30, 0.45);
        System.out.println(pressure);
        System.out.println(radiation);

        System.out.println("Перевірка 32 завдання");
        AbstractCompressor zip = new ZipCompressor();
        AbstractCompressor lzma = new UltraLzmaCompressor();
        int fileBytes = 10000;
        System.out.println("ZIP (10000 B): " + zip.estimateCompressedSize(fileBytes) +
                " B (" + String.format(java.util.Locale.US, "%.1f%%", zip.getCompressionRatio(fileBytes)) + ")");
        System.out.println("UltraLZMA (10000 B): " + lzma.estimateCompressedSize(fileBytes) +
                " B (" + String.format(java.util.Locale.US, "%.1f%%", lzma.getCompressionRatio(fileBytes)) + ")");

        System.out.println("Перевірка 33 завдання");
        DesktopPC pc = new DesktopPC(750, 5);
        pc.addPart(new ProcessorPart("Ryzen 7 7735HS", 11500.0, 8, 65));
        pc.addPart(new VideoCardPart("RTX 4060", 16000.0, 8, 140));
        System.out.println(pc);

        System.out.println("Перевірка 34 завдання");
        Spacecraft ship = new Spacecraft("Ares-IX", 25.0, 4);
        ship.addThruster(new ChemicalThruster("CH-1", 450.0, 120.0));
        ship.addThruster(new IonThruster("ION-1", 15.0, 0.05));
        System.out.println(ship);

        System.out.println("Перевірка 35 завдання");
        LandPlot plot = new LandPlot(500.0, 6);
        System.out.println("Додано будинок (180 м2): " + plot.addStructure(new RectangleShape("Сірий", 18.0, 10.0)));
        System.out.println("Додано клумбу (r=5 м): " + plot.addStructure(new CircleShape("Червоний", 5.0)));
        System.out.println("Додано велику споруду (100 м2): " + plot.addStructure(new RectangleShape("Коричневий", 10.0, 10.0)));
        System.out.println(plot);

        System.out.println("Перевірка 36 завдання");
        InvestmentPortfolio portfolio = new InvestmentPortfolio("Марат", 5);
        portfolio.addAsset(new GovernmentBond("OVDP-UA", 20000.0, 0.155));
        portfolio.addAsset(new DividendStock("AAPL", 30000.0, 0.08, 0.015, 0.195));
        System.out.println(portfolio);

        System.out.println("Перевірка 37 завдання");
        RaidParty party = new RaidParty("NightWatch", 5);
        party.addMember(new TankWarrior("Бронелом", 400, 35));
        party.addMember(new ArcaneMage("Іскра", 140, 45, 40));
        System.out.println(party);
        System.out.println("Готовність до рейду (складність 250): " + party.isReadyForRaid(250));

        System.out.println("Перевірка 38 завдання");
        SmartLab smartLab = new SmartLab("Лабораторія №1", 4);
        smartLab.addSensor(new PressureSensor("Камера тиску", 1.0, 5.0, 3.2, 1.0));
        smartLab.addSensor(new RadiationSensor("Реакторний відсік", 0.0, 0.25, 0.60));
        smartLab.runDiagnostics();

        System.out.println("Перевірка 39 завдання");
        SignalProcessor processor = new SignalProcessor(4);
        processor.addFilter(new AmplifierFilter(2.5));
        processor.addFilter(new ClippingFilter(1.5));
        double[] inputSignal = {-0.8, -0.2, 0.4, 0.9};
        double[] outputSignal = processor.process(inputSignal);
        System.out.println(processor);
        System.out.println("Вхідний сигнал: " + Arrays.toString(inputSignal));
        System.out.println("Вихідний сигнал: " + Arrays.toString(outputSignal));

    }
}
