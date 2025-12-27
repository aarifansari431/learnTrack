JDK, JRE, JVM

JVM (Java Virtual Machine): This is the part of Java that actually runs your program. It reads the bytecode (more on that below) and executes it on your computer. Different computers have different JVMs, but they all understand the same Java bytecode.

JRE (Java Runtime Environment): This includes the JVM plus the libraries needed to run Java programs. If you just want to run Java programs, you need the JRE.

JDK (Java Development Kit): This is what programmers use to write Java programs. It includes the JRE plus tools like the compiler (javac) to turn your Java code into bytecode.

Bytecode

When you write a Java program and compile it, it doesn’t get converted directly into machine code. Instead, it becomes bytecode, which is a special set of instructions understood by the JVM. Bytecode is what allows Java programs to run on any computer that has a JVM.

Write Once, Run Anywhere

“Write once, run anywhere” means that you can write your Java program one time and it can run on any operating system or computer without changing the code. This works because Java programs are compiled into bytecode, and any computer with a compatible JVM can execute that bytecode. So the same program works on Windows, Linux, or Mac.