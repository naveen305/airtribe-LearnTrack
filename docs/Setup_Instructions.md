# Setup Instructions

## 1. JDK Installation
- **Recommended JDK**: Java 17 LTS or later (e.g., OpenJDK / Temurin / Oracle JDK).
- Verify your installation in the terminal:
  ```bash
  java -version
  javac -version
  ```

## 2. Hello World Verification
To confirm the compiler (`javac`) and runtime (`java`) are configured properly:

1. Create a file `HelloWorld.java`:
   ```java
   public class HelloWorld {
       public static void main(String[] args) {
           System.out.println("Hello, LearnTrack!");
       }
   }
   ```
2. Compile it to bytecode:
   ```bash
   javac HelloWorld.java
   ```
3. Run the compiled `.class` file:
   ```bash
   java HelloWorld
   ```
   Expected output:
   ```text
   Hello, LearnTrack!
   ```

## 3. Compiling and Running LearnTrack
From the project root directory:

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.learntrack.ui.Main
```
