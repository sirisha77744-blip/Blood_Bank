package com.bloodbank.model;
public class Donor {
 private final int id; private final String name, age, gender, bloodGroup, phone, city;
 public Donor(int id,String name,String age,String gender,String bloodGroup,String phone,String city){this.id=id;this.name=name;this.age=age;this.gender=gender;this.bloodGroup=bloodGroup;this.phone=phone;this.city=city;}
 public int getId(){return id;} public String getName(){return name;} public String getAge(){return age;} public String getGender(){return gender;} public String getBloodGroup(){return bloodGroup;} public String getPhone(){return phone;} public String getCity(){return city;}
}
