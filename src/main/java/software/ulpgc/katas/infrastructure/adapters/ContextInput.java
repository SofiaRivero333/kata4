package software.ulpgc.katas.infrastructure.adapters;

import io.javalin.http.Context;
import software.ulpgc.katas.architecture.ports.Input;

public class ContextInput implements Input {
    private final Context context;

    public ContextInput(Context context) {
        this.context = context;
    }

    @Override
    public Parameter get(String name) {
        return new Parameter() {
            @Override
            public String asString() {
                return context.queryParam(name);
            }

            @Override
            public int asInteger() {
                String value = asString();

                if (value == null || value.isBlank())
                    throw new IllegalArgumentException(
                            "Falta el parámetro " + name + ".");

                try {
                    return Integer.parseInt(value);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(
                            name + " debe ser un entero.");
                }
            }
        };
    }
}