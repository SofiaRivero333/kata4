package software.ulpgc.katas;

package software.ulpgc.katas;

import io.javalin.Javalin;
import io.javalin.http.Context;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.architecture.usecases.CalculateFibonacciSeriesUseCase;
import software.ulpgc.katas.infrastructure.adapters.ContextInput;
import software.ulpgc.katas.infrastructure.adapters.GsonSeriesSerializer;

public class FibonacciServer {
    public static void main(String[] args) {
        Javalin.create(config -> config.routes.get(
                        "/fibonacci", FibonacciServer::fibonacci))
                .start("localhost", 8080);
    }

    private static void fibonacci(Context context) {
        try {
            Output output = new CalculateFibonacciSeriesUseCase(
                    new GsonSeriesSerializer())
                    .execute(new ContextInput(context));

            context.status(200)
                    .contentType("application/json")
                    .result(output.result());

        } catch (IllegalArgumentException e) {
            context.status(400)
                    .contentType("text/plain")
                    .result(e.getMessage());
        }
    }
}