# Simple Java Banking Simulation (Tabungan)

This project is a simple Java program that simulates a basic **savings account (tabungan)**.
It demonstrates fundamental **Object-Oriented Programming (OOP)** concepts such as:

* Classes and Objects
* Encapsulation
* Constructors
* Methods
* Basic conditional logic

## Project Structure

```
.
├── tabungan.java
└── testugas1.java
```

### 1. `tabungan.java`

This class represents a **savings account**.

#### Attributes

* `saldo` (private)

  * Stores the current balance of the account.
  * It is marked **private** so it cannot be accessed directly from outside the class.

#### Constructor

```java
public tabungan(int initsaldo)
```

Initializes the account with an **initial balance**.

#### Methods

`getSaldo()`

```java
public int getSaldo()
```

Returns the current account balance.

`SimpanUang()`

```java
public void simpanUang(int jumlah)
```

Adds money to the account balance.

`AmbilUang()`

```java
public boolean ambilUang(int jumlah)
```

Withdraws money from the account.

* Returns `true` if the withdrawal succeeds.
* Returns `false` if the balance is insufficient.

---

### 2. `testugas1.java`

This class contains the **main method** used to test the `tabungan` class.

The program performs the following actions:

1. Creates a savings account with an initial balance of **5000**.
2. Deposits **3000**.
3. Attempts to withdraw **6000**.
4. Deposits **3500**.
5. Withdraws **4000**.
6. Withdraws **1600**.
7. Deposits **2000**.
8. Displays the final balance.

---

## Example Output

```
Saldo awal : 5000
Jumlah uang yang disimpan : 3000
Jumlah uang yang diambil : 6000 ok
Jumlah uang yang disimpan : 3500
Jumlah uang yang diambil : 4000 ok
Jumlah uang yang diambil : 1600 ok
Jumlah uang yang disimpan : 2000
Saldo sekarang = 1900
```

---

## How to Compile and Run

### 1. Compile the program

```bash
javac tabungan.java testugas1.java
```

### 2. Run the program

```bash
java testugas1
```

---

## Concepts Demonstrated

This program demonstrates several basic Java programming concepts:

* **Encapsulation** using private variables
* **Constructors** for initializing objects
* **Method calls between classes**
* **Boolean return values** for operation success/failure
* **Basic object interaction**

---

## Author

Created as a simple Java practice project for learning **classes and objects**.
