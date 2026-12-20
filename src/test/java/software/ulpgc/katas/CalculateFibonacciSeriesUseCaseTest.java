package software.ulpgc.katas;

import org.junit.jupiter.api.Test;
import software.ulpgc.katas.architecture.ports.Input;
import software.ulpgc.katas.architecture.usecases.CalculateFibonacciSeriesUseCase;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class CalculateFibonacciSeriesUseCaseTest {
    private final CalculateFibonacciSeriesUseCase useCase =
            new CalculateFibonacciSeriesUseCase(
                    series -> Arrays.toString(series.values()));

    private String calculate(int n) {
        Input input = name -> new Input.Parameter() {
            @Override
            public String asString() {
                return String.valueOf(n);
            }

            @Override
            public int asInteger() {
                return n;
            }
        };

        return useCase.execute(input).result();
    }

    @Test
    void emptySeries() {
        assertEquals("[]", calculate(0));
    }

    @Test
    void oneTerm() {
        assertEquals("[0]", calculate(1));
    }

    @Test
    void eightTerms() {
        assertEquals("[0, 1, 1, 2, 3, 5, 8, 13]", calculate(8));
    }

    @Test
    void maximumTerms() {
        String result = calculate(47);
        assertEquals(47, result.split(",").length);
        assertTrue(result.endsWith(", 1836311903]"));
    }

    @Test
    void negativeNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> calculate(-1));
    }

    @Test
    void tooManyTerms() {
        assertThrows(IllegalArgumentException.class,
                () -> calculate(48));
    }
}