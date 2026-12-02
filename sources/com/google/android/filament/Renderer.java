package com.google.android.filament;

import p000.fr2;
import p000.lm7;
import p000.xa1;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class Renderer {

    /* JADX INFO: renamed from: a */
    public long f4719a;

    /* JADX INFO: renamed from: b */
    public lm7 f4720b;

    private static native boolean nBeginFrame(long j, long j2, long j3);

    private static native void nEndFrame(long j);

    private static native void nRender(long j, long j2);

    private static native void nSetClearOptions(long j, float f, float f2, float f3, float f4, boolean z, boolean z2);

    private static native void nSetDisplayInfo(long j, float f);

    /* JADX INFO: renamed from: a */
    public final boolean m1877a(SwapChain swapChain, long j) {
        long jM1879c = m1879c();
        long j2 = swapChain.f4724b;
        if (j2 != 0) {
            return nBeginFrame(jM1879c, j2, j);
        }
        fr2.m3619r("Calling method on destroyed SwapChain");
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m1878b() {
        nEndFrame(m1879c());
    }

    /* JADX INFO: renamed from: c */
    public final long m1879c() {
        long j = this.f4719a;
        if (j != 0) {
            return j;
        }
        fr2.m3619r("Calling method on destroyed Renderer");
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public final void m1880d(View view) {
        nRender(m1879c(), view.m1900a());
    }

    /* JADX INFO: renamed from: e */
    public final void m1881e(xa1 xa1Var) {
        long jM1879c = m1879c();
        float[] fArr = (float[]) xa1Var.f40004k;
        nSetClearOptions(jM1879c, fArr[0], fArr[1], fArr[2], fArr[3], xa1Var.f40003j, true);
    }

    /* JADX INFO: renamed from: f */
    public final void m1882f(lm7 lm7Var) {
        this.f4720b = lm7Var;
        nSetDisplayInfo(m1879c(), lm7Var.f20064a);
    }
}
