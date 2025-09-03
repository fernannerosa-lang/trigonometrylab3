package trigonometrylab3;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.util.InputMismatchException;
import java.util.Scanner;
import static java.lang.Math.*;

/**
 *
 * @author Student
 */
public class TrigonometryLab3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
            System.out.println("problem 1: trigometric function calculator");
            System.out.println("please input an angle in degree.");
            double angle=input.nextDouble();
            
                System.out.println("please choose a function");
                System.out.println("1: sine");
                System.out.println("2: cosine");
                System.out.println("3:tangent");
                System.out.println("4:all three");//nag difine lang ko daan name para dili nako mag balikbalik
                int choice1 = input.nextInt();
                
                double angle1rad=Math.toRadians(angle);
                double sine1=Math.sin(angle1rad);
                double cosine1=Math.cos(angle1rad);
                double tangent1=Math.tan(angle1rad);
                
                    if ( choice1==1 || choice1==4 ){
                        System.out.println("its value in sine is " + sine1 + ".");
                    } if ( choice1==2 || choice1==4 ){
                        System.out.println("its value in cosine is " + cosine1 + ".");
                    } if ( choice1==3 || choice1==4 ){
                            if (Math.abs(angle%180) ==90 ){//I use modulo operator para identify ang reminder 
                                System.out.println("the value in tangent of " + angle + " degree is undefined since it is near 90° or 270° (±1°).");
                            } else {
                                System.out.println("its value in tangent is " + tangent1 + ".");
                                        
                            }
                    }// nag gamit kog logical OR operator kaysa else if
                
                    //1.)Why do we need to convert angles from degrees to radians?
                    //it is important reason you need to convert angles from degrees to radians in Java is that the built-in 
                    //trigonometric methods in the java.lang.Math class, such as Math.sin(), Math.cos(), and Math.tan(), all take their angle arguments in radians.
                    //2.)What makes tangent undefined at certain angles?
                    //  the tangent function is undefined at certain angles in Java is rooted in the fundamental mathematical definition of 
                    //the tangent function itself. Java's Math.tan() method is simply a software implementation of this mathematical concept.
                    //3.)How could you modify this program to also calculate reciprocal functions (cosecant, secant, cotangent)?
                    // Math class does not have dedicated methods for cosecant (csc), secant (sec), and cotangent (cot), you must calculate them using their
                    //reciprocal relationships with the basic trigonometric functions (sin, cos, tan).


        
        System.out.println("problem 2: Angle Quadrant detector");
        System.out.println("please input an angle in degrees.");
        double angle2=input.nextDouble();
        
            double normalization = angle2 % 360; // value sa 0 ug 360 degree
            
                if (normalization <0){//need nato ni since nag gamit tag modus operator ug 360,para ang new value kay 0-360 nya if negative ang value is mag add lang ta 360 para ma add sha sa tama na quadrant.
                    normalization += 360;// diri mag add ug 360
                }
                //diri mag solve para sa quadrant it lies on since na solve na nag negative angles.
                String quadrant;//string uqadrant para ma substitute sha
                if (normalization > 0 && normalization < 90){
                    quadrant="Quadrant 1.";
                } else if (normalization > 90 && normalization < 180){
                    quadrant="Quadrant 2.";
                } else if (normalization > 180 && normalization < 270){
                    quadrant="Quadrant 3.";
                } else if (normalization > 270 && normalization < 360){
                    quadrant="Quadrant 4.";
                } else {
                    quadrant="an axis";
                }
                
                String signofsin;
                String signofcos;
                String signoftan;
        switch (quadrant) {
            case "Quadrant 1.":
                signofsin = "positive.";
                signofcos = "positive.";
                signoftan = "positive.";
                break;
            case "Quadrant 2.":
                signofsin = "positive.";
                signofcos = "negative.";
                signoftan = "negative.";
                break;
            case "Quadrant 3.":
                signofsin = "negative.";
                signofcos = "negative.";
                signoftan = "positive.";
                break;
            case "Quadrant 4.":
                signofsin = "negative.";
                signofcos = "positive.";
                signoftan = "negative.";
                break;
            default:
                signofsin = "depends on what axis it lies on.";
                signofcos = "depends on what axis it lies on.";
                signoftan = "depends on what axis it lies on.";
                break;
        }
                
                    System.out.println("the angle " + angle2 + " in degrees lies on " + quadrant);
                    System.out.println("its sign in sine is: " + signofsin);
                    System.out.println("its sign in cosine is: " + signofcos);
                    System.out.println("its sign in tangent is: " + signoftan);
                    
                    
                   //1.) Why is it important to normalize angles before determining their quadrant?
                   //because angle are periodic.Think about the angle 390°. This angle represents the exact same direction as 30°. 
                   //If you were to draw it on a circle, you would start at 0°, rotate a full circle (360°), and then continue rotating another 30° to end up in the same position as 30°.
                   //2.)How does the sign of trigonometric functions change across different quadrants?
                   //are directly related to he coordinates of a point in a unit circle.       
                   //3.)What special considerations are needed for angles exactly on the axes?
                   //you need to be aware of a few special considerations.these araise primarily from the nature of floating-point 
                   //arithmethic and mathematical of the trigonomic function at these spicific points
                   
        System.out.println("problem 3: right triangle solver");
        try {
        System.out.println("what elements are present in the right triangle?");
        System.out.println("1. two sides.");
        System.out.println("2.one side and an angle. ");
        int elements = input.nextInt();
        
            double angleC = 90;
            double sideA = 0, sideB = 0, sideC = 0;//para ma kita nato ang value daan
            double angleA = 0, angleB = 0;//pareho ;ang pero angle ra
            switch (elements) {
                case 1:
                    System.out.println("what is the first side present?");
                    System.out.println("a");
                    System.out.println("b");
                    System.out.println("c");
                    char side1=input.next().charAt(0);
                    System.out.println("what is the leght?");
                    double side1value=input.nextDouble();
                    System.out.println("what is the second side present?");
                    System.out.println("a");
                    System.out.println("b");
                    System.out.println("c");
                    char side2=input.next().charAt(0);//nag gamit kog latters para maiba naman 
                    System.out.println("what is the leght?");
                    double side2value=input.nextDouble();
            switch (side1) {
                case 'A':
                case 'a':
                    sideA = side1value;
                    break;
                case 'B':
                case 'b':
                    //nag depende sa side nga givven
                    sideB = side1value;
                    break;
                case 'C':
                case 'c':
                    break;
                default:
                    break;
            }
            switch (side2) {
                case 'A':
                case 'a':
                    sideA = side2value;
                    break;
                case 'B':
                case 'b':
                    sideB = side2value;
                    break;
                case 'C':
                case 'c':
                    sideC = side2value;
                    break;
                default:
                    break;
            }
                    if ( sideA > 0 && sideB > 0 ) {
                        sideC = sqrt( pow(sideA,2.0) + pow(sideB,2.0) );//ang given is sideA and B and the farmula will be use is this C^2 = A^2 + B^2
                        angleA = toDegrees(atan( sideA / sideB ));
                        angleB =toDegrees(atan( sideB / sideA ));
                    } else if ( sideA > 0 && sideC > 0 ) {
                        sideB = sqrt( pow(sideC,2) - pow(sideA,2) );
                        angleA = toDegrees (atan( sideA / sideC ));
                        angleB = toDegrees (atan( sideA / sideB ));
                    } else if ( sideB > 0 && sideC > 0 ) {
                        sideA = sqrt( pow(sideC,2) - pow( sideB,2) );
                        angleA = toDegrees (atan( sideB / sideC ));
                        angleB = toDegrees (atan( sideB  / sideC ));
                    }
                    break;


                case 2:
                    System.out.println("waht side is given?");
                    System.out.println("a");
                    System.out.println("b");
                    System.out.println("c");
                    char sideelements=input.next().charAt(0);
                    System.out.println("what is its leght?");
                    double sideelementsvalue =input.nextDouble();
                    System.out.println("what is the value of the given angle in degrees? ( must be an angle less than 90)");
                    double angleelementsdeg = input.nextDouble();
                    if ( angleelementsdeg<=0 || angleelementsdeg>=90 ) {
                        System.out.println("angle must be between 0-90 degrees. (excluding 90 degrees)");
                        return;
                    }
            switch (sideelements) {
                case 'A':
                case 'a':
                    //depende sa side1 nga naa sa taas
                    sideA = sideelementsvalue;
                    angleA = angleelementsdeg;
                    break;
                case 'B':
                case 'b':
                    sideB = sideelementsvalue;
                    angleB = angleelementsdeg;
                    break;
                case 'C':
                case 'c':
                    sideC = sideelementsvalue;
                    if ( angleelementsdeg== angleA ) {
                        angleA = angleelementsdeg;
                    } else if ( angleelementsdeg== angleB ){
                        angleB = angleelementsdeg;
                    }
                    break;
                default:
                    break;
            }
                    break;

                default:
                    System.out.println("please type 1 or 2.");
                    input.nextLine();
                    break;
            }
                    
                    if ( angleA>0 && angleB == 0 ) {
                        angleB = 90 - angleA;
                    } else if ( angleB>0 && angleA == 0 ) {
                        angleA = 90 - angleB;
                    }
                    
                if ( sideA > 0 && angleA > 0 ) {
                    sideB = sideA / tan(toRadians(angleA));
                    sideC = sideA / sin(toRadians(angleA));
                }   else if (sideB > 0 && angleB > 0 ){
                    sideA = sideB / tan(toRadians(angleB));
                    sideC = sideB / tan(toRadians(angleB));
                }   else if (sideC > 0 && angleA > 0 ) {
                    sideA = sideC / cos(toRadians(angleC));
                    sideB = sideC / sin(toRadians(angleC));
                }
                
                
                    double areaofrighttriangle = (sideA*sideB) / 2;
                    
            System.out.println("Side A:  " + sideA);
            System.out.println("Side B: " + sideB);
            System.out.println("Side C (Hypotenuse): " + sideC);
            System.out.println("Angle A:" + angleA);
            System.out.println("Angle B:" + angleB);
            System.out.println("Angle C:" + angleC);
            System.out.println("Area: " + areaofrighttriangle);
            
                    } catch (InputMismatchException e) {
                     //1.)Why must we validate that angles in a right triangle are less than 90°?
                     // a fundamental misunderstanding in your premise. The angles in a right triangle must be less than 90°.
                     //2.)How does your program handle the different cases of known values?
                     // program would not be a single script but rather a set of methods or a class that encapsulates the logic. The goal is to take the known values and calculate the unknown values. 
                     //3.)What would happen if a user entered values that don't form a valid right triangle?
                     //developer does not include error handling, the program will likely crash or produce incorrect, nonsensical results.
                         
           
            System.out.println("problem 4: trigonometric identity verifier");
                System.out.println("please input an angle in degrees. ");
                double trigangle=input.nextDouble();
                
                double triganglerad=toRadians(trigangle);
                double tolerance=1e-9;
                
                    System.out.println("verifying the trigonomic identities for" + trigangle + "degrees.");
                    
                    
                        double sinTheta = sin(triganglerad);
                        double cosTheta = cos(triganglerad);
                        double rightside1 = 1.0;
                        double leftside1 = pow(sinTheta,2) + pow(cosTheta,2);
                        double difference1 = abs(leftside1 - rightside1);
                        System.out.println("identity 1 is: ");
                        
                        if ( tolerance > difference1 ) { 
                            System.out.println("true ( the identity is true )");
                        } else { 
                            System.out.printf("False (the difference is %.15f)\n" ,difference1);
                        }
                        if (abs (cosTheta) < tolerance ){ 
                            System.out.println("the identity 2 is: ");
                            System.out.println("undefined(becasue tangent and secant is undefined at" + trigangle + " degrees).");
                        } else { 
                            double tanTheta = tan(triganglerad); 
                            double secTheta = 1.0 / cosTheta;
                            double leftside2 = 1.0 + pow(tanTheta,2);
                            double rightside2 = pow(secTheta,2);
                            double difference2 = leftside2 - rightside2;
                            System.out.print("Identity 2 is: ");
                                if ( tolerance > difference2 ) {
                                    System.out.println("True (the identity is true)");
                                } else {
                                    System.out.printf("false (the difference is %.15f)\n", difference2);
                                }
                        
                            double leftside3 = sin( 2 * triganglerad);
                            double rightside3 = 2 * sinTheta * cosTheta;
                            double difference3 = leftside3 - rightside3;
                            System.out.print("Identity 3 is: ");
                            if ( tolerance > difference3 ) {
                                System.out.println("True (the identity is true)");
                            } else {
                                System.out.printf("False (the difference is %.15f)\n", difference3);
                            }
                          
                            
                    //1.)Why do we need a tolerance when comparing floating-point values?
                    //They are stored in a computer's memory as binary approximations of real numbers, which can lead to tiny, unavoidable rounding errors.
                    //2.)Which identity might be most susceptible to floating-point precision issues and why?
                    //The reason this identity is so problematic is a phenomenon called catastrophic cancellation. This occurs when you subtract two floating-point numbers that are nearly equal
                    //3.)How could you extend this program to verify more complex identities?
                    //he program to verify more complex identities involves a shift from a single, hard-coded check to a more generalized and systematic approach.

               System.out.println("Problem 5: Wave Properties Analyzer");
                    System.out.println("Please input amplitude(A) of the wave.");
                double amplitude = input.nextDouble();
                
                    System.out.println("Please input frequency(f in hertz) of the wave.");
                double frequency = input.nextDouble();
                
                    System.out.println("Please input phase shift(phi in degrees) of the wave.");
                double phaseshiftdegrees = input.nextDouble();
                
                    System.out.println("Please input a time value(t).");
                double timevalue = input.nextDouble();
                
                double phaseshiftRadians = toRadians(phaseshiftdegrees);
                double angularfrequency = 2 * PI * frequency;
                double instantenousvalue = amplitude * sin((angularfrequency*timevalue) + phaseshiftRadians );
                double tolerancewave = 1e-9;            
                     System.out.printf("Instantenous Value at time %.2f: %.4f\n", timevalue, instantenousvalue);   
                    
                  
                  if ( abs( instantenousvalue - amplitude ) < tolerancewave ) {
                    System.out.println("The wave is at located at the PEAK.");
                } else if ( abs( instantenousvalue + amplitude ) < tolerancewave ) {
                     System.out.println("The wave is at located at the TROUGH.");
                } else if ( abs( instantenousvalue ) < tolerancewave ) {
                    System.out.println("The wave is at located at the ZERO-CROSSING.");
                } else { 
                    System.out.println("The wave is at located at an intermediate value.");
                }
                  
                double argument = angularfrequency * timevalue + phaseshiftRadians;
                double nextpeakargument = PI / 2.0;
                double currentpeakcycle = floor( (argument - (PI / 2.0) ) / (2*PI) );
                double nextpeaktime = (nextpeakargument + ( 2 * PI * (currentpeakcycle + 1 ) ) - phaseshiftRadians );
                
                System.out.printf("The next time the wave will reach a peak is t = %.4f\n", nextpeaktime);
                //1.) How did you determine if the wave is at a peak or trough?
                // I would determine if a point is a peak or a trough by analyzing its relationship to its immediate neighbors in the data set.
                //2.) What mathematical approach did you use to find the next peak?
                // local maximum where the value is greater than its immediate neighbors.
                //3.) How would you modify this program to handle non-sinusoidal waves?
                //to make the program truly robust for a wider range of non-sinusoidal waves, especially those found in real-world data,you would need to address two primary challenges

                        }
        }
        } 
            
                }
        // TODO code application logic here
    
    
          

