package software.ulpgc.katas;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import org.jetbrains.annotations.NotNull;
import software.ulpgc.katas.architecture.ports.Input;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.architecture.useCases.CalculateMultiplicationTableUseCase;
import software.ulpgc.katas.infraestructure.adapters.ContextInput;
import software.ulpgc.katas.infraestructure.adapters.GsonSeriesSerializer;

public class Main {
    static void main() {
        Javalin.create(config->init(config)).start(8080);
    }

    private static void init(JavalinConfig config) {
        config.routes.get("/table", context -> calculateTable(context));
    }

    private static void calculateTable(@NotNull Context context) {
        Input input = new ContextInput(context);
        Output output = new CalculateMultiplicationTableUseCase(new GsonSeriesSerializer()).execute(input);
        context.result(output.result());
    }
}
