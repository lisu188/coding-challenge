package codility.FrogJmp;


public class Solution {
  public int solution(int X, int Y, int D) {
    return (int) Math.ceil((Y - X) / (D + 0.0));
  }
}
