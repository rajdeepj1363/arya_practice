Factory design pattern:

1) Create an interface
2) Have multiple classes implement that interface and provide their implementation
3) Create a Factory class and create a getInstance method which accepts a String
4) based on the string value return respective object with new keyword
5) In main() method, use FactoryClass.getInstance("name") and typecast it and assign to suitable reference