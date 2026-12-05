# JVM Basics

## JDK vs JRE vs JVM
- **JVM (Java Virtual Machine)**: An abstract computing machine that executes Java bytecode (`.class` files). It handles memory management (garbage collection) and translates bytecode into native machine instructions for the host operating system.
- **JRE (Java Runtime Environment)**: Everything needed to *run* a Java application — it includes the JVM plus the core Java standard libraries (such as `java.lang`, `java.util`, etc.).
- **JDK (Java Development Kit)**: Everything needed to *develop and run* Java applications — it includes the JRE plus development tools such as the compiler (`javac`), debugger (`jdb`), and archiver (`jar`).

## What Is Bytecode?
When you compile a `.java` source file using `javac`, the compiler does not produce OS-specific machine code. Instead, it produces platform-independent **bytecode** stored in `.class` files. Bytecode is an intermediate instruction set designed specifically for the JVM.

## "Write Once, Run Anywhere" (WORA)
Because Java compiles source code into standard bytecode rather than CPU-specific binary code, the same compiled `.class` or `.jar` files can run on Windows, macOS, or Linux without recompilation. Each operating system simply needs its own JVM implementation, which interprets or Just-In-Time (JIT) compiles that bytecode into native instructions at runtime.
