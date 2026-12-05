package org.dynamisengine.vfx.api;

import org.dynamisengine.vectrix.geometry.FrustumPlanes;

public interface VfxFrameContext {
    @Deprecated(since = "0.1.0")
    long commandBuffer();

    /**
     * Preferred typed command-buffer seam.
     */
    default VfxCommandBufferRef commandBufferRef() {
        return new VfxCommandBufferRef(commandBuffer());
    }

    float[] cameraView();

    float[] cameraProjection();

    /** Six inward-facing world-space planes in Vectrix clip-plane order. */
    FrustumPlanes frustumPlanes();

    long frameIndex();
}
