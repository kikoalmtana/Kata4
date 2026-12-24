package software.ulpgc.katas.architecture.usecases;

import software.ulpgc.katas.architecture.UseCase;
import software.ulpgc.katas.architecture.domain.Series;
import software.ulpgc.katas.architecture.ports.Input;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.architecture.ports.SeriesSerializer;

public class CalculateMultiplicationTableUseCase implements UseCase {
    private final SeriesSerializer seriesSerializer;

    public CalculateMultiplicationTableUseCase(SeriesSerializer seriesSerializer) {
        this.seriesSerializer = seriesSerializer;
    }

    @Override
    public Output execute(Input input) {
        Series series = calculate(input.get("n").asInteger());
        return () -> seriesSerializer.serialize(series);
    }

    private Series calculate(int n) {
        Series series = new Series();
        for (int i = 1; i < 11; i++) {
            series = series.put(n*i);
        }
        return series;
    }
}
