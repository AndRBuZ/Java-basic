abstract class Animal {}

abstract class Mammal extends Animal {
    public String spine() {
        return "Has a spine";
    }
}

interface Swimable {
    default String swim() {
        return "Swim";
    }
}

interface HasFur {
    default String fur() { return "Has a fur"; }
}

class Fish extends Animal implements Swimable {}

class Cat extends Mammal implements HasFur {}

class Bear extends Mammal implements HasFur {}

class Whale extends Mammal implements Swimable {}
