/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pacmandfa;

/**
 *
 * @author Admin
 */
public class PacManDFA {
    
    enum state{ //states
        Scatter, Chase, Scared, Eaten, Trap
    }
    
    public static state nextState(state currentState, String event){
        switch (currentState){
            case Scatter:
            if(event.equals("timer")){
            return state.Chase;
        }
            if(event.equals("pellet")){
                return state.Scared;
            }
            return state.Trap;
            
            case Chase:
            if(event.equals("timer")){
            return state.Scatter;
        }
            if(event.equals("pellet")){
                return state.Scared;
            }
            return state.Trap;
            
            case Scared:
                if(event.equals("ghostEaten")){
                    return state.Eaten;
                }
                return state.Trap;
                
                case Eaten:
                if(event.equals("returnHome")){
                    return state.Scatter;
                }
                return state.Trap;
                
                default:
                return state.Trap;
        }
    }
    
    public static boolean accept(state currentState){
        if(currentState == state.Trap){
            return false;
        }
        return true;
    }
    
    //This is only to make testing easier
    public static void test(String name, state start, String event, state correct){
        state result = nextState(start, event);
        
        if(result == correct){
            System.out.println(name + "Passed");
        } else{
            System.out.println(name + "Failed");
        }
    }
    
    public static void main(String[] args) {
        //Check if valid
        state currentState = state.Scatter;
        String [] events = { "timer", "pellet", "ghostEaten", "returnHome"};
        System.out.println("Start state = " + currentState);
        
        for(String event : events){
            currentState = nextState(currentState, event);
            System.out.println(event + " --> " + currentState);
        }
        
        if(accept(currentState)){
            System.out.println("Accepted");
        } else{
            System.out.println("Rejected");
        }
        System.out.println("--------------------------------");
        //checks for invalid
        currentState = state.Scatter;
        String [] errorevents = {"ghostEaten"};
        System.out.println("Error:");
        System.out.println("Start state = " + currentState);
        
        for (String event : errorevents){
            currentState = nextState(currentState, event);
            System.out.println(event + " --> " + currentState);
        }
        
        if(accept(currentState)){
            System.out.println("Accepted");
        } else{
            System.out.println("Rejected");
        }
        System.out.println("--------------------------------");
        
        //Testing part
        System.out.println("Testing:");
        
        test("Test 1 = ", state.Scatter,"timer",state.Chase);
        test("Test 2 = ", state.Scatter,"pellet",state.Scared);
        test("Test 3 = ", state.Chase,"timer",state.Scatter);
        test("Test 4 = ", state.Chase,"pellet",state.Scared);
        test("Test 5 = ", state.Scared,"ghostEaten",state.Eaten);
        test("Test 6 = ", state.Eaten,"returnHome",state.Scatter);
        test("Test 7 = ", state.Scatter,"ghostEaten",state.Trap);
        test("Test 8 = ", state.Scatter,"returnHome",state.Trap);
        test("Test 9 = ", state.Chase,"ghostEaten",state.Trap);
        test("Test 10 = ", state.Scared,"timer",state.Trap);
    }
}
