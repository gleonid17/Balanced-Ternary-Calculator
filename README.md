# Balanced Ternary Calculator

A Java command-line calculator for working with balanced ternary numbers.

Balanced ternary is a base-3 number system that uses three digit values:

```text
1  =  1
0  =  0
N  = -1
```

Unlike normal ternary, balanced ternary can represent positive and negative numbers without a separate minus sign.



## Features

-   Convert decimal numbers to balanced ternary
    
-   Convert balanced ternary numbers to decimal
    
-   Addition
    
-   Subtraction
    
-   Multiplication
    
-   Division
    
-   Modulo
    
-   Negation
    
-   Memory storage
    
-   Interactive command-line calculator
    



## Example

```text
> 10 + 1N
11

> decimal 1NN
5

> ternary 42
1NNN0
```

## Balanced Ternary Examples

| Decimal | Balanced Ternary |
|----------|------------------|
| 0 | 0 |
| 1 | 1 |
| 2 | 1N |
| 3 | 10 |
| 4 | 11 |
| 5 | 1NN |
| -1 | N |
| -2 | N1 |
| -3 | N0 |


## Requirements

Java 8 or later. Verify with:

```bash
java -version
javac -version
```

### Installation

**Windows** — Download the JDK from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/) and run the installer.

**macOS**

```bash
brew install openjdk
```

**Ubuntu / Debian**

```bash
sudo apt update && sudo apt install default-jdk
```

**Fedora**

```bash
sudo dnf install java-latest-openjdk-devel
```

**Arch Linux**

```bash
sudo pacman -S jdk-openjdk
```


## Compilation

```bash
javac src/*.java
```


## Running

```bash
java -cp src Run
```





## Project Structure

```text
.
├── src/
│   ├── BalancedTernary.java
│   ├── Calculator.java
│   ├── Main.java
│   └── ...
│
├── README.md
├── LICENSE
└── .gitignore

```



## Concepts Demonstrated

-   Java programming
    
-   Custom number systems
    
-   Arithmetic logic
    
-   Parsing user input
    
-   Command-line interfaces
    
-   Object-oriented design
    

## Notes

This project was originally developed as a university programming assignment and later cleaned up for portfolio presentation.


## Author

George Leonidou



## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.