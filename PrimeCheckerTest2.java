@Test
void testEdgeCases() {
    assertFalse(PrimeChecker.isPrime(0));
    assertFalse(PrimeChecker.isPrime(-5));
    assertTrue(PrimeChecker.isPrime(17));
}

@Test
void testEmptyArray() {
    int[] arr = {};
    assertEquals(0, PrimeChecker.countPrimes(arr));
}

@Test
void testAllNonPrimes() {
    int[] arr = {4, 6, 8};
    assertEquals(0, PrimeChecker.countPrimes(arr));
}