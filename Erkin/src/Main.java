// Класс Героя
class Hero {
    // Приватные поля
    private int health;
    private int damage;
    private String superpower;

    // Первый конструктор (все поля)
    public Hero(int health, int damage, String superpower) {
        this.health = health;
        this.damage = damage;
        this.superpower = superpower;
    }

    // Второй конструктор (только здоровье и урон)
    public Hero(int health, int damage) {
        this.health = health;
        this.damage = damage;
        this.superpower = "Нет суперспособности";
    }

    // Геттеры для всех полей
    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    public String getSuperpower() {
        return superpower;
    }
}

// Класс Босса
class Boss {
    // Приватные поля
    private int health;
    private int damage;
    private String defenseType;

    // Геттеры и сеттеры для всех полей
    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public String getDefenseType() {
        return defenseType;
    }

    public void setDefenseType(String defenseType) {
        this.defenseType = defenseType;
    }
}

// Главный класс
public class Main {
    public static void main(String[] args) {
        // Создаю экземпляр босса
        Boss boss = new Boss();

        // Задаю свойства боссу
        boss.setHealth(1000);
        boss.setDamage(50);
        boss.setDefenseType("Броня");

        // Распечатываю информацию о боссе
        System.out.println("=== ИНФОРМАЦИЯ О БОССЕ ===");
        System.out.println("Здоровье: " + boss.getHealth());
        System.out.println("Урон: " + boss.getDamage());
        System.out.println("Тип защиты: " + boss.getDefenseType());
        System.out.println();

        // Вызываю метод createHeroes и получаю массив героев
        Hero[] heroes = createHeroes();

        // Распечатываю информацию о всех героях через цикл
        System.out.println("=== ИНФОРМАЦИЯ О ГЕРОЯХ ===");
        for (int i = 0; i < heroes.length; i++) {
            System.out.println("Герой " + (i + 1) + ":");
            System.out.println("  Здоровье: " + heroes[i].getHealth());
            System.out.println("  Урон: " + heroes[i].getDamage());
            System.out.println("  Суперспособность: " + heroes[i].getSuperpower());
            System.out.println();
        }
    }

    // Метод создания героев
    public static Hero[] createHeroes() {
        // Создаем 3х героев с разными конструкторами
        Hero hero1 = new Hero(100, 20, "Невидимость");
        Hero hero2 = new Hero(120, 25);
        Hero hero3 = new Hero(80, 30, "Летание");

        // Помещаем героев в массив
        Hero[] heroes = {hero1, hero2, hero3};

        // Возвращаю массив
        return heroes;
    }
}