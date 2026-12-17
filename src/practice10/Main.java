package practice10;

import java.util.Locale;

public class Main {
    public static Shape2D findMaxAreaShape(Shape2D[] shapes) {
        if (shapes == null || shapes.length == 0) {
            return null;
        }
        Shape2D maxShape = null;
        double maxArea = Double.NEGATIVE_INFINITY;
        for (Shape2D shape : shapes) {
            if (shape != null && shape.getArea() > maxArea) {
                maxArea = shape.getArea();
                maxShape = shape;
            }
        }
        return maxShape;
    }

    public static void main(String[] args) {
        System.out.println("Перевірка 1 завдання");
        PaymentInstrument[] payments = {
                new BankCardInstrument("Марат"),
                new CryptoTokenInstrument("Марат", 35.0),
                new IbanDirectInstrument("Марат")
        };
        double totalSpent = 0.0;
        for (PaymentInstrument instrument : payments) {
            double cost = instrument.processPayment(10_000.0);
            totalSpent += cost;
            System.out.printf(Locale.US, "  %s: %.2f грн%n",
                    instrument.getClass().getSimpleName(), cost);
        }
        System.out.printf(Locale.US, "  Сумарні витрати: %.2f грн%n", totalSpent);

        System.out.println("Перевірка 2 завдання");
        Shape2D[] shapes = {
                new CircleShape(4.0),
                new RectangleShape(5.0, 6.0),
                new EquilateralTriangleShape(7.0)
        };
        for (Shape2D shape : shapes) {
            System.out.println("  " + shape);
        }
        System.out.println("  Фігура з найбільшою площею: " + findMaxAreaShape(shapes));

        System.out.println("Перевірка 3 завдання");
        VectorMathOverload vectorMath = new VectorMathOverload();
        System.out.printf(Locale.US, "  1D norm(-4.5) = %.4f%n", vectorMath.norm(-4.5));
        System.out.printf(Locale.US, "  2D norm(3.0, 4.0) = %.4f%n", vectorMath.norm(3.0, 4.0));
        System.out.printf(Locale.US, "  Array norm([2.0, 3.0, 6.0]) = %.4f%n",
                vectorMath.norm(new double[]{2.0, 3.0, 6.0}));
        BinaryOperation[] operations = {new AddOp(), new MultiplyOp(), new HypotenuseOp()};
        for (BinaryOperation op : operations) {
            System.out.printf(Locale.US, "  %s.apply(3.0, 4.0) = %.4f%n",
                    op.getClass().getSimpleName(), op.apply(3.0, 4.0));
        }

        System.out.println("Перевірка 4 завдання");
        NotificationSender[] senders = {
                new EmailSender("student@duikt.edu.ua", "Звіт з ООП"),
                new SmsSender("+380671234567"),
                new TelegramBotSender("practice10_alerts")
        };
        broadcastAlert(senders, "Тривога: зафіксовано нестабільність у тестовому контурі системи моніторингу.");

        System.out.println("Перевірка 5 завдання");
        ShippingTariff[] tariffs = {
                new RoadTruckTariff(),
                new AirCargoTariff(),
                new RailFreightTariff()
        };
        ShippingTariff bestTariff = findCheapestTariff(tariffs, 250.0, 600.0);
        System.out.printf(Locale.US, "  Найвигідніший тариф (250 кг, 600 км): %s (%.2f грн)%n",
                bestTariff.getClass().getSimpleName(), bestTariff.calculateCost(250.0, 600.0));

        System.out.println("Перевірка 6 завдання");
        DifferentiableFunction[] functions = {
                new QuadraticParabola(2.0, 3.0, 1.0),
                new NaturalLogFunction(4.0),
                new ExponentialGrowth(1.5, 0.5)
        };
        for (DifferentiableFunction fn : functions) {
            System.out.printf(Locale.US, "  %-42s | f(2.0) = %10.4f | f'(2.0) = %10.4f%n",
                    fn, fn.f(2.0), fn.derivativeAt(2.0));
        }
        System.out.println("Перевірка 7 завдання");
        UiWidget[] pageElements = {
                new ButtonWidget("submitBtn", 140, 38, "Зберегти"),
                new TextInputWidget("nameInput", 240, 32, "Введіть ім'я"),
                new ProgressBarWidget("loadBar", 200, 18, 65)
        };
        System.out.println(buildHtmlPage(pageElements));

        System.out.println("Перевірка 8 завдання");
        IndustrialAsset[] workshopAssets = {
                new LinearDepreciationAsset("Токарний верстат", 150_000.0, 6),
                new DecliningBalanceAsset("Роботизований маніпулятор", 200_000.0, 5, 0.25)
        };
        System.out.printf(Locale.US, "  Сумарна залишкова вартість через 3 роки: %.2f грн%n",
                calculateTotalBookValue(workshopAssets, 3));


        System.out.println("Перевірка 9 завдання");
        Measurable[] measurableItems = {
                new BankVault(120.0),
                new HighwayRoute(450.0),
                new CpuCore(4.8)
        };
        System.out.printf(Locale.US, "  Середнє значення міри: %.2f%n", computeAverage(measurableItems));

        System.out.println("Перевірка 10 завдання");
        EnergyConvertible kinetic = new KineticBody(1000.0, 36.0);
        EnergyConvertible battery = new BatteryCell(5000.0);
        System.out.printf(Locale.US, "  KineticBody: %.2f Дж | %.6f кВт·год%n",
                kinetic.getEnergyJoules(), kinetic.getEnergyKwh());
        System.out.printf(Locale.US, "  BatteryCell: %.2f Дж | %.4f кВт·год%n",
                battery.getEnergyJoules(), battery.getEnergyKwh());

        System.out.println("Перевірка 11 завдання");
        AmphibiousRescueDrone rescueDrone = new AmphibiousRescueDrone("HydraWing-X", 1200.0, 150.0, "46.4825, 30.7233");
        testFlight(rescueDrone);
        testDiving(rescueDrone);
        logPosition(rescueDrone);

        System.out.println("Перевірка 12 завдання");
        DataValidator emailValidator = new EmailValidator();
        DataValidator numberValidator = new PositiveNumberValidator();
        System.out.println("  Email: " + emailValidator.validateOrDefault("bad-email", "default@mail.ua"));
        System.out.println("  Email ok: " + emailValidator.validateOrDefault("marat@duikt.edu.ua", "default@mail.ua"));
        System.out.println("  Number: " + numberValidator.validateOrDefault("-15", "1.0"));
        System.out.println("  Number ok: " + numberValidator.validateOrDefault("42.5", "1.0"));

        System.out.println("Перевірка 13 завдання");
        EmergencyBeacon beacon = new EmergencyBeacon();
        System.out.println("  " + beacon.emitAlert());

        System.out.println("Перевірка 14 завдання");
        BlockchainSmartContract contract = new EscrowSmartContract("ESC-777", "secret-key-123");
        System.out.println("  Підпис валідний: " + contract.verifySignature("secret-key-123"));
        System.out.println("  Виконання контракту: " + contract.executeContract(50_000.0));
        System.out.println("  Аудит: " + contract.getAuditTrail());

        System.out.println("Перевірка 15 завдання");
        Transformable2D[] transformables = {
                new BoundingBox(1.0, 2.0, 4.0, 6.0),
                new CircleRegion(0.0, 0.0, 5.0)
        };
        applyGlobalTransform(transformables, 3.0, -1.5, 2.0);
        for (Transformable2D item : transformables) {
            System.out.println("  " + item);
        }

        System.out.println("Перевірка 16 завдання");
        DataExportable[] records = {
                new StudentGradeRecord("Костін Марат", 11, 92.5),
                new WeatherObservation("Київ", -2.0, 81)
        };
        System.out.println("  JSON:");
        for (DataExportable rec : records) {
            System.out.println("    " + rec.toJson());
        }
        System.out.println("  CSV:");
        for (DataExportable rec : records) {
            System.out.println("    " + rec.toCsvRow());
        }
        System.out.println("Перевірка 17 завдання");
        Falcon falcon = new Falcon("Сокіл-балабан", 1.2, 240.0);
        EmperorPenguin penguin = new EmperorPenguin("Імператорський пінгвін", 32.0, 450.0);
        CargoPlane cargoPlane = new CargoPlane("An-124 Ruslan", 800.0);

        AbstractBird[] birds = {falcon, penguin};
        for (AbstractBird bird : birds) {
            System.out.printf(Locale.US, "  Птах %s: звук='%s'%n", bird.getSpecies(), bird.makeSound());
        }

        FlyableUnit[] flyers = {falcon, cargoPlane};
        for (FlyableUnit flyer : flyers) {
            System.out.printf(Locale.US, "  Літаючий об'єкт %s: швидкість=%.1f км/год%n",
                    flyer.getClass().getSimpleName(), flyer.getFlightSpeedKmh());
        }

        System.out.println("Перевірка 18 завдання");
        SmartLedChandelier chandelier = new SmartLedChandelier("Вітальня", "Lumia-Pro", true, 80, 60.0);
        SmartUnderfloorHeating floorHeating = new SmartUnderfloorHeating("Ванна", "WarmFloor-X", true, 24.0, 50.0);
        chandelier.setBrightness(90);
        floorHeating.setTargetTemperature(25.0);
        AbstractSmartAppliance[] appliances = {chandelier, floorHeating};
        double totalWatts = 0.0;
        for (AbstractSmartAppliance app : appliances) {
            totalWatts += app.getCurrentWatts();
        }
        System.out.printf(Locale.US, "  Сумарне енергоспоживання: %.1f Вт%n", totalWatts);

        System.out.println("Перевірка 19 завдання");
        TechGrowthStock growthStock = new TechGrowthStock("NVDA", 10, 4500.0);
        BlueChipStock blueChip = new BlueChipStock("KO", 20, 2400.0, 80.0);
        FixedTermDeposit deposit = new FixedTermDeposit("DEP-UAH", 1, 50_000.0, 0.14);
        growthStock.buy(5);
        AbstractFinancialInstrument[] portfolioItems = {growthStock, blueChip, deposit};
        double totalMarketValue = 0.0;
        for (AbstractFinancialInstrument item : portfolioItems) {
            totalMarketValue += item.getMarketValueUah();
            System.out.printf(Locale.US, "  %s (%s): вартість=%.2f грн%n",
                    item.getClass().getSimpleName(), item.getTicker(), item.getMarketValueUah());
        }
        System.out.printf(Locale.US, "  Сумарна ринкова вартість: %.2f грн | Дивіденди BlueChip: %.2f грн%n",
                totalMarketValue, blueChip.calculateAnnualDividend());
        System.out.println("Перевірка 20 завдання");
        Vec2D startVec = new Vec2D(3.0, 4.0);
        Rotation2DOperator rot = new Rotation2DOperator("Поворот 90°", 90.0);
        ProjectionXOperator proj = new ProjectionXOperator("Проєкція OX");
        Vec2D rotated = rot.transform(startVec);
        Vec2D restored = rot.inverseTransform(rotated);
        System.out.println("  Старт: " + startVec + " -> " + rot.getName() + ": " + rotated + " -> Зворотний: " + restored);
        System.out.println("  " + proj.getName() + ": " + proj.transform(startVec));

        System.out.println("Перевірка 21 завдання");
        ElectricCityBus bus = new ElectricCityBus("AA1234EK", 15_200.0, 45, 320.0);
        DieselDumpTruck truck = new DieselDumpTruck("BC9876TT", 84_000.0, 20.5);
        CargoPassengerVan van = new CargoPassengerVan("KA5544XX", 42_300.0, 1.5, 6);
        System.out.printf(Locale.US, "  %s: місць=%d, батарея=%.1f кВт·год%n",
                bus.getPlateNumber(), bus.getSeatCount(), bus.getBatteryCapacityKwh());
        System.out.printf(Locale.US, "  %s: вантажопідйомність=%.1f т%n",
                truck.getPlateNumber(), truck.getMaxPayloadTons());
        System.out.printf(Locale.US, "  %s: місць=%d, вантаж=%.1f т%n",
                van.getPlateNumber(), van.getSeatCount(), van.getMaxPayloadTons());

        System.out.println("Перевірка 22 завдання");
        HeavySniper sniper = new HeavySniper("Снайпер-1", 100, 800, 95);
        CombatMedic medic = new CombatMedic("Медик-1", 90, 40);
        PaladinCaptain paladin = new PaladinCaptain("Паладин", 180, 300, 60, 35);
        System.out.println("  " + sniper.getUnitName() + ": дальність=" + sniper.getAttackRange() + ", постріл=" + sniper.fireShot());
        System.out.println("  " + medic.getUnitName() + ": швидкість=" + medic.getMoveSpeed() + ", лікування=" + medic.healAlly());
        System.out.println("  " + paladin.getUnitName() + ": постріл=" + paladin.fireShot() + ", лікування=" + paladin.healAlly());

        System.out.println("Перевірка 23 завдання");
        ElectronicScale scale = new ElectronicScale("LAB-SC-01");
        GlassThermometer thermometer = new GlassThermometer("LAB-TH-02");
        scale.calibrate(100.0);
        System.out.println("  Самодіагностика ваг: " + scale.runSelfCheck());
        scale.performMeasurement();
        thermometer.performMeasurement();





    }
    public static String buildHtmlPage(UiWidget[] pageElements) {
        StringBuilder sb = new StringBuilder("<html><body>\n");
        if (pageElements != null) {
            for (UiWidget widget : pageElements) {
                if (widget != null) {
                    sb.append("  ").append(widget.renderHtml()).append("\n");
                }
            }
        }
        sb.append("</body></html>");
        return sb.toString();
    }

    public static double calculateTotalBookValue(IndustrialAsset[] assets, int years) {
        double total = 0.0;
        if (assets != null) {
            for (IndustrialAsset asset : assets) {
                if (asset != null) {
                    total += asset.getBookValueAfterYears(years);
                }
            }
        }
        return total;
    }


    public static void broadcastAlert(NotificationSender[] senders, String alertText) {
        if (senders == null) {
            return;
        }
        for (NotificationSender sender : senders) {
            if (sender != null) {
                System.out.println("  " + sender.send(alertText));
            }
        }
    }

    public static ShippingTariff findCheapestTariff(ShippingTariff[] tariffs, double weightKg, double distanceKm) {
        if (tariffs == null || tariffs.length == 0) {
            return null;
        }
        ShippingTariff best = null;
        double minCost = Double.POSITIVE_INFINITY;
        for (ShippingTariff tariff : tariffs) {
            if (tariff != null) {
                double cost = tariff.calculateCost(weightKg, distanceKm);
                if (cost < minCost) {
                    minCost = cost;
                    best = tariff;
                }
            }
        }
        return best;
    }

    public static double computeAverage(Measurable[] items) {
        if (items == null || items.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        int validCount = 0;
        for (Measurable item : items) {
            if (item != null) {
                sum += item.getMeasure();
                validCount++;
            }
        }
        return validCount == 0 ? 0.0 : sum / validCount;
    }

    public static void testFlight(Flyable f) {
        if (f != null) {
            f.takeOff();
        }
    }

    public static void testDiving(Swimmable s) {
        if (s != null) {
            s.dive(25.0);
        }
    }

    public static void logPosition(GpsTrackable g) {
        if (g != null) {
            System.out.println("    GPS координати: " + g.getCoordinates());
        }
    }
    public static void applyGlobalTransform(Transformable2D[] objects, double dx, double dy, double scaleFactor) {
        if (objects == null) {
            return;
        }
        for (Transformable2D obj : objects) {
            if (obj != null) {
                obj.translate(dx, dy);
                obj.scale(scaleFactor);
            }
        }
    }


}
