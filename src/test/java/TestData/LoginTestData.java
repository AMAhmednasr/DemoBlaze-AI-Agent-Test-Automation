package TestData;

public record LoginTestData(
        String scenarioName,
        String username,
        String password,
        String expectedResult,
        String expectedUrl,
        String expectedError
) {
}
