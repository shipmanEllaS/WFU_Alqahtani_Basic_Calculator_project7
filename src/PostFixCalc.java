import java.util.Scanner;

public class PostFixCalc {

    public static Integer EvaluatePostFix(String exp) {
        //EXCEPTION TESTING
        if (exp.isEmpty()) {        //String has content
            System.out.println("Expression is empty!");
            System.exit(1);
        }

        char currChar = ' ';      //String contains no foreign characters
        boolean hasNum1 = false;
        boolean hasNum2 = false;
        boolean hasOperator = false;
        for (int i = 0; i < exp.length(); i++) {
            currChar = exp.charAt(i);
            if (!Character.isDigit(currChar)) {
                if (precedence(currChar) == -1) {       //Operator is valid
                    System.out.println("Expression contains an invalid operator: " + currChar);
                    System.exit(1);
                } else {
                    hasOperator = true;
                }
            } else {        //Has at least two numbers
                if (!hasNum1) {
                    hasNum1 = true;
                } else {
                    hasNum2 = true;
                }
            }
        }
        if (!hasNum1 || !hasNum2) {      //String contains at least one number and valid operator
            System.out.println("Your expression contains an insufficient amount of numbers!");
            System.exit(1);
        } else if (!hasOperator) {
            System.out.println("Your expression contains no operators!");
            System.exit(1);
        }

        //After check, move to calculations
        Stack<Integer> nums = new Stack<>();
        Integer num1;
        Integer num2;

        for (int i = 0; i <= exp.length() - 1; i++) {
            currChar = exp.charAt(i);
            if (Character.isDigit(currChar)) {
                nums.push(Character.getNumericValue(currChar));
            } else {
                num1 = nums.pop();
                num2 = nums.pop();
                switch (currChar) {
                    case '*':
                        nums.push(num1 * num2);
                        break;
                    case '/':
                        nums.push(num2 / num1);
                        break;
                    case '+':
                        nums.push(num1 + num2);
                        break;
                    case '-':
                        nums.push(num2 - num1);
                        break;
                    default:
                        System.out.println("Unable to perform operation");
                        System.exit(1);
                        break;
                }
            }
        }
        return nums.pop();
    }

    // A utility function to return the precedence of a given operator
    static int precedence(Character ch) {
        switch (ch)
        {
            case '+':
            case '-':
                return 1;

            case '*':
            case '/':
                return 2;

        }
        return -1;
    }

    public static String InfixToPostfix(String exp) {
        String output = "";
        Stack<Character> chars = new Stack<>();
        char currChar;
        //Stack<Character> tempOperators = new Stack<>();
        char checkChar;
        for (int i = 0; i < exp.length(); i++) {

            currChar = exp.charAt(i);
            if (Character.isDigit(currChar)) {              //Digit
                output += currChar;
            } else if (currChar == '(') {                   //Left parenthesis
                chars.push(currChar);
            } else if (currChar == ')') {                   //Right parenthesis
                while (currChar != '(') {
                    if (chars.isEmpty()) {                  //Unmatched parenthesis, stop
                        System.out.println("You have mismatched parenthesis in your expression!");
                        System.exit(1);
                    }
                    if (currChar != ')') {
                        output += currChar;
                    }
                    currChar = chars.pop();
                }
            } else if (precedence(currChar) != -1) {        //A valid operator
                if (chars.isEmpty()) { chars.push(currChar);}
                else {
                    checkChar = chars.pop();
                    if (precedence(currChar) > precedence(checkChar)) {
                        chars.push(checkChar);
                        chars.push(currChar);
                    } else if (precedence(currChar) <= precedence(checkChar)) {
                        boolean checkStackForPrecedence = true;
                        while (checkStackForPrecedence) {
                            if (chars.isEmpty()) {
                                if (checkChar == '(') { chars.push(checkChar); }
                                chars.push(currChar);
                                checkStackForPrecedence = false;
                            }
                            if (checkStackForPrecedence && checkChar !='(' &&
                                    precedence(currChar) <= precedence(checkChar)) {
                                output += checkChar;
                                checkChar = chars.pop();
                            } else if (checkStackForPrecedence){
                                chars.push(checkChar);
                                chars.push(currChar);
                                checkStackForPrecedence = false;
                            }
                        }
                    }
                }
            } else {                                        //Character is not valid, stop
                System.out.println("There is an invalid character in your expression: " + currChar);
                System.exit(1);
            }
        }

        while (!chars.isEmpty()) {
            currChar = chars.pop();
            if (currChar != '(' && currChar != ')') {
                output += currChar;
            }

        }
        return output;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter Infix Expression: ");
        String InFixExpression = input.nextLine();

        String PostFixExpression = InfixToPostfix((InFixExpression));
        System.out.println(PostFixExpression);

        Integer result = EvaluatePostFix(PostFixExpression);
        System.out.println(result);

    }
}
