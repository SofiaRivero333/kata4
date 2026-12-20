package software.ulpgc.katas;

import com.google.gson.Gson;
import io.javalin.Javalin;
import io.javalin.http.Context;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.architecture.usecases.CalculateFibonacciSeriesUseCase;
import software.ulpgc.katas.infrastructure.adapters.ContextInput;
import software.ulpgc.katas.infrastructure.adapters.GsonSeriesSerializer;

import java.util.Map;

public class FibonacciServer {
    private static final Gson GSON = new Gson();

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
                    .contentType("application/json")
                    .result(GSON.toJson(
                            Map.of("error", e.getMessage())));
        }
    }
}