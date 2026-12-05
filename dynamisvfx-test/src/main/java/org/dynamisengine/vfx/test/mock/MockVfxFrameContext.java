package org.dynamisengine.vfx.test.mock;

import org.dynamisengine.vectrix.geometry.FrustumPlanes;

import org.dynamisengine.vfx.api.VfxFrameContext;

import java.util.Arrays;

public final class MockVfxFrameContext implements VfxFrameContext {
    private long commandBuffer;
    private float[] cameraView = identity();
    private float[] cameraProjection = identity();
    private FrustumPlanes frustumPlanes = new FrustumPlanes();
    private long frameIndex;

    @Override
    public long commandBuffer() {
        return commandBuffer;
    }

    public MockVfxFrameContext commandBuffer(long value) {
        this.commandBuffer = value;
        return this;
    }

    @Override
    public float[] cameraView() {
        return Arrays.copyOf(cameraView, cameraView.length);
    }

    public MockVfxFrameContext cameraView(float[] value) {
        this.cameraView = Arrays.copyOf(value, value.length);
        return this;
    }

    @Override
    public float[] cameraProjection() {
        return Arrays.copyOf(cameraProjection, cameraProjection.length);
    }

    public MockVfxFrameContext cameraProjection(float[] value) {
        this.cameraProjection = Arrays.copyOf(value, value.length);
        return this;
    }

    @Override
    public FrustumPlanes frustumPlanes() {
        return copyPlanes(frustumPlanes);
    }

    public MockVfxFrameContext frustumPlanes(FrustumPlanes value) {
        this.frustumPlanes = copyPlanes(value);
        return this;
    }

    @Override
    public long frameIndex() {
        return frameIndex;
    }

    public MockVfxFrameContext frameIndex(long value) {
        this.frameIndex = value;
        return this;
    }

    private static FrustumPlanes copyPlanes(FrustumPlanes source) {
        FrustumPlanes copy = new FrustumPlanes();
        System.arraycopy(source.x, 0, copy.x, 0, FrustumPlanes.COUNT);
        System.arraycopy(source.y, 0, copy.y, 0, FrustumPlanes.COUNT);
        System.arraycopy(source.z, 0, copy.z, 0, FrustumPlanes.COUNT);
        System.arraycopy(source.w, 0, copy.w, 0, FrustumPlanes.COUNT);
        return copy;
    }

    private static float[] identity() {
        return new float[] {
            1.0f, 0.0f, 0.0f, 0.0f,
            0.0f, 1.0f, 0.0f, 0.0f,
            0.0f, 0.0f, 1.0f, 0.0f,
            0.0f, 0.0f, 0.0f, 1.0f
        };
    }
}
