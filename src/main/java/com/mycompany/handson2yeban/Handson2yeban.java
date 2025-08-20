
package com.mycompany.handson2yeban;
import java.util.ArrayList;
import java.util.*;
import java.util.HashMap;





public class Handson2yeban {
    public static User currentuser;
    public static ArrayList<User> userlist = new ArrayList<User>();
    public static ArrayList<patient> patientlist = new ArrayList<>();
    public static ArrayList<Doctor> doctorList = new ArrayList<>();
    public static Map<String, Map<String, patient>> accountRoomAssignments = new HashMap<>();
    public static ArrayList<Appointment> appointmentlist = new ArrayList<>();
    
    public static Doctor drSarah = new Doctor("Dr. Sarah Mitchell");
    public static Doctor drEmily = new Doctor("Dr. Emily Harper");
    public static Doctor drJames = new Doctor("Dr. James Reynolds");
    public static Doctor drMichael = new Doctor("Dr. Michael Thompson");
    public static List<DoneLog> doneLogs = new ArrayList<>();
    public static List<roompay> roompaylist = new ArrayList<>();
    public static List<InventoryItem> itemlist = new ArrayList<>();
    


    
    
    public static class User {
        private String username;
        private String password;
        private String fullname;
        private String role;

        public User(String username, String password, String fullname, String role) {
            this.username = username;
            this.password = password;
            this.fullname = fullname;
            this.role = role;
        }

        public String getUsername() { return username; }
        public String getPassword() { return password; }
        public String getFullname() { return fullname; }
        public String getRole() { return role; }

        String getrole() {
            throw new UnsupportedOperationException("Not supported yet."); 
        }
    }
     public static class patient{
        public String name;
        public int age;
        public String gender;
        public String contact;
        public String address;

        public patient(String name, int age, String gender, String contact, String address) {
            this.name = name;
            this.age = age;
            this.gender = gender;
            this.contact = contact;
            this.address = address;
         
        }
        public String getName() { return name; }
        public int getAge() { return age; }
        public String getGender() { return gender; }
        public String getContact() { return contact; }
        public String getAddress() { return address; }
        
  
     }
    public static class Doctor {
        public String name;
        private boolean available;
        public String schedule;
        

        public Doctor(String name) {
            this.name = name;
            this.available = false;
            this.schedule = "";
        }
        @Override
        public String toString() {return name;}
        public String getName() { return name; }
        public boolean isAvailable() { return available; }
        public void setAvailable(boolean available) { this.available = available; }
        public String getSchedule() { return schedule; }
        public void setSchedule(String schedule) { this.schedule = schedule; }
        
        
        

        
    }
    
    public static class work {  
        public static Boolean admin =false;
        public static Boolean doctor =false;
        public static Boolean nurse =false;
        public static Boolean pharmacist =false;
        public static Boolean billing =false;
        
    }
    
    public static class Appointment {
    public Handson2yeban.patient patient;
    public Handson2yeban.Doctor doctor;
    public String datetime;
    
    public String reason;
     public Appointment(Handson2yeban.patient patient, Handson2yeban.Doctor doctor,String datetime, String reason) {
        this.patient = patient;
        this.doctor = doctor;
        this.datetime = datetime;
        
        this.reason = reason;
    }


    public Handson2yeban.patient getPatient() { return patient; }
    public Handson2yeban.Doctor getDoctor() { return doctor; }
    public String getDatetime() { return datetime; }
    public String getReason() { return reason; }
    
    }
    
    public static class DoneLog {
        private final String label = "Appointments";
        private final String patientName;
        private final Doctor doctor;

        public DoneLog(String patientName, Doctor doctor) {
            this.patientName = patientName;
            this.doctor = doctor;
        }

        public String getLabel() {
            return label;
        }

        public String getPatientName() {
            return patientName;
        }
        public Doctor getDoctor() {
        return doctor;
        }
    }
    
    public static class roompay {
        private final String label = "Room";
        private final String patientName;
        private final String roomNumber;
        
        public roompay(String patientName, String roomNumber) {
            this.patientName = patientName;
            this.roomNumber = roomNumber;
        }
         public String getLabel() {
            return label;
        }

        public String getPatientName() {
            return patientName;
        }
        public String getroomNumber() {
        return roomNumber;
        }
    
    }
    
    public static class InventoryItem {
    private String name;
    private int quantity;
    private double price;

    public InventoryItem(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
    public void setQuantity(int quantity) {
    this.quantity = quantity;
    }

    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    }

    
    public static void initializeInventory() {
    itemlist.add(new InventoryItem("Paracetamol", 60, 8.50));
    itemlist.add(new InventoryItem("Ibuprofen", 60, 15.00));
    itemlist.add(new InventoryItem("Loperamide", 60, 8.50));
    itemlist.add(new InventoryItem("Mebendazole", 60, 20.00));
    itemlist.add(new InventoryItem("Cetirizine", 60, 10.00));
    itemlist.add(new InventoryItem("Loratadine", 60, 15.00));
    itemlist.add(new InventoryItem("Salbutamol", 60, 250.00));
    itemlist.add(new InventoryItem("Antacids", 60, 35.00));
    itemlist.add(new InventoryItem("Enervon", 60, 10.00));
    itemlist.add(new InventoryItem("Immunpro", 60, 12.00));
    }



    

        
        
        
    

    static {
        Handson2yeban.initializeInventory();
        userlist.add(new User("admin", "admin123", "Administrator", "Admin"));
        doctorList.add(new Doctor("Dr. Sarah Mitchell"));
        doctorList.add(new Doctor("Dr. Emily Harper"));
        doctorList.add(new Doctor("Dr. James Reynolds"));
        doctorList.add(new Doctor("Dr. Michael Thompson"));
        Boolean asdf =true;
        //Boolean admin =false;
        //Boolean doctor =false;
        //Boolean nurse =false;
        //Boolean pharmacist =false;
        //Boolean billing =false;
        
    }
        
     
   
    public static void main(String[] args) {
        
    }
    }

