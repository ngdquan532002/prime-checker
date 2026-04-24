public class PrimeChecker {

    // Hàm kiểm tra số nguyên tố (có rẽ nhánh + vòng lặp)
    public static boolean isPrime(int n) {
        if (n <= 1) { // rẽ nhánh
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) { // vòng lặp
            if (n % i == 0) { // rẽ nhánh
                return false;
            }
        }
        return true;
    }

    // Hàm đếm số nguyên tố trong mảng
    public static int countPrimes(int[] arr) {
        int count = 0;
        for (int num : arr) { // vòng lặp
            if (isPrime(num)) { // rẽ nhánh
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        System.out.println("Số nguyên tố: " + countPrimes(arr));
    }
}