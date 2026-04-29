# Jenkins CI/CD Demo - Java Project

A clean Java + Maven project built to **demonstrate Jenkins CI/CD pipeline** to QA teams.

---

## 📁 Project Structure

```
jenkins-java-demo/
├── Jenkinsfile                          ← Pipeline definition (6 stages)
├── pom.xml                              ← Maven build config
├── README.md
└── src/
    ├── main/java/com/demo/
    │   ├── App.java                     ← Main entry point
    │   ├── Calculator.java              ← Business logic (math ops)
    │   └── StringUtils.java            ← Utility methods (string ops)
    └── test/java/com/demo/
        ├── CalculatorTest.java          ← 16 JUnit 5 tests
        └── StringUtilsTest.java        ← 10 JUnit 5 tests
```

---

## 🚀 Jenkins Pipeline Stages

| Stage | What Happens |
|---|---|
| **1. Checkout** | Pulls code from Git repository |
| **2. Build** | Compiles Java source (`mvn compile`) |
| **3. Test** | Runs all JUnit 5 tests (`mvn test`) + publishes XML results |
| **4. Code Quality** | Runs `mvn verify` lifecycle |
| **5. Package** | Creates runnable JAR (`mvn package`) |
| **6. Archive Reports** | Archives JAR + HTML test reports |

---

## 🛠️ Jenkins Setup Steps

### Step 1 — Install Jenkins
Download from https://www.jenkins.io/download/

### Step 2 — Install Required Plugins
Go to **Manage Jenkins → Plugins → Available** and install:
- `Git Plugin`
- `Maven Integration Plugin`
- `JUnit Plugin`
- `HTML Publisher Plugin`
- `Pipeline Plugin`

### Step 3 — Configure Tools
Go to **Manage Jenkins → Global Tool Configuration**:
- Add **JDK** → Name it `JDK_11`, point to your Java 11 home
- Add **Maven** → Name it `Maven_3.9`, auto-install or set path

### Step 4 — Push This Project to GitHub
```bash
git init
git add .
git commit -m "Initial commit - Jenkins demo project"
git remote add origin https://github.com/YOUR_USERNAME/jenkins-java-demo.git
git push -u origin main
```

### Step 5 — Create Jenkins Pipeline Job
1. Click **New Item**
2. Enter name: `jenkins-java-demo`
3. Select **Pipeline** → Click OK
4. Under **Pipeline** section:
   - Definition: `Pipeline script from SCM`
   - SCM: `Git`
   - Repository URL: your GitHub URL
   - Branch: `*/main`
   - Script Path: `Jenkinsfile`
5. Click **Save**

### Step 6 — Run the Build
- Click **Build Now**
- Watch the **Stage View** show each stage passing ✅
- Click a build → **Test Results** to see JUnit reports
- Click **Artifacts** to download the JAR

---

## ✅ Expected Test Results

```
Tests run: 26, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

---

## 💡 Demo Tips for QA

- **Break a test intentionally**: Change `assertEquals(8, calc.add(3, 5))` to `assertEquals(9, ...)` → push → watch Jenkins fail ❌
- **Fix it**: Revert the change → push → watch Jenkins go green ✅
- This shows the full **Red → Green** CI cycle!
