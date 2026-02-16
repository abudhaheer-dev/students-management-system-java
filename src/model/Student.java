package model;


public class Student {
     private  String Name;
     private int Age;
     private String Id;
     private String Class;
     public Student(){

     }

     public Student(String Name, int Age, String Id, String aClass) {
         this.Name = Name;
         this.Age = Age;
         this.Id = Id;
         this.Class = aClass;
     }

     public String getName() {
         return Name;
     }

     public int getAge() {
         return Age;
     }

     public String getId() {
         return Id;
     }


     public String getaClass() {
         return Class;
     }

     public void setName(String name) {
         Name = name;
     }

     public void setAge(int age) {
         Age = age;
     }

     public void setId(String id) {
         Id = id;
     }

     public void setClass(String aClass) {
         Class = aClass;
     }
 }
