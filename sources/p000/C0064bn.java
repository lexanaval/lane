package p000;

import android.graphics.PathMeasure;

/* JADX INFO: renamed from: bn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0064bn {

    /* JADX INFO: renamed from: a */
    public final PathMeasure f2956a;

    public C0064bn(PathMeasure pathMeasure) {
        this.f2956a = pathMeasure;
    }

    /* JADX INFO: renamed from: a */
    public final void m1223a(float f, float f2, C0951zm c0951zm) {
        if (c0951zm == null) {
            px7.m8575l("Unable to obtain android.graphics.Path");
        } else {
            this.f2956a.getSegment(f, f2, c0951zm.f43576a, true);
        }
    }
}
