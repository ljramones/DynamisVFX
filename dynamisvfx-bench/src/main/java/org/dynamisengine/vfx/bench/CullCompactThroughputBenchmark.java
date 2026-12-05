package org.dynamisengine.vfx.bench;

import org.dynamisengine.vectrix.geometry.FrustumIntersection;
import org.dynamisengine.vectrix.core.Matrix4f;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
@State(Scope.Benchmark)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 2)
@Fork(1)
public class CullCompactThroughputBenchmark {
    @Param({"1024", "16384", "65536"})
    public int particleCount;

    private FrustumIntersection frustum;
    private float[] positions;

    @Setup
    public void setup() {
        frustum = new FrustumIntersection(new Matrix4f().setOrthoLH(-80f, 80f, -80f, 80f, -0.1f, 120f));

        positions = new float[particleCount * 3];
        Random rng = new Random(99L);
        for (int i = 0; i < positions.length; i++) {
            positions[i] = (rng.nextFloat() - 0.5f) * 200.0f;
        }
    }

    @Benchmark
    public int frustumTestAll() {
        int visible = 0;
        for (int i = 0; i < particleCount; i++) {
            int base = i * 3;
            if (frustum.testSphere(positions[base], positions[base + 1], positions[base + 2], 0.1f)) {
                visible++;
            }
        }
        return visible;
    }
}
