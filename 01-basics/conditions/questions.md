# Conditions: Practice Questions

### Q1. `Q01AgeCheck`
- [x] Take a user's age as input. Print "Adult" if it is 18 or more, otherwise print "Minor" (`if` and `else`).

### Q2. `Q02EvenOdd`
- [x] Take an integer as input and print whether it is even or odd.

### Q3. `Q03PositiveNegative`
- [x] Take a number as input and print whether it is positive, negative or zero (`if`, `else if`, `else`).

### Q4. `Q04LargestOfTwo`
- [x] Take two numbers as input and print the larger one. Handle the case when they are equal.

### Q5. `Q05LargestOfThree`
- [x] Take three numbers as input and print the largest using `if` and `else if`.

### Q6. `Q06GradeCalculator`
- [ ] Take marks (0 to 100) as input and print the grade: 90+ is A, 80+ is B, 70+ is C, 60+ is D, below 60 is F. Think about the order of conditions.

### Q7. `Q07InvalidMarks`
- [ ] Extend Q06: if marks are below 0 or above 100, print "Invalid marks" using `||`.

### Q8. `Q08VotingEligibility`
- [ ] Take age and citizenship (`true` or `false`) as input. Print "Eligible" only if the person is 18 or more **and** a citizen (`&&`).

### Q9. `Q09LeapYear`
- [ ] Take a year as input and check if it is a leap year. Use `%`, `&&` and `||` together.

### Q10. `Q10VowelOrConsonant`
- [ ] Take a letter as input and print whether it is a vowel or a consonant. Handle both upper and lower case.

### Q11. `Q11DivisibleBy`
- [ ] Take a number as input and check if it is divisible by both 3 and 5, only 3, only 5, or neither.

### Q12. `Q12NestedIf`
- [ ] Take a number as input. If it is positive, check inside if it is even or odd (nested `if`). If not positive, print "Not positive".

### Q13. `Q13LoginCheck`
- [ ] Store a correct username and password in variables. Take both as input and print "Login successful" or "Wrong username or password". Compare strings with `equals()`.

### Q14. `Q14StringEquals`
- [ ] Compare two `String` values using `==` and using `equals()`. Create them with `new String("hi")` to see the difference, and explain why `==` can be wrong.

### Q15. `Q15IgnoreCase`
- [ ] Take a word as input and check if it equals "Java", ignoring case (`equalsIgnoreCase`).

### Q16. `Q16AssignVsEquals`
- [ ] Write `if (x = 5)` by mistake and read the compiler error. Then fix it with `==`. Why does Java reject this, but some other languages allow it?

### Q17. `Q17ShortCircuit`
- [ ] Prove that `&&` and `||` short-circuit. Use `a != 0 && 10 / a > 1` with `a = 0` and explain why there is no crash. Then swap the order and see what happens.

### Q18. `Q18NotOperator`
- [ ] Use `!` to check that a number is **not** in the range 1 to 10.

### Q19. `Q19TriangleType`
- [ ] Take three sides as input. Print equilateral, isosceles or scalene. Check first whether they can form a triangle (sum of any two sides is greater than the third).

### Q20. `Q20SwitchDay`
- [ ] Take a number from 1 to 7 as input and print the day name using an old-style `switch` with `break`. Use `default` for invalid numbers.

### Q21. `Q21SwitchFallthrough`
- [ ] Remove one `break` from your switch in Q20 and see what happens. Explain fall-through. Then use it on purpose to print "Weekday" for 1 to 5 and "Weekend" for 6 and 7.

### Q22. `Q22SwitchString`
- [ ] Take a command as input ("start", "stop" or "pause") and print a message for each, using `switch` on a `String`.

### Q23. `Q23SimpleCalculator`
- [ ] Take two numbers and an operator (`+`, `-`, `*`, `/`) as input and print the result using `switch` on a `char`. Handle division by zero.

### Q24. `Q24SwitchArrow`
- [ ] Rewrite Q20 using the new arrow syntax (`case 1 -> ...`). What is different from the old style?

### Q25. `Q25SwitchExpression`
- [ ] Use a `switch` **expression** that returns a value: take a month number and give the number of days in it (ignore leap years). Use `yield` or arrow style, and group cases like `case 4, 6, 9, 11 ->`.

### Q26. `Q26TernaryOperator`
- [ ] Rewrite Q02 (even or odd) using the ternary operator `condition ? a : b`. Then find the larger of two numbers with one ternary.

### Q27. `Q27NestedTernary`
- [ ] Write the grade program (Q06) with nested ternary operators. Compare it with the `if` version and say which is easier to read.

### Q28. `Q28DanglingElse`
- [ ] Write an `if` without braces `{ }` and add an `else` that you think belongs to it. Then add braces and compare. Why should you always use braces?

### Q29. `Q29FloatCompare`
- [ ] Check if `0.1 + 0.2 == 0.3` in Java. Explain the result, then compare with a small tolerance using `Math.abs(a - b) < 0.0001`.

### Q30. `Q30BmiCalculator`
- [ ] Take weight (kg) and height (m) as input, calculate BMI and print the category (underweight, normal, overweight, obese).

### Q31. `Q31ElectricityBill`
- [ ] Take units used as input and calculate the bill with slabs: first 100 units at 5 rupees, next 100 at 7 rupees, and above 200 at 10 rupees.

### Q32. `Q32ATMWithdrawal`
- [ ] Store a balance in a variable. Take a withdrawal amount as input. Print the new balance, or "Insufficient balance", or "Amount must be a multiple of 100".

### Q33. `Q33PatternMatching`
- [ ] Declare `Object obj = "Hello";` and use `if (obj instanceof String s)` to print its length. Change `obj` to an `Integer` and check the other branch.

### Q34. `Q34SeparateIfs`
- [ ] Write the grade program (Q6) with separate `if` statements instead of `else if`. Run it with marks 95 and explain why the output is wrong.

### Q35. `Q35NullCheck`
- [ ] Set `String s = null;`. Call `s.equals("Java")` and read the `NullPointerException`. Then fix it with `"Java".equals(s)` and `s != null`.

### Q36. `Q36CharCheck`
- [ ] Take a character as input and print whether it is an uppercase letter, lowercase letter, digit or special symbol. Use character comparison like `ch >= 'A' && ch <= 'Z'`.

### Q37. `Q37SwitchEnum`
- [ ] Create `enum Day { MON, TUE, WED }` and use a `switch` on it. Check that the compiler complains if a case is missing in a switch expression.

### Q38. `Q38SwitchPatterns`
- [ ] Use a Java 21 pattern `switch` on an `Object`: `case Integer i -> ...`, `case String s -> ...`, `default -> ...`.
