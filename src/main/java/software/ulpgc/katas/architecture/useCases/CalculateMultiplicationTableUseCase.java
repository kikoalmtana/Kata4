package software.ulpgc.katas.architecture.useCases;

import software.ulpgc.katas.architecture.UseCase;
import software.ulpgc.katas.architecture.domain.Series;
import software.ulpgc.katas.architecture.ports.Input;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.architecture.ports.SeriesSerializer;

public class CalculateMultiplicationTableUseCase implements UseCase {
    private final SeriesSerializer serializer;

    public CalculateMultiplicationTableUseCase(SeriesSerializer serializer) {
        this.serializer = serializer;
    }

    @Override
    public Output execute(Input input) {
        Series result = calculate(input.get("n").asInteger());
        return () -> serializer.serialize(result);
    }

    private Series calculate(int n) {
        Series series = new Series();
        for (int i = 1; i < 11; i++) {
            series = series.put(n*i);
        }
        return series;
    }
}
