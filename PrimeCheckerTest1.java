
public class PrimeCheckerTest1 {

    @Test
    void testIsPrime() {
        assertFalse(PrimeChecker.isPrime(1)); // nhánh n <= 1
        assertTrue(PrimeChecker.isPrime(2));  // số nguyên tố
        assertFalse(PrimeChecker.isPrime(4)); // chia hết
    }

    @Test
    void testCountPrimes() {
        int[] arr = {1, 2, 3, 4};
        assertEquals(2, PrimeChecker.countPrimes(arr));
    }
}