package com.bloodbank.store;
import com.bloodbank.model.*; import java.util.*; import java.util.concurrent.CopyOnWriteArrayList; import java.util.concurrent.atomic.AtomicInteger;
public class Store {
 public static final List<Donor> donors=new CopyOnWriteArrayList<>();
 public static final List<BloodRequest> requests=new CopyOnWriteArrayList<>();
 public static final AtomicInteger donorIds=new AtomicInteger(1001), requestIds=new AtomicInteger(501);
 static { donors.add(new Donor(donorIds.getAndIncrement(),"Ravi Kumar","28","Male","O+","9876543210","Rajahmundry")); donors.add(new Donor(donorIds.getAndIncrement(),"Sita Devi","24","Female","A+","9876501234","Kakinada")); }
}
