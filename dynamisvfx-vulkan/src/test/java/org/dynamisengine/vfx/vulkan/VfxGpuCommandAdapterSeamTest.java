package org.dynamisengine.vfx.vulkan;

import org.dynamisengine.vectrix.geometry.FrustumPlanes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.dynamisengine.vfx.api.VfxFrameContext;
import org.dynamisengine.vfx.vulkan.descriptor.VulkanVfxDescriptorSetLayout;
import org.dynamisengine.vfx.vulkan.internal.gpu.VfxGpuCommandAdapter;
import org.dynamisengine.vfx.vulkan.descriptor.VulkanVfxFrameUniforms;
import org.junit.jupiter.api.Test;

class VfxGpuCommandAdapterSeamTest {
    @Test
    void frameUniformsWriteSixInterleavedPlaneVectorsAfterTheCamera() {
        var bytes = VulkanVfxFrameUniforms.createBuffer();
        VulkanVfxFrameUniforms.write(bytes, new MinimalFrameContext(), 4f);
        for (int i = 0; i < 24; i++) {
            assertEquals(i + 0.25f, bytes.getFloat(144 + i * Float.BYTES));
        }
        assertEquals(4f, bytes.getFloat(244));
    }

    @Test
    void resolveCommandBufferRoutesThroughInternalAdapter() {
        TrackingAdapter adapter = new TrackingAdapter();
        VulkanVfxDescriptorSetLayout layout = VulkanVfxDescriptorSetLayout.create(1L);
        VulkanVfxService service = new VulkanVfxService(1L, null, null, layout, adapter);

        long resolved = service.resolveCommandBuffer(new MinimalFrameContext());

        assertTrue(adapter.called);
        assertEquals(777L, resolved);

        service.destroy();
        layout.destroy(1L);
    }

    private static final class TrackingAdapter implements VfxGpuCommandAdapter {
        private boolean called;

        @Override
        public long commandBuffer(final VfxFrameContext frameContext) {
            this.called = true;
            return 777L;
        }
    }

    private static final class MinimalFrameContext implements VfxFrameContext {
        @Override
        public long commandBuffer() {
            return 42L;
        }

        @Override
        public float[] cameraView() {
            return new float[16];
        }

        @Override
        public float[] cameraProjection() {
            return new float[16];
        }

        @Override
        public FrustumPlanes frustumPlanes() {
            FrustumPlanes planes = new FrustumPlanes();
            for (int i = 0; i < FrustumPlanes.COUNT; i++) {
                planes.x[i] = 4 * i + 0.25f;
                planes.y[i] = 4 * i + 1.25f;
                planes.z[i] = 4 * i + 2.25f;
                planes.w[i] = 4 * i + 3.25f;
            }
            return planes;
        }

        @Override
        public long frameIndex() {
            return 0L;
        }
    }
}
