import java.util.Scanner;

public class MatrixOperations {
  static double [][] mata = {{1, 2}, {3, 4}};
  static double [][] matb = {{1, 2}, {3, 4}};
  static boolean operationStarted = false;
  static String placeholder = " ";
  static int nested;
  static int d;
  static double num1 = 0.0;
  static double num2 = 0.0;
  static double num3 = 0.0;
  static double num4 = 0.0;
  static double num5 = 0.0;
  static double num6 = 0.0;
  static double num7 = 0.0;
  static double num8 = 0.0;
  static int counter;
  static String tempB;
  static double tempA = 0.0;

  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.println("Welcome to MatrixOperations.java! This java program calculates some basic 2 dimensional matrix operations!");
    System.out.println(MatrixPrint(mata));
    System.out.println("Here is an example of a 2 dimensional matrix, 4 numbers, 2 rows, 2 columns, simple enough right?");
    System.out.println("Try and input your own matrix!, we'll need two for this program to work.");

    for(nested=0; nested<2; nested++){
      for(d=1; d<5; d++){
        if (nested == 0 && d == 1){
          System.out.println(MatrixPrint(mata));
          System.out.println("Enter a value for the number " + d + " corresponding to the same number on the matrix above!, this is for matrix A");
        } else if (nested == 1 && d == 1){
          System.out.println("Now we can move on to assigning the second matrix's values!");
          System.out.println(MatrixPrint(matb));
          System.out.println("Enter a value for the number " + d + " corresponding to the same number on the SECOND matrix above!, this is for matrix B");
        } else if (nested == 0 && d > 1){
          System.out.println("Enter a value for the number " + d + " corresponding to the same number on the matrix above!, this is for matrix A");
        } else if (nested == 1 && d > 1){
          System.out.println("Enter a value for the number " + d + " corresponding to the same number on the SECOND matrix above!, this is for matrix B");
        }

        // Input validation loop
        while(true){
          String inputStr = scanner.next();
          if(isDouble(inputStr)){
            tempA = Double.parseDouble(inputStr);
            break;
          } else {
            System.out.println("Input must be an integer or a decimal, please try again");
          }
        }

        MatrixAssign(nested, d);
      }
      System.out.println("Great, now that we have those values, we have two matrices, matrix A, and matrix B");
    }

    home();
    CheckInput();
    scanner.close();
  }

  public static boolean isDouble(String temp){
    try{
      Double.parseDouble(temp);
      return true;
    } catch(NumberFormatException e){
      return false;
    }
  }

  public static void MatrixAssign(int nested1, int d1){
    if(nested1 == 0 && d1 == 1){
      num1 = tempA;
      mata [0][0] = num1;
    }
    else if(nested1  == 0 && d1 == 2){
      num2 = tempA;
      mata [0][1] = num2;
    }
    else if(nested1 == 0 && d1 == 3){
      num3 = tempA;
      mata [1][0] = num3;
    }
    else if(nested1 == 0 && d1 == 4){
      num4 = tempA;
      mata [1][1] = num4;
    }
    else if(nested1 == 1 && d1 == 1){
      num5 = tempA;
      matb [0][0] = num5;
    }
    else if(nested1 == 1 && d1 == 2){
      num6 = tempA;
      matb [0][1] = num6;
    }
    else if(nested1 == 1 && d1 == 3){
      num7 = tempA;
      matb [1][0] = num7;
    }
    else if(nested1 == 1 && d1 == 4){
      num8 = tempA;
      matb [1][1] = num8;
    }

    if(nested1 == 0){
      System.out.println("Updated matrix:" + "\n" + MatrixPrint(mata));
    }
    if(nested1 == 1){
      System.out.println("Updated matrix:" + "\n" + MatrixPrint(matb));
    }
  }

  public static void PlaceAssign(){
    Scanner scannerHome = new Scanner(System.in);
    placeholder = scannerHome.nextLine();
  }

  public static void home(){
    if(counter != 0){
      System.out.println("Please input next matrix function you would like to perform, your options, as always, are: ");
    } 
    else{
      System.out.println("Please input the matrix function you would like to perform, your options, as always, are: ");
    }
    System.out.println("Scalar (Basic Multiplication)");
    System.out.println("Determinant");
    System.out.println("Inverse");
    System.out.println("Dot Product");
    System.out.println("Terminate (This will end the program)");
    System.out.println("\n" + "Input below:");
  }

  public static void CheckInput(){
    if(operationStarted == false){
      PlaceAssign();
    }

    String placeholder1 = " ";
    Scanner scanner1 = new Scanner(System.in);

    if(placeholder.equalsIgnoreCase("determinant")){
      operationStarted = true;
      System.out.println("Okay, let's take the determinant!");
      System.out.println(MatrixPrint(mata));
      System.out.println("^ This is our first Matrix, Matrix A.");
      System.out.println(MatrixPrint(matb));
      System.out.println("^ This is our second Matrix, Matrix B");
      System.out.println("Which matrix would you like to take the determinant of, A or B? Type A, for matrix A, and B for matrix B!");
      placeholder1 = scanner1.next();

      if(placeholder1.equalsIgnoreCase("A")){
        System.out.println("The determinant for Matrix A is..." + " " + MatrixOperationsDet(mata) + "!");
      }
      else if(placeholder1.equalsIgnoreCase("B")){
        System.out.println("The determinant for Matrix B is..." + " " + MatrixOperationsDet(matb) + "!");
      }
      else{
        System.out.println("You have input a word that is not recognized, please try again!");
        CheckInput();
      }
    }
    else if(placeholder.equalsIgnoreCase("scalar")){
      operationStarted = true;
      System.out.println("Okay, multiply one of the matrices by a scalar!");
      System.out.println(MatrixPrint(mata));
      System.out.println("^ This is our first Matrix, Matrix A.");
      System.out.println(MatrixPrint(matb));
      System.out.println("^ This is our second Matrix, Matrix B");
      System.out.println("Please choose a value to scale by! This can be an integer or decimal");
      double tempScalar = scanner1.nextDouble();
      System.out.println("Now, which matrix would you like to scale, A or B? Type A, for matrix A, and B for matrix B!");
      placeholder1 = scanner1.next();

      if(placeholder1.equalsIgnoreCase("A")){
        System.out.println("The product of matrix A and the scalar value is... " + "\n" + MatrixPrint(MatrixScalarRet(mata, tempScalar)));
      }
      else if(placeholder1.equalsIgnoreCase("B")){
        System.out.println("The product of matrix B and the scalar value is... " + "\n" + MatrixPrint(MatrixScalarRet(matb, tempScalar)));
      }
      else{
        System.out.println("You have input a word that is not recognized, please try again!");
        CheckInput();
      } 
    }
    else if(placeholder.equalsIgnoreCase("inverse")){
      operationStarted = true;
      System.out.println("Okay, let's take the inverse!");
      System.out.println(MatrixPrint(mata));
      System.out.println("^ This is the first Matrix, Matrix A.");
      System.out.println(MatrixPrint(matb));
      System.out.println("^ This is the second Matrix, Matrix B");
      System.out.println("Which matrix would you like to take the inverse of, A or B? Type A, for matrix A, and B for matrix B!");
      placeholder1 = scanner1.next();

      if(placeholder1.equalsIgnoreCase("A")){
        System.out.println("The inverse for Matrix A is...");
        System.out.println(MatrixPrint(MatrixPrintinv(mata)));
      }
      else if(placeholder1.equalsIgnoreCase("B")){
        System.out.println("The inverse for Matrix B is...");
        System.out.println(MatrixPrint(MatrixPrintinv(matb)));
      }
      else{
        System.out.println("You have input a word that is not recognized, please try again!");
        CheckInput();
      }
    }
    else if(placeholder.equalsIgnoreCase("dot product") || placeholder.equalsIgnoreCase("dotproduct") || placeholder.equalsIgnoreCase("dp")){
      operationStarted = true;
      System.out.println("Okay, let's take the dot product of the two matrices!");
      System.out.println("The dot product of Matrix A and Matrix B is...." + "\n" + MatrixPrint(MatrixOperationsDP(mata, matb)));
    }
    else if(placeholder.equalsIgnoreCase("terminate")){
      System.out.println("Program Terminated");
      System.exit(0);
    }
    else{
      System.out.println("You have input a word that is not recognized, please try again!");
      operationStarted = false;
      home();
      CheckInput();
      return;
    }

    operationStarted = false;
    counter++;
    home();
    CheckInput();
  }

  public static double[][] MatrixPrintinv(double [][] mat){
    double scalar;
    double det = MatrixOperationsDet(mat);
    if (det == 0) {
      System.out.println("ERROR: This matrix has no inverse, its determinant is 0, the original input will be returned");
      return mat;
    }
    else{
      scalar = 1.0 / det;
    }

    double [][] tempArray = new double[2][2];
    tempArray[0][0] =  scalar * mat[1][1];
    tempArray[0][1] = -scalar * mat[0][1];
    tempArray[1][0] = -scalar * mat[1][0];
    tempArray[1][1] =  scalar * mat[0][0];

    return tempArray;
  }

  public static double[][] MatrixScalarRet(double [][] mat, double scalar){
    double [][] tempArray = new double[2][2];  
    for(int i=0; i<2; i++){
      for(int j=0; j<mat[i].length; j++){
        tempArray[i][j] = mat[i][j] * scalar;
      }
    }
    return tempArray;
  }

  public static String MatrixPrint(double [][] mat) {
    return "|" + mat[0][0] + " , " + mat[0][1] + "|" + "\n" + "|" + mat[1][0] + " , " + mat[1][1] + "|";
  }

  public static double MatrixOperationsDet(double [][] mat){
    double temp = mat[0][0] * mat[1][1];
    double temp1 = mat[0][1] * mat[1][0];
    double result = temp - temp1;
    return result;
  }

  public static double [][] MatrixOperationsDP(double [][] matA, double [][] matB){
    double [][] tempArray = new double [2][2];
    for(int j=0; j<2; j++){
      for(int u=0; u<2; u++){
        tempArray[j][u] = (matA[j][0] * matB[0][u]) + (matA[j][1] * matB[1][u]);
      }
    }
    return tempArray;
  }
}