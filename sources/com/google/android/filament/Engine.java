package com.google.android.filament;

import p000.bf2;
import p000.fr2;
import p000.ov6;
import p000.s36;
import p000.xs2;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class Engine {

    /* JADX INFO: renamed from: a */
    public long f4713a;

    /* JADX INFO: renamed from: b */
    public final TransformManager f4714b;

    static {
        ov6.m8172C(5);
        ov6.m8172C(4);
    }

    public Engine(long j) {
        this.f4713a = j;
        long jNGetTransformManager = nGetTransformManager(j);
        TransformManager transformManager = new TransformManager();
        transformManager.f4726a = jNGetTransformManager;
        this.f4714b = transformManager;
        nGetLightManager(j);
        nGetRenderableManager(j);
        new EntityManager(nGetEntityManager(j));
    }

    /* JADX INFO: renamed from: d */
    public static void m1838d(boolean z) {
        if (z) {
            return;
        }
        fr2.m3619r("Object couldn't be destroyed (double destroy()?)");
    }

    public static native long nBuilderBuild(long j);

    public static native long nCreateBuilder();

    private static native long nCreateCamera(long j, int i);

    private static native long nCreateFence(long j);

    private static native long nCreateRenderer(long j);

    private static native long nCreateScene(long j);

    private static native long nCreateSwapChain(long j, Object obj, long j2);

    private static native long nCreateSwapChainHeadless(long j, int i, int i2, long j2);

    private static native long nCreateView(long j);

    public static native void nDestroyBuilder(long j);

    private static native void nDestroyCameraComponent(long j, int i);

    private static native void nDestroyEngine(long j);

    private static native void nDestroyEntity(long j, int i);

    private static native boolean nDestroyFence(long j, long j2);

    private static native boolean nDestroyIndirectLight(long j, long j2);

    private static native boolean nDestroyRenderer(long j, long j2);

    private static native boolean nDestroyScene(long j, long j2);

    private static native boolean nDestroySwapChain(long j, long j2);

    private static native boolean nDestroyTexture(long j, long j2);

    private static native boolean nDestroyView(long j, long j2);

    private static native void nFlush(long j);

    private static native void nFlushAndWait(long j);

    private static native long nGetEntityManager(long j);

    private static native long nGetJobSystem(long j);

    private static native long nGetLightManager(long j);

    private static native long nGetRenderableManager(long j);

    private static native long nGetTransformManager(long j);

    /* JADX INFO: renamed from: e */
    public final Camera m1839e(int i) {
        long jNCreateCamera = nCreateCamera(getNativeObject(), i);
        if (jNCreateCamera == 0) {
            fr2.m3619r("Couldn't create Camera");
            return null;
        }
        Camera camera = new Camera();
        camera.f4712a = jNCreateCamera;
        return camera;
    }

    /* JADX INFO: renamed from: f */
    public final Fence m1840f() {
        long jNCreateFence = nCreateFence(getNativeObject());
        if (jNCreateFence == 0) {
            fr2.m3619r("Couldn't create Fence");
            return null;
        }
        Fence fence = new Fence();
        fence.f4716a = jNCreateFence;
        return fence;
    }

    /* JADX INFO: renamed from: g */
    public final Renderer m1841g() {
        long jNCreateRenderer = nCreateRenderer(getNativeObject());
        if (jNCreateRenderer == 0) {
            fr2.m3619r("Couldn't create Renderer");
            return null;
        }
        Renderer renderer = new Renderer();
        renderer.f4719a = jNCreateRenderer;
        return renderer;
    }

    public long getNativeJobSystem() {
        if (this.f4713a != 0) {
            return nGetJobSystem(getNativeObject());
        }
        fr2.m3619r("Calling method on destroyed Engine");
        return 0L;
    }

    public long getNativeObject() {
        long j = this.f4713a;
        if (j != 0) {
            return j;
        }
        fr2.m3619r("Calling method on destroyed Engine");
        return 0L;
    }

    /* JADX INFO: renamed from: h */
    public final Scene m1842h() {
        long jNCreateScene = nCreateScene(getNativeObject());
        if (jNCreateScene == 0) {
            fr2.m3619r("Couldn't create Scene");
            return null;
        }
        Scene scene = new Scene();
        scene.f4721a = jNCreateScene;
        return scene;
    }

    /* JADX INFO: renamed from: i */
    public final SwapChain m1843i() {
        long jNCreateSwapChainHeadless = nCreateSwapChainHeadless(getNativeObject(), 64, 64, 1L);
        if (jNCreateSwapChainHeadless != 0) {
            return new SwapChain(jNCreateSwapChainHeadless, null);
        }
        fr2.m3619r("Couldn't create SwapChain");
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final SwapChain m1844j(long j, Object obj) {
        if (!s36.m9573a().mo8639b(obj)) {
            bf2.m1140k(obj, "Invalid surface ");
            return null;
        }
        long jNCreateSwapChain = nCreateSwapChain(getNativeObject(), obj, j);
        if (jNCreateSwapChain != 0) {
            return new SwapChain(jNCreateSwapChain, obj);
        }
        fr2.m3619r("Couldn't create SwapChain");
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final View m1845k() {
        long jNCreateView = nCreateView(getNativeObject());
        if (jNCreateView == 0) {
            fr2.m3619r("Couldn't create View");
            return null;
        }
        View view = new View();
        view.f4728b = new xs2(0, 0, (byte) 4);
        view.f4727a = jNCreateView;
        return view;
    }

    /* JADX INFO: renamed from: l */
    public final void m1846l() {
        nDestroyEngine(getNativeObject());
        this.f4713a = 0L;
    }

    /* JADX INFO: renamed from: m */
    public final void m1847m(int i) {
        nDestroyCameraComponent(getNativeObject(), i);
    }

    /* JADX INFO: renamed from: n */
    public final void m1848n(int i) {
        nDestroyEntity(getNativeObject(), i);
    }

    /* JADX INFO: renamed from: o */
    public final void m1849o(Fence fence) {
        long nativeObject = getNativeObject();
        long j = fence.f4716a;
        if (j == 0) {
            fr2.m3619r("Calling method on destroyed Fence");
        } else {
            m1838d(nDestroyFence(nativeObject, j));
            fence.f4716a = 0L;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m1850p(IndirectLight indirectLight) {
        long nativeObject = getNativeObject();
        long j = indirectLight.f4717a;
        if (j == 0) {
            fr2.m3619r("Calling method on destroyed IndirectLight");
        } else {
            m1838d(nDestroyIndirectLight(nativeObject, j));
            indirectLight.f4717a = 0L;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m1851q(Renderer renderer) {
        m1838d(nDestroyRenderer(getNativeObject(), renderer.m1879c()));
        renderer.f4719a = 0L;
    }

    /* JADX INFO: renamed from: r */
    public final void m1852r(Scene scene) {
        m1838d(nDestroyScene(getNativeObject(), scene.m1885c()));
        scene.f4721a = 0L;
    }

    /* JADX INFO: renamed from: s */
    public final void m1853s(SwapChain swapChain) {
        long nativeObject = getNativeObject();
        long j = swapChain.f4724b;
        if (j == 0) {
            fr2.m3619r("Calling method on destroyed SwapChain");
        } else {
            m1838d(nDestroySwapChain(nativeObject, j));
            swapChain.f4724b = 0L;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m1854t(Texture texture) {
        m1838d(nDestroyTexture(getNativeObject(), texture.getNativeObject()));
        texture.f4725a = 0L;
    }

    /* JADX INFO: renamed from: u */
    public final void m1855u(View view) {
        m1838d(nDestroyView(getNativeObject(), view.m1900a()));
        view.f4727a = 0L;
    }

    /* JADX INFO: renamed from: v */
    public final void m1856v() {
        nFlush(getNativeObject());
    }

    /* JADX INFO: renamed from: w */
    public final void m1857w() {
        nFlushAndWait(getNativeObject());
    }
}
