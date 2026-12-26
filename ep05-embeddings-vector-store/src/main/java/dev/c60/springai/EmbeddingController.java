package dev.c60.springai;

import java.util.Arrays;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
class EmbeddingController {

    private final EmbeddingModel embeddingModel;

    EmbeddingController(EmbeddingModel embeddingModel) {
        this.embeddingModel = embeddingModel;
    }

    @GetMapping("/embed")
    String embed(@RequestParam String text) {
        float[] vector = embeddingModel.embed(text);
        return vector.length + " numbers, starting with "
                + Arrays.toString(Arrays.copyOf(vector, 4));
    }

    @GetMapping("/similarity")
    String similarity(@RequestParam String a, @RequestParam String b) {
        float[] x = embeddingModel.embed(a);
        float[] y = embeddingModel.embed(b);
        double dot = 0, nx = 0, ny = 0;
        for (int i = 0; i < x.length; i++) {
            dot += x[i] * y[i];
            nx += x[i] * x[i];
            ny += y[i] * y[i];
        }
        return String.format("%.2f", dot / Math.sqrt(nx * ny));
    }
}
