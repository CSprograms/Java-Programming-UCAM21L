# Java Programming · UCAM21L

This course includes 98 faculty demonstrations and 98 student workouts. Each programming session has two of each. Start with a demonstration, try the corresponding workout from its README, then compare your solution with the Java source.

## Run an exercise

Install JDK 25 and check that both `java -version` and `javac -version` work. Open Command Prompt in the repository root. For example, to test a leap year, run

```bat
cd Workouts\S07W2
javac WorkoutS07W2.java
java WorkoutS07W2 2000
java WorkoutS07W2 1900
```

The first run prints `Leap` and the second prints `Not leap`. Each folder has a README.txt with the commands and expected results.

- In Sessions 2 and 3, edit the source values for the second case and recompile. Restore the original values when finished.
- From Session 4 onwards, supply the arguments shown in the README. Use the stated input format unless the problem asks for error handling.
- Compile each folder separately. Exercises can reuse class names. For packages, run the full compile command from the exercise folder.

## Check all workouts

With Python 3.9 or later and JDK 25 on PATH, run `python test_workouts.py` from the repository root. The runner uses temporary copies and compares the output of both cases for every workout with [workout-tests.json](workout-tests.json).

## Session index

The first two columns link to faculty examples. Each workout link opens the problem and its two tests. The matching Java solution is in the same folder.

### Unit I · Java fundamentals

| Demo 1 | Demo 2 | Workout 1 | Workout 2 |
|---|---|---|---|
| [S02D1](Demonstrations/S02D1) | [S02D2](Demonstrations/S02D2) | [S02W1 · Set a course name in the source. Print the label Course followed by a colon, a space and the name.](Workouts/S02W1/README.txt) | [S02W2 · Join two string literals with + across two source lines. Print one line without a space.](Workouts/S02W2/README.txt) |
| [S03D1](Demonstrations/S03D1) | [S03D2](Demonstrations/S03D2) | [S03W1 · Declare a boolean variable, assign a literal and print its value.](Workouts/S03W1/README.txt) | [S03W2 · Set a name and age in the source. Concatenate them with a colon and no spaces.](Workouts/S03W2/README.txt) |
| [S04D1](Demonstrations/S04D1) | [S04D2](Demonstrations/S04D2) | [S04W1 · Multiply three command-line integers](Workouts/S04W1/README.txt) | [S04W2 · Print total and mean of two marks](Workouts/S04W2/README.txt) |
| [S05D1](Demonstrations/S05D1) | [S05D2](Demonstrations/S05D2) | [S05W1 · Calculate simple interest P*r*t/100](Workouts/S05W1/README.txt) | [S05W2 · Widen an int to double and display it](Workouts/S05W2/README.txt) |
| [S06D1](Demonstrations/S06D1) | [S06D2](Demonstrations/S06D2) | [S06W1 · Use ternary operator to find the smaller of two integers](Workouts/S06W1/README.txt) | [S06W2 · Extract hundreds, tens and units of a three-digit number](Workouts/S06W2/README.txt) |
| [S07D1](Demonstrations/S07D1) | [S07D2](Demonstrations/S07D2) | [S07W1 · Determine whether a supplied integer is divisible by both 2 and 3, either 2 or 3, or neither; print both, either or neither (lowercase).](Workouts/S07W1/README.txt) | [S07W2 · Check leap year using divisibility by 4, 100 and 400](Workouts/S07W2/README.txt) |
| [S08D1](Demonstrations/S08D1) | [S08D2](Demonstrations/S08D2) | [S08W1 · Switch day number 1=Monday ... 7=Sunday; otherwise Invalid](Workouts/S08W1/README.txt) | [S08W2 · Classify triangle by equal sides (valid positive sides assumed)](Workouts/S08W2/README.txt) |
| [S09D1](Demonstrations/S09D1) | [S09D2](Demonstrations/S09D2) | [S09W1 · Print the first n Fibonacci numbers (space separated)](Workouts/S09W1/README.txt) | [S09W2 · Reverse a nonnegative integer using while](Workouts/S09W2/README.txt) |
| [S10D1](Demonstrations/S10D1) | [S10D2](Demonstrations/S10D2) | [S10W1 · Print multiplication table of x up to n, space separated](Workouts/S10W1/README.txt) | [S10W2 · Check primality using a loop and early break](Workouts/S10W2/README.txt) |

### Unit II · Classes and inheritance

| Demo 1 | Demo 2 | Workout 1 | Workout 2 |
|---|---|---|---|
| [S16D1](Demonstrations/S16D1) | [S16D2](Demonstrations/S16D2) | [S16W1 · Create a Circle class with radius and circumference (PI=3.14; two decimals)](Workouts/S16W1/README.txt) | [S16W2 · Define a TV class with channel and volume fields; create one object using two supplied values, then print both fields separated by a colon.](Workouts/S16W2/README.txt) |
| [S17D1](Demonstrations/S17D1) | [S17D2](Demonstrations/S17D2) | [S17W1 · Create two Box objects and print each volume (l w h per box)](Workouts/S17W1/README.txt) | [S17W2 · Create a Product object and change its price using setter](Workouts/S17W2/README.txt) |
| [S18D1](Demonstrations/S18D1) | [S18D2](Demonstrations/S18D2) | [S18W1 · Use a no-arg constructor with default balance 0, or one argument to set balance](Workouts/S18W1/README.txt) | [S18W2 · Initialize Time with hours and minutes; display total minutes](Workouts/S18W2/README.txt) |
| [S19D1](Demonstrations/S19D1) | [S19D2](Demonstrations/S19D2) | [S19W1 · Overload max for two and three integers](Workouts/S19W1/README.txt) | [S19W2 · Use this in constructor to initialize two dimensions; return perimeter](Workouts/S19W2/README.txt) |
| [S20D1](Demonstrations/S20D1) | [S20D2](Demonstrations/S20D2) | [S20W1 · Create static helper to convert Celsius to Fahrenheit (one decimal)](Workouts/S20W1/README.txt) | [S20W2 · Create a Circle class with static count and radius per object; construct one Circle per radius argument and print count followed by sum of radii.](Workouts/S20W2/README.txt) |
| [S21D1](Demonstrations/S21D1) | [S21D2](Demonstrations/S21D2) | [S21W1 · Extend Person with Student roll number and print both](Workouts/S21W1/README.txt) | [S21W2 · Extend Account with SavingsAccount interest at 5% (one decimal)](Workouts/S21W2/README.txt) |
| [S22D1](Demonstrations/S22D1) | [S22D2](Demonstrations/S22D2) | [S22W1 · Override Animal sound in Dog or Cat; use parent reference](Workouts/S22W1/README.txt) | [S22W2 · Create hierarchical inheritance: Square and Triangle perimeter (side s or a b c)](Workouts/S22W2/README.txt) |
| [S23D1](Demonstrations/S23D1) | [S23D2](Demonstrations/S23D2) | [S23W1 · Use a final class Tax with 10 percent rate; compute integer tax for multiples of 10](Workouts/S23W1/README.txt) | [S23W2 · Declare final instance field through constructor; display assigned ID](Workouts/S23W2/README.txt) |
| [S24D1](Demonstrations/S24D1) | [S24D2](Demonstrations/S24D2) | [S24W1 · Abstract Employee pay; hourly employee earns hours times rate](Workouts/S24W1/README.txt) | [S24W2 · Abstract Converter with implementations for minutes to seconds or hours to seconds](Workouts/S24W2/README.txt) |
| [S25D1](Demonstrations/S25D1) | [S25D2](Demonstrations/S25D2) | [S25W1 · Encapsulate nonnegative price with getter and validation; invalid leaves 0](Workouts/S25W1/README.txt) | [S25W2 · Declare a package-private method that returns triple input (same package)](Workouts/S25W2/README.txt) |

### Unit III · Arrays, strings and vectors

| Demo 1 | Demo 2 | Workout 1 | Workout 2 |
|---|---|---|---|
| [S31D1](Demonstrations/S31D1) | [S31D2](Demonstrations/S31D2) | [S31W1 · Count positive elements in an integer array](Workouts/S31W1/README.txt) | [S31W2 · Find arithmetic mean of nonempty integer array (one decimal)](Workouts/S31W2/README.txt) |
| [S32D1](Demonstrations/S32D1) | [S32D2](Demonstrations/S32D2) | [S32W1 · Find minimum value in a nonempty array](Workouts/S32W1/README.txt) | [S32W2 · Count occurrences of key; first argument key](Workouts/S32W2/README.txt) |
| [S33D1](Demonstrations/S33D1) | [S33D2](Demonstrations/S33D2) | [S33W1 · Add two 2x2 matrices (first four then second four values)](Workouts/S33W1/README.txt) | [S33W2 · Multiply two 2x2 matrices, row-major output](Workouts/S33W2/README.txt) |
| [S34D1](Demonstrations/S34D1) | [S34D2](Demonstrations/S34D2) | [S34W1 · Print last character of a nonempty string](Workouts/S34W1/README.txt) | [S34W2 · Find the first lexicographically smallest word among the command-line arguments, using compareTo (case-sensitive). Require at least one word.](Workouts/S34W2/README.txt) |
| [S35D1](Demonstrations/S35D1) | [S35D2](Demonstrations/S35D2) | [S35W1 · Replace every literal occurrence of old text with new text](Workouts/S35W1/README.txt) | [S35W2 · Compare two words ignoring case](Workouts/S35W2/README.txt) |
| [S36D1](Demonstrations/S36D1) | [S36D2](Demonstrations/S36D2) | [S36W1 · Insert a word at index 1 using StringBuffer](Workouts/S36W1/README.txt) | [S36W2 · Delete first character using StringBuffer](Workouts/S36W2/README.txt) |
| [S37D1](Demonstrations/S37D1) | [S37D2](Demonstrations/S37D2) | [S37W1 · Add integers to Vector and print last element](Workouts/S37W1/README.txt) | [S37W2 · Check whether Vector contains a word (first argument key)](Workouts/S37W2/README.txt) |
| [S38D1](Demonstrations/S38D1) | [S38D2](Demonstrations/S38D2) | [S38W1 · Count vowels in a word, case-insensitive](Workouts/S38W1/README.txt) | [S38W2 · Check whether string is palindrome (case-sensitive)](Workouts/S38W2/README.txt) |
| [S39D1](Demonstrations/S39D1) | [S39D2](Demonstrations/S39D2) | [S39W1 · Find first index of a word in Vector (arg0 key)](Workouts/S39W1/README.txt) | [S39W2 · Insert new word at index 0 (arg0 new word)](Workouts/S39W2/README.txt) |
| [S40D1](Demonstrations/S40D1) | [S40D2](Demonstrations/S40D2) | [S40W1 · Count strings of length at least three](Workouts/S40W1/README.txt) | [S40W2 · Find first exact match for search word (arg0 key)](Workouts/S40W2/README.txt) |

### Unit IV · Interfaces and packages

| Demo 1 | Demo 2 | Workout 1 | Workout 2 |
|---|---|---|---|
| [S46D1](Demonstrations/S46D1) | [S46D2](Demonstrations/S46D2) | [S46W1 · Define interface Edible with howToEat(); implement it in Apple and Chicken. For argument apple print Slice it; for chicken print Cook it.](Workouts/S46W1/README.txt) | [S46W2 · Define Area interface; implement for a rectangle](Workouts/S46W2/README.txt) |
| [S47D1](Demonstrations/S47D1) | [S47D2](Demonstrations/S47D2) | [S47W1 · Extend Shape interface with ColoredShape; print color and square area](Workouts/S47W1/README.txt) | [S47W2 · Implement Deposit and Withdraw interfaces; apply both to balance](Workouts/S47W2/README.txt) |
| [S48D1](Demonstrations/S48D1) | [S48D2](Demonstrations/S48D2) | [S48W1 · Use an interface reference to select Add or Subtract implementations](Workouts/S48W1/README.txt) | [S48W2 · Override default label method in an implementing class](Workouts/S48W2/README.txt) |
| [S49D1](Demonstrations/S49D1) | [S49D2](Demonstrations/S49D2) | [S49W1 · Use Math.sqrt for perfect squares (one decimal)](Workouts/S49W1/README.txt) | [S49W2 · Use java.util.Arrays.binarySearch to locate a key in a sorted integer array. First argument is the key; the remaining values are sorted distinct integers. Print the returned index (or the negative insertion-point encoding).](Workouts/S49W2/README.txt) |
| [S50D1](Demonstrations/S50D1) | [S50D2](Demonstrations/S50D2) | [S50W1 · Create package shapes with public Rectangle class; import and print area](Workouts/S50W1/README.txt) | [S50W2 · Create package finance with public Interest class; static method returns 10% of integer amount](Workouts/S50W2/README.txt) |
| [S51D1](Demonstrations/S51D1) | [S51D2](Demonstrations/S51D2) | [S51W1 · Import a public class from a package named school and print ID](Workouts/S51W1/README.txt) | [S51W2 · Use qualified name for java.util.Arrays.toString on input integers](Workouts/S51W2/README.txt) |
| [S52D1](Demonstrations/S52D1) | [S52D2](Demonstrations/S52D2) | [S52W1 · Create package college.staff; define public Staff class returning name](Workouts/S52W1/README.txt) | [S52W2 · Create package shop.stock; public Stock class returns doubled item count](Workouts/S52W2/README.txt) |
| [S53D1](Demonstrations/S53D1) | [S53D2](Demonstrations/S53D2) | [S53W1 · Create public subclass in a different package exposing protected parent value](Workouts/S53W1/README.txt) | [S53W2 · Use public setter and getter in a package class to reject negative balance](Workouts/S53W2/README.txt) |
| [S54D1](Demonstrations/S54D1) | [S54D2](Demonstrations/S54D2) | [S54W1 · Add public Cube class to package calc containing Square; compute cube](Workouts/S54W1/README.txt) | [S54W2 · Add public Tax class to existing finance package; return 5 percent (amount multiple of 20)](Workouts/S54W2/README.txt) |
| [S55D1](Demonstrations/S55D1) | [S55D2](Demonstrations/S55D2) | [S55W1 · Create package exam with Result class; pass if mark >= 40](Workouts/S55W1/README.txt) | [S55W2 · Create package geometry with area and perimeter classes, display both for rectangle](Workouts/S55W2/README.txt) |

### Unit V · Exceptions and threads

| Demo 1 | Demo 2 | Workout 1 | Workout 2 |
|---|---|---|---|
| [S61D1](Demonstrations/S61D1) | [S61D2](Demonstrations/S61D2) | [S61W1 · Distinguish valid integer input from nonnumeric input via try/catch](Workouts/S61W1/README.txt) | [S61W2 · Access fixed array (10,20,30) at input index; handle invalid index](Workouts/S61W2/README.txt) |
| [S62D1](Demonstrations/S62D1) | [S62D2](Demonstrations/S62D2) | [S62W1 · Divide integer arguments and print Error if divisor is zero](Workouts/S62W1/README.txt) | [S62W2 · Access array (5,10) and print Invalid for invalid index](Workouts/S62W2/README.txt) |
| [S63D1](Demonstrations/S63D1) | [S63D2](Demonstrations/S63D2) | [S63W1 · Catch bad integer and bad array index separately; array (10,20)](Workouts/S63W1/README.txt) | [S63W2 · Use multi-catch for bad integer or division by zero, print Invalid](Workouts/S63W2/README.txt) |
| [S64D1](Demonstrations/S64D1) | [S64D2](Demonstrations/S64D2) | [S64W1 · Define checked InvalidLengthException storing actual and required lengths. Raise it when the supplied word has fewer than 3 characters; print Too short: actual/3 or Accepted.](Workouts/S64W1/README.txt) | [S64W2 · Method declares throws Exception for a negative integer; caller catches it](Workouts/S64W2/README.txt) |
| [S65D1](Demonstrations/S65D1) | [S65D2](Demonstrations/S65D2) | [S65W1 · Start worker to print sum of two integers; join before exit](Workouts/S65W1/README.txt) | [S65W2 · Start and join the first worker before starting and joining the second](Workouts/S65W2/README.txt) |
| [S66D1](Demonstrations/S66D1) | [S66D2](Demonstrations/S66D2) | [S66W1 · Extend Thread to print even numbers from 2 to n](Workouts/S66W1/README.txt) | [S66W2 · Extend Thread to print reverse of text](Workouts/S66W2/README.txt) |
| [S67D1](Demonstrations/S67D1) | [S67D2](Demonstrations/S67D2) | [S67W1 · Implement Runnable to calculate factorial (0..10)](Workouts/S67W1/README.txt) | [S67W2 · Create Runnable worker printing odd numbers up to n](Workouts/S67W2/README.txt) |
| [S68D1](Demonstrations/S68D1) | [S68D2](Demonstrations/S68D2) | [S68W1 · Observe NEW and TERMINATED around a worker that prints square](Workouts/S68W1/README.txt) | [S68W2 · Wait for Runnable worker to print supplied message then main prints Completed](Workouts/S68W2/README.txt) |
| [S69D1](Demonstrations/S69D1) | [S69D2](Demonstrations/S69D2) | [S69W1 · Start sleeping worker; interrupt and report Cancelled (message supplied)](Workouts/S69W1/README.txt) | [S69W2 · Start and join each of two workers sequentially to print supplied numbers in order](Workouts/S69W2/README.txt) |
| [S70D1](Demonstrations/S70D1) | [S70D2](Demonstrations/S70D2) | [S70W1 · Catch arithmetic exception inside Runnable worker; join it](Workouts/S70W1/README.txt) | [S70W2 · Two workers each add 1 to shared synchronized counter n times; report final value](Workouts/S70W2/README.txt) |
