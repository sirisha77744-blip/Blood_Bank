package com.bloodbank.model;
public class BloodRequest {
 private final int id; private final String patient, hospital, bloodGroup, units, phone; private String status="Pending";
 public BloodRequest(int id,String patient,String hospital,String bloodGroup,String units,String phone){this.id=id;this.patient=patient;this.hospital=hospital;this.bloodGroup=bloodGroup;this.units=units;this.phone=phone;}
 public int getId(){return id;} public String getPatient(){return patient;} public String getHospital(){return hospital;} public String getBloodGroup(){return bloodGroup;} public String getUnits(){return units;} public String getPhone(){return phone;} public String getStatus(){return status;} public void setStatus(String s){status=s;}
}
