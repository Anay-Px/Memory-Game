/**
 * Project 3.1.5
 *
 * The Memory Game shows a random sequence of "memory strings" in a variety of buttons.
 * After wathcing the memory strings appear in the buttons one at a time, the
 * player recreates the sequence from memory.
 */
public class MemoryGame
{
  public static void main(String[] args) {

    // TO DO: Create the "memory strings" - an array of at least 4 single character
    // strings to show in the buttons, one element at a time. This is the sequence
    // the player will have to remember.
    String[] memoryStrings = {"A", "B", "C", "D"}; // cute little set to memorize lol

    // Create the game and gameboard. Configure a randomized board with 3 buttons.
    // (Later, you can change options to configure more or less buttons
    // and turn randomization on or off.))
    MemoryGameGUI game = new MemoryGameGUI();
    game.createBoard(3, true);

    // TO DO: Play the game until user wants to quit.
    int score = 0;   // how many times i actually got it right
    int rounds = 0;  // how many rounds i played total
    boolean keepPlaying = true; // loop control vibes

    double delay = 0.5; // starts at 0.5 sec (EXTRA CREDIT: will speed up over time)

    while (keepPlaying)
    {
      rounds++; // new round bestie

      // TO DO: Call the next method in RandomPermutation to create a random version
      // of the "memory strings"
      String[] randomSeq = RandomPermutation.next(memoryStrings); // random order moment

      // TO DO: Play one sequence with a .5 second delay. Save the player's guess.
      // (Later, you can speed up or slow down the game.)
      String guess = game.playSequence(randomSeq, delay); // ok now watch closely

      // TO DO: If the gess is not null, determine a match
      if (guess != null)
      {
        // TO DO: Cleanup the guess - repalce commas and spaces with the empty string.
        // Refer to a new String method replace.
        guess = guess.replace(",", "").replace(" ", ""); // getting rid of extra stuff

        // TO DO: Iterate to determine if all elements of the guess match sequence
        boolean matched = true; // assume true until proven otherwise

        // quick fail if lengths don't match
        if (guess.length() != randomSeq.length)
        {
          matched = false; // nope not the same size
        }
        else
        {
          for (int i = 0; i < randomSeq.length; i++)
          {
            String expected = randomSeq[i];
            String actual = guess.substring(i, i + 1);

            if (!actual.equals(expected))
            {
              matched = false; // oops wrong spot
              break;
            }
          }
        }

        // If match, signal a match, otherwise, try again.
        if (matched)
        {
          game.matched();
          score++; // slay point added
        }
        else
        {
          game.tryAgain();
        }

        // TO DO: Ask if user wants to play another round of the game
        // and track the number of games played.
        keepPlaying = game.playAgain(); // do we keep going or nah

        // EXTRA CREDIT: speed up over time (decrease delay each round, but not too fast)
        if (keepPlaying)
        {
          delay = delay * 0.90; // 10% faster each round
          if (delay < 0.15) delay = 0.15; // cap so it doesn't become impossible lol
        }
      }
      else
      {
        // user hit cancel, so we're done
        keepPlaying = false; // bye
      }
    }

    // When done playing, show score and end the game.
    game.showScore(score, rounds);
    game.quit();
  }
}
