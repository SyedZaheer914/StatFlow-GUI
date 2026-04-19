# StatFlow GUI: Grouped Data Statistical Analysis

StatFlow is a robust **Java Swing** application designed for statistical computation of grouped data. It simplifies the calculation of central tendencies and dispersion metrics through an intuitive graphical interface.

---

## 📊 Interface & Visuals
The following screenshots demonstrate the application workflow (located in the `/results` directory):

### 1. Application Dashboard
The main interface allows for dynamic interaction and real-time data entry.

![Main Interface](./results/AppInterface.png)

### 2. Dynamic Input Generation
Users can specify the number of groups, and the application dynamically generates the corresponding input fields in a `JTable`.

![Creating Fields](./results/CreatingFields.png)

### 3. Statistical Calculations
The application computes complex statistical metrics instantly upon data submission.

![Calculation Results](./results/Calculations.png)

---

## 🚀 Key Features
* **Core Statistics:** Automated calculation of **Mean, Median, Mode, and Standard Deviation**.
* **Skewness Analysis:** Computes **Bowley’s Skewness (Skb)** to determine data distribution symmetry.
* **Dynamic UI:** Real-time generation of input rows based on user requirements.
* **Data Visualization:** Utilizes `JTable` for organized data entry and display.

## 📂 Project Structure
* **`src/javaGuiApp/`**: Contains the Java source code (`StatsGUI.java`).
* **`results/`**: Directory containing application screenshots and UI demos.
* **`.gitignore`**: Configured to exclude compiled `.class` files and IDE metadata.

## 🛠️ How to Run
### Prerequisites
* **JDK 8** or higher installed on your system.

### Compilation & Execution
1. **Clone the repository:**
   ```bash
   git clone https://github.com/YOUR_USERNAME/StatFlow-GUI.git
   cd src
   javac javaGuiApp/StatsGUI.java
   java javaGuiApp.StatsGUI
## 🔬 Methodology:
* Bowley's SkewnessStatFlow calculates skewness using the formula:
* $$Sk_b = \frac{Q_3 + Q_1 - 2Q_2}{Q_3 - Q_1}$$
* This provides a measure of the asymmetry of the grouped frequency distribution.
