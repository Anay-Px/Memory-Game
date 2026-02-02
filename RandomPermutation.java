public class RandomPermutation
{
  public static String[] next(String[] original)
  {
    // make a copy so we don't mess up the original array
    String[] copy = new String[original.length];
    for (int i = 0; i < original.length; i++)
    {
      copy[i] = original[i];
    }

    // Fisher-Yates shuffle (aka actually good random)
    for (int i = copy.length - 1; i > 0; i--)
    {
      int j = (int)(Math.random() * (i + 1));
      String temp = copy[i];
      copy[i] = copy[j];
      copy[j] = temp;
    }

    return copy;
  }
}
