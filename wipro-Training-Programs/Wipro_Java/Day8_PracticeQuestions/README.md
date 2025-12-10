# Arithmetic Operations Using Multithreading in Java

## 📘 Problem Description
You are required to build a calculator using the concept of **multithreading** in Java.  
The calculator performs the following arithmetic operations:
- Sum  
- Difference  
- Product  
- Ratio  
- Power  

Each operation should be executed in a separate thread.

---

## 🧮 Input Format
The input consists of two integers, each on a separate line.

### Example:
```
6
8
```

---

## 🧾 Output Format
```
ARITHEMATIC OPERATIONS
SUM 14
DIFFERENCE -2
PRODUCT 48
RATIO 0
POWER 1679616.0
END OF A
```

---

## ⚙️ Implementation Details
- Each arithmetic operation runs on its **own thread**.
- The threads are executed sequentially using `join()` to ensure ordered output.
- The program starts by printing the title and ends with `"END OF A"`.

---

## 🚀 How to Run

1. Compile the Java file:
   ```bash
   javac ProgramLogic.java
   ```

2. Run the program:
   ```bash
   java ProgramLogic
   ```

3. Enter two integers when prompted (e.g., 6 and 8).

---

## 🧩 Example Run

**Input:**
```
6
8
```

**Output:**
```
ARITHEMATIC OPERATIONS
SUM 14
DIFFERENCE -2
PRODUCT 48
RATIO 0
POWER 1679616.0
END OF A
```

---

## 👨‍💻 Author
Created by *[Your Name]* — for the **Multithreading Arithmetic Operations** problem.
