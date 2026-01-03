

/**Dhananjay's Magical Word
Problem Statement:

Dhananjay has recently discovered the beauty of ASCII values and has grown fond of prime numbers. He has invented a concept he calls “Magical Words.” A word is magical if it is composed entirely of characters whose ASCII values are prime numbers.



He terms such characters Dhananjay’s Magical Alphabets, where each character has a prime ASCII value. To test his friends, Dhananjay gives them a task:



Convert a given string into a Dhananjay’s Magical Word by replacing each character with the nearest magical alphabet — i.e., the alphabet with the closest ASCII value that is prime.



If two magical alphabets are equidistant from a character’s ASCII value, choose the one with the lower ASCII value.

Input Explanation:

The first line contains an integer T, denoting the number of test cases.

Each test case consists of:

An integer N — the length of the string.
A string S of length N, composed of uppercase English alphabets.
Output Explanation:

For each test case, print the converted Dhananjay's Magical Word on a new line.

Constraints:

1 <= T <= 100

1 <= |S| <= 500

Time Limit:
1 sec

Example 1:
Input
1
6
AFREEN

Output
CGSCCO

Example 2:
Input
1
5
STaCK

Output
SSaCI

Sample I/O Explanation:

Input String: AFREEN

ASCII of 'A' is 65 → nearest prime is 67 → 'C'
ASCII of 'F' is 70 → nearest prime is 71 → 'G'
ASCII of 'R' is 82 → nearest prime is 83 → 'S'
ASCII of 'E' is 69
           → Nearest primes: 67 and 71 (both 2 away)

           → Choose the one with lower ASCII → 67 → 'C'

ASCII of 'E' is 69
           → Same as above → 'C'

ASCII of 'N' is 78 → nearest prime is 79 → 'O'
Lang :

Java
Theme :

Cobalt
Test against custom input */




public class Capg1{



    //function which takes char convert it into ascii int then find nearest prime and then return it 
    public static int giveNearestPrime(int target){

        //A to Z ascii - 65 to 90 and a to z= 97 to 122
        int arr[] = {67,71,73,79,83,89,97,101,103,107,109,113,119};

        int low = 0, high = arr.length - 1;

        // Edge cases
        if (target <= arr[low]) return arr[low];
        if (target >= arr[high]) return arr[high];

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        // After loop, 'low' is just above target, 'high' is just below
        if ((arr[low] - target) < (target - arr[high])) {
            return arr[low];
        } else {
            return arr[high];
        }
        // char ch=(char)ans;

        // return ans;

    }


    public static void main(String[] args) {
        String s="AFREEN";
        char[] ans=new char[s.length()];
        

        for(int i=0;i<s.length();i++){

            int c=s.charAt(i);

            int n=giveNearestPrime(c);

            ans[i]=(char)n;
        }

        System.out.println(new String(ans));
    }
}