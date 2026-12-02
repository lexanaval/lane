package com.google.android.filament;

import p000.fr2;
import p000.ov6;
import p000.xs2;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class View {

    /* JADX INFO: renamed from: a */
    public long f4727a;

    /* JADX INFO: renamed from: b */
    public xs2 f4728b;

    /* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
    private static class InternalOnPickCallback implements Runnable {
        float mDepth;
        float mFragCoordsX;
        float mFragCoordsY;
        float mFragCoordsZ;
        int mRenderable;

        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    static {
        ov6.m8172C(2);
        ov6.m8172C(2);
        ov6.m8172C(2);
    }

    private static native void nSetBlendMode(long j, int i);

    private static native void nSetCamera(long j, long j2);

    private static native void nSetScene(long j, long j2);

    private static native void nSetViewport(long j, int i, int i2, int i3, int i4);

    /* JADX INFO: renamed from: a */
    public final long m1900a() {
        long j = this.f4727a;
        if (j != 0) {
            return j;
        }
        fr2.m3619r("Calling method on destroyed View");
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public final void m1901b() {
        nSetBlendMode(m1900a(), ov6.m8171B(2));
    }

    /* JADX INFO: renamed from: c */
    public final void m1902c(Camera camera) {
        nSetCamera(m1900a(), camera == null ? 0L : camera.m1831a());
    }

    /* JADX INFO: renamed from: d */
    public final void m1903d(Scene scene) {
        nSetScene(m1900a(), scene == null ? 0L : scene.m1885c());
    }

    /* JADX INFO: renamed from: e */
    public final void m1904e(xs2 xs2Var) {
        this.f4728b = xs2Var;
        long jM1900a = m1900a();
        xs2 xs2Var2 = this.f4728b;
        xs2Var2.getClass();
        nSetViewport(jM1900a, 0, 0, xs2Var2.f40830j, xs2Var2.f40831k);
    }
}
