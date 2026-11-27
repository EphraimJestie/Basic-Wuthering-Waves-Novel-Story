//Made By: EJGR (No Copyright Content)

import java.util.*;

// CLASS 1: Player (stores the name and scores)
class Player {

    // ENCAPSULATION: private para yung methods lang ng class na to ang pwedeng gumalaw
    private String name;
    private int power;
    private int trust;
    private int clues;

    // METHOD na may PARAMETER
    public void start(String playerName) {
        name = playerName;
        power = 1;
        trust = 0;
        clues = 0;
    }

    // FEATURE 4: Make Choices (scores go up)
    public void addPower() {
        power = power + 1;
    }

    public void addTrust() {
        trust = trust + 1;
    }

    public void addClue() {
        clues = clues + 1;
    }

    // FEATURE 5: Get an Ending (picks ending 1, 2 or 3)
    public int checkEnding() {
        if (power >= 4 && clues >= 2) {
            return 1;
        } else if (trust >= 2) {
            return 2;
        } else {
            return 3;
        }
    }

    // FEATURE 7: See Your Stats
    public void showStatus() {
        System.out.println("Name: " + name);
        System.out.println("Resonance Power: " + power);
        System.out.println("Trust: " + trust);
        System.out.println("Clues: " + clues);
    }
}


// CLASS 2: Journal (stores memories in an arra y)
class Journal {

    // ARRAY (dito nilalagay yung memories) na may ENCAPSULATION
    private String[] memories;
    private int memoryCount;

    public void start() {
        memories = new String[10];
        memoryCount = 0;
    }

    // FEATURE 6: Read Your Journal (saves a memory)
    public void addMemory(String memory) {
        if (memoryCount < memories.length) {
            memories[memoryCount] = memory;
            memoryCount = memoryCount + 1;
        }
    }

    // FEATURE 6: Read Your Journal (prints all memories)
    public void showMemories() {
        System.out.println("\n===== MY JOURNAL =====");
        for (int i = 0; i < memoryCount; i++) {
            System.out.println("- " + memories[i]);
        }
    }
}


// MAIN CLASS1
public class WutheringWavesNovelStory {

    public static void main(String[] args) {

        // USER INPUT (gumamit kami ng scanner)
        Scanner keyboard = new Scanner(System.in);

        String[] places = {"Jinzhou", "Resonance Beacon"};

        String menu = "";

        // FEATURE 1: Start or Exit (menu loop before magstart at pag natapos yung game)
        while (menu.equals("2") == false) {

            System.out.println("\n========================================");
            System.out.println("       WUTHERING WAVES: LOST ECHO");
            System.out.println("========================================");
            System.out.println("1. Start Story");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");
            
            menu = keyboard.nextLine().trim();

            if (menu.equals("1")) {

                // FEATURE 2: Pangalan mo or kung sino man
                System.out.print("\nEnter your name: ");
                String playerName = keyboard.nextLine().trim();

                // INVALID INPUT: bawal walang pangalan  
                while (playerName.equals("")) {
                    System.out.println("Your name cannot be blank.");
                    System.out.print("Enter your name: ");
                    playerName = keyboard.nextLine().trim();
                }

                // OBJECTS (bagong Player at Journal kada start ng game)
                Player player = new Player();
                player.start(playerName);

                Journal journal = new Journal();
                journal.start();
                String choice = "";

                // FEATURE 3: Play the Story (prologue)
                System.out.println("\n========================================");
                System.out.println("             PROLOGUE");
                System.out.println("========================================");
                System.out.println("Narrator: A quiet wind blows through the streets of Jinzhou.");
                System.out.println("Narrator: You wake up with no memory of how you arrived.");
                System.out.println("Narrator: A strange sound echoes somewhere in the distance.");
                System.out.println("\n" + playerName + ": Where am I? What is that sound?");
                System.out.println("\nChixia: Hey! You there! Are you okay?");
                System.out.println("Yangyang: Take your time. You are safe in Jinzhou.");
                System.out.println("\nNarrator: Your new journey is about to begin...");


                // FEATURE 3: Play the Story (Chapter 1)
                System.out.println("\n========================================");
                System.out.println("     CHAPTER 1: THE STRANGE SIGNAL");
                System.out.println("========================================");
                System.out.println("Narrator: Chixia leads you to a street where a strange signal was heard.");
                System.out.println("\nChixia: We heard a strange signal near the city.");
                System.out.println("Chixia: It may be dangerous, but we need to find out what it is.");
                System.out.println("\nYangyang: We should be careful. The energy feels unusual.");
                System.out.println("\n" + playerName + ": What should I do?");
                System.out.println("\n1. Help Chixia search");
                System.out.println("2. Scan the signal");
                System.out.println("3. Ask Yangyang for help");

                // INVALID INPUT: dapat pili kalang sa 1, 2, 3
                System.out.print("Enter your choice: ");
                choice = keyboard.nextLine().trim();

                while (choice.equals("1") == false &&
                       choice.equals("2") == false &&
                       choice.equals("3") == false) {

                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
                    System.out.print("Enter your choice: ");
                    choice = keyboard.nextLine().trim();
                }

                // FEATURE 4: Make Choices (scores) and FEATURE 6: journal memory
                if (choice.equals("1")) {
                    System.out.println("\n" + playerName + ": I'll help you search, Chixia.");
                    System.out.println("Chixia: Great! Let's look around together.");
                    System.out.println("Narrator: Chixia smiles as the two of you begin searching.");
                    player.addTrust();
                    journal.addMemory("I helped Chixia search for the signal.");

                } else if (choice.equals("2")) {

                    System.out.println("\n" + playerName + ": I'll try to scan the signal.");
                    System.out.println("Yangyang: Be careful. The energy may react to you.");
                    System.out.println("Narrator: You sense a small amount of strange energy.");

                    player.addPower();
                    player.addClue();
                    journal.addMemory("I scanned the strange signal.");

                } else {

                    System.out.println("\n" + playerName + ": Yangyang, can you help us?");
                    System.out.println("Yangyang: Of course. I can sense where the signal is coming from.");
                    System.out.println("Chixia: Then let's follow her!");

                    player.addTrust();
                    player.addClue();
                    journal.addMemory("Yangyang helped us find the signal.");
                }

                System.out.println("\nNarrator: The signal leads your group to an old Resonance Beacon.");
                System.out.println("Chixia: This place looks abandoned...");
                System.out.println("Yangyang: Something strange is coming from the beacon.");


                // FEATURE 3: Play the Story (Chapter 2)
                System.out.println("\n========================================");
                System.out.println("       CHAPTER 2: THE OLD BEACON");
                System.out.println("========================================");
                System.out.println("Narrator: The beacon flickers. A strange light appears on its surface.");
                System.out.println("\nYangyang: I think this beacon is losing control.");
                System.out.println("Chixia: We need to find a way to stop it.");
                System.out.println("\n" + playerName + ": I'll do what I can.");
                System.out.println("\n1. Examine the beacon");
                System.out.println("2. Protect Chixia");
                System.out.println("3. Touch the strange energy");

                // INVALID INPUT
                System.out.print("Enter your choice: ");
                choice = keyboard.nextLine().trim();

                while (choice.equals("1") == false &&
                       choice.equals("2") == false &&
                       choice.equals("3") == false) {
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
                    System.out.print("Enter your choice: ");
                    choice = keyboard.nextLine().trim();
                }

                // FEATURE 4: Make Choices (scores) and FEATURE 6: journal memory
                if (choice.equals("1")) {
                    System.out.println("\n" + playerName + ": There is a strange mark on the beacon.");
                    System.out.println("Yangyang: That mark may be the clue we need.");
                    System.out.println("Narrator: You study the mark and understand a little more about the signal.");
                    player.addPower();
                    player.addClue();
                    journal.addMemory("I found a clue on the beacon.");

                } else if (choice.equals("2")) {
                    System.out.println("\nNarrator: The beacon suddenly releases a burst of energy!");
                    System.out.println(playerName + ": Chixia, get behind me!");
                    System.out.println("Chixia: Thank you! That was close.");
                    player.addTrust();
                    journal.addMemory("I protected Chixia from the beacon.");

                } else {
                    System.out.println("\n" + playerName + ": I think I can understand this energy.");
                    System.out.println("Yangyang: Wait! Don't touch it too quickly!");
                    System.out.println("Narrator: The energy pushes you back, but you learn something from it.");

                    // dalawang addPower, kaya +2 Power to
                    player.addPower();
                    player.addPower();
                    player.addClue();
                    journal.addMemory("I touched the strange energy.");
                }

                System.out.println("\nNarrator: Suddenly, the ground begins to shake.");
                System.out.println("Chixia: What's happening?!");
                System.out.println("Yangyang: Something is coming. Get ready!");


                // FEATURE 3: Play the Story (Chapter 3)
                System.out.println("\n========================================");
                System.out.println("   CHAPTER 3: THE TACET DISCORD");
                System.out.println("========================================");
                System.out.println("Narrator: A Tacet Discord appears beside the old beacon.");
                System.out.println("Chixia: We can't let it destroy the beacon!");
                System.out.println("Yangyang: We must work together. Choose your next move!");
                System.out.println("\n1. Use Resonance Power");
                System.out.println("2. Work together with your friends");
                System.out.println("3. Distract the Tacet Discord");

                // INVALID INPUT
                System.out.print("Enter your choice: ");
                choice = keyboard.nextLine().trim();

                while (choice.equals("1") == false &&
                       choice.equals("2") == false &&
                       choice.equals("3") == false) {

                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
                    System.out.print("Enter your choice: ");
                    choice = keyboard.nextLine().trim();
                }

                // FEATURE 4: Make Choices (scores) and FEATURE 6: journal memory
                if (choice.equals("1")) {
                    System.out.println("\n" + playerName + ": I won't let you hurt my friends!");
                    System.out.println("Narrator: You gather your Resonance Power and strike the enemy.");
                    System.out.println("Chixia: Amazing! Your power is getting stronger!");
                    player.addPower();
                    journal.addMemory("I used my Resonance Power against the enemy.");

                } else if (choice.equals("2")) {
                    System.out.println("\n" + playerName + ": We can defeat it if we work together!");
                    System.out.println("Chixia: I'll attack from the front!");
                    System.out.println("Yangyang: I'll protect the beacon!");
                    System.out.println("Narrator: Your teamwork pushes the Tacet Discord away.");
                    player.addTrust();
                    journal.addMemory("We protected the beacon together.");

                } else {
                    System.out.println("\n" + playerName + ": Chixia, get ready! I'll distract it!");
                    System.out.println("Chixia: Got it! I'll take my chance!");
                    System.out.println("Narrator: You distract the Tacet Discord while your friends move to safety.");
                    player.addTrust();
                    journal.addMemory("I distracted the Tacet Discord.");
                }


                // FEATURE 5: Get an Ending
                System.out.println("\n========================================");
                System.out.println("              STORY ENDING");
                System.out.println("========================================");

                // kinukuha yung 1, 2 o 3 galing sa checkEnding
                int ending = player.checkEnding();

                if (ending == 1) {
                    System.out.println("Narrator: The clues you found help you understand the beacon.");
                    System.out.println("Yangyang: The signal is calming down!");
                    System.out.println("ENDING 1: ECHOES RESTORED");
                    System.out.println("Narrator: You use your power to restore the beacon.");
                    System.out.println(playerName + ": We did it. The signal is finally quiet.");
                    System.out.println("Chixia: You saved Jinzhou. Thank you!");
                    journal.addMemory("I restored the beacon.");

                } else if (ending == 2) {
                    System.out.println("Narrator: Your friends stand beside you and protect the beacon.");
                    System.out.println("Chixia: We made it through because we trusted each other!");
                    System.out.println("ENDING 2: STRONGER TOGETHER");
                    System.out.println("Yangyang: Our teamwork protected the city.");
                    System.out.println(playerName + ": I couldn't have done it alone.");
                    journal.addMemory("My friends and I protected the beacon.");

                } else {

                    System.out.println("Narrator: The Tacet Discord disappears, but the signal remains.");
                    System.out.println("Yangyang: We stopped the danger for now, but the mystery remains.");
                    System.out.println("ENDING 3: A DISTANT ECHO");
                    System.out.println(playerName + ": I know this is not the end.");
                    System.out.println("Chixia: Then we'll face it together next time.");
                    journal.addMemory("The beacon is still a mystery.");
                }

                // FEATURE 6: Read Your Journal (tinatawag yung showMemories nung array)
                journal.showMemories();

                // FEATURE 7: See Your Stats  
                System.out.println("\n===== PLAYER STATUS =====");
                player.showStatus();

                System.out.println("\nNarrator: Thank you for playing, " + playerName + "!");

            } else if (menu.equals("2")) {

                // FEATURE 1: Start or Exit (exit pag tapos mo na yung laro mag teterminate yung program)
                System.out.println("Thank you for playing Wuthering Waves: Lost Echo!");

            } else {

                // INVALID INPUT: wrong menu choice
                System.out.println("Invalid choice. Please enter 1 or 2.");
            }
        }

        keyboard.close();
    }
}