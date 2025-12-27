Java Setup Instructions
1. JDK Version Used

JDK 17 (Java SE 17)

You can download it from: https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html

2. Setting Up the Environment

Install JDK 17
Follow the installer instructions for your operating system.

Set JAVA_HOME environment variable

On Windows:

JAVA_HOME = C:\Program Files\Java\jdk-17
PATH = %JAVA_HOME%\bin;%PATH%


On Linux/macOS:

export JAVA_HOME=/usr/lib/jvm/jdk-17
export PATH=$JAVA_HOME/bin:$PATH


Verify Installation
Open a terminal or command prompt and type:

java -version


Expected output:

java version "17.0.x" 2021-09-14 LTS

3. Running a “Hello World” Program
   Step 1: Create a Java File

Create a file named HelloWorld.java with the following content:

public class HelloWorld {
public static void main(String[] args) {
System.out.println("Hello, World!");
}
}

Step 2: Compile the Program

Open a terminal in the folder where the file is saved and run:

javac HelloWorld.java


This will generate a file named HelloWorld.class (the bytecode).

Step 3: Run the Program

Run the program using:

java HelloWorld


Expected output:

Hello, World!

Optional Screenshot / Explanation

The javac command converts your Java code into bytecode (.class file).

The java command runs the bytecode using the JVM.

This demonstrates the “Write Once, Run Anywhere” concept because the same .class file can run on any machine with JDK 17 installed.