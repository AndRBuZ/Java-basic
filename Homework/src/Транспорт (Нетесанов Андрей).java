abstract class Vehicle {}

interface HasWheel {}

interface HasPropeller {}

interface HasWing {}

interface CarriesCargo {}

class Airplane extends Vehicle implements HasWheel, HasPropeller, HasWing, CarriesCargo {}

class Helicopter extends Vehicle implements HasWheel, HasPropeller, CarriesCargo {}

class Boat extends Vehicle implements HasPropeller, CarriesCargo {}

class Tanker extends Vehicle implements HasPropeller, CarriesCargo {}

class Truck extends Vehicle implements HasWheel, CarriesCargo {}

class Taxi extends Vehicle implements HasWheel {}
