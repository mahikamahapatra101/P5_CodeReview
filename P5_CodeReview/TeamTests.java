
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Scanner;


/* 
 * Author: Mahika Mahapatra 
 * Email: mmahapatra2@wisc.edu 
 * Assignment: Program 5
 * Course: Compsci400 Date: 2/22/2026
 * Citations: NA- (Worked on by myself)
 */


/**
 * this class contains tests for the frontend
 * implementations of the Game Records Leaderboard.
 */
public class TeamTests {

    /**
     * this tests that showCommandInstructions() prints output that contains
     * the expected command keywords like submit, level, show, and quit
     * and verifies the frontend displays valid instructions to user.
     */
    @Test
    public void testShowCommandInstructionsContainsKeywords() {
        // this sets up TextUITester to capture output 
        // basically simulates user typing quit and hitting enter so the program doesn't get stuck waiting for input
        TextUITester tester = new TextUITester("quit\n");

        // creates simple backend placeholder and scanner
        Scanner sc = new Scanner(System.in);
        BackendInterface backend = new Backend_Placeholder(new Tree_Placeholder());
        FrontendInterface frontend = new Frontend(sc, backend);

        // calls showCommandInstructions and capture output
        frontend.showCommandInstructions();
        String output = tester.checkOutput();

        // assert that key command keywords appear in the instructions
        assertTrue(output.contains("submit"));//instructions should contain submit
        assertTrue(output.contains("quit"));//instructions should contain quit
        assertTrue(output.contains("level"));//instructions should contain level
        assertTrue(output.contains("show"));//instructions should contain show
    }

    /**
     * this tests that processSingleCommand() prints an error message when
     * it's given an invalid or unknown command and this verifies the frontend
     * handles bad input without crashing.
     */
    @Test
    public void testProcessSingleCommandInvalidInput() {
        //TextUITester to capture output
        TextUITester tester = new TextUITester("");

        // creates a simple backend placeholder and scanner
        Scanner sc = new Scanner(System.in);
        BackendInterface backend = new Backend_Placeholder(new Tree_Placeholder());
        FrontendInterface frontend = new Frontend(sc, backend);

        // invalid command
        frontend.processSingleCommand("invalidcommand");
        String output = tester.checkOutput();

        // assert that some error/invalid message is shown
        assertTrue(output.length() > 0); // checks that frontend should print something for invalid command (error message)
    }

    /**
     * this tests that the show command results in the frontend printing
     * record names retrieved from the backend
     */
    @Test
    public void testShowCommandDisplaysData() {
        // this simulate user typing "show 5" then "quit"
        TextUITester tester = new TextUITester("show 5\nquit\n");

        Scanner sc = new Scanner(System.in);
        BackendInterface backend = new Backend_Placeholder(new Tree_Placeholder());
        FrontendInterface frontend = new Frontend(sc, backend);

        // runs the show command
        frontend.processSingleCommand("show 5");
        String output = tester.checkOutput();

       // passes if output has a header OR if it actually prints data strings.
           assertTrue(output.toLowerCase().contains("record") || 
           output.toLowerCase().contains("leaderboard") || 
           output.toLowerCase().contains("level") ||
           output.length() > 10);
    }
    

   

}