# OOP Assignment

## Tujuan
Kumpulan program Java untuk latihan pemrograman berorientasi objek:
notifikasi e-commerce, payroll, stasiun pengisian EV, payment gateway, dan smart door lock.

## Tools
- Java JDK (27.0.1.0.3)
- IntelliJ IDEA (Terminal: PowerShell)
- Git dan GitHub

## Struktur Folder
```
OOP-Assignment-Github/
├── src/
│   ├── ECommerceNotification.java
│   ├── EPayrollandMSystem.java
│   ├── EVChargingStation.java
│   ├── PaymentGateway.java
│   └── SmartDoorLock.java
├── screenshots/
├── .gitignore
└── README.md
```

## Prerequisites
- JDK terinstal (`27.0.1.0.3`)
- Git terinstal (`2.56.1.windows.1`)

## Instalasi
Jalankan di terminal IntelliJ (PowerShell):
```powershell
git clone https://github.com/muhsinmuhsin335-hub/OOP-Assignment-Github.git
cd OOP-Assignment-Github
```

## Cara Menjalankan
Compile semua file dari root repository:
```powershell
javac -d out (Get-ChildItem src -Filter *.java).FullName
```

Jalankan masing-masing program:
```powershell
java -cp out org.example.OOPAssignment.ECommerceNotification
java -cp out org.example.OOPAssignment.EPayrollandMSystem
java -cp out org.example.OOPAssignment.EVChargingStation
java -cp out org.example.OOPAssignment.PaymentGateway
java -cp out org.example.OOPAssignment.SmartDoorLock
```

## Contoh Hasil Pengujian
![ECommerceNotification](screenshots/hasilecommerce.png)
![EPayrollandMSystem](screenshots/hasilpayroll.png)
![EVChargingStation](screenshots/hasilevcharging.png)
![PaymentGateway](screenshots/hasilpayment.png)
![SmartDoorLock](screenshots/hasildoorlock.png)