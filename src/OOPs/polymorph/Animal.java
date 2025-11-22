package OOPs.polymorph;

class Animal {
     String name;

     Animal(String name) {
         this.name = name;
     }

     void sayHello() {
         System.out.println("Hello from " + name);
     }
}
