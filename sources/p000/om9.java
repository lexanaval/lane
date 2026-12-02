package p000;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class om9 {

    /* JADX INFO: renamed from: a */
    public final int f25919a;

    /* JADX INFO: renamed from: b */
    public float f25920b;

    /* JADX INFO: renamed from: c */
    public final Interpolator f25921c;

    /* JADX INFO: renamed from: d */
    public final short f25922d;

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public om9(int i, Interpolator interpolator, long j) {
        this.f25919a = i;
        this.f25921c = interpolator;
        this.f25922d = (int) j;
    }

    /* JADX INFO: renamed from: a */
    public float mo7670a() {
        return 1.0f;
    }

    /* JADX INFO: renamed from: b */
    public long mo7671b() {
        return this.f25922d;
    }

    /* JADX INFO: renamed from: c */
    public float mo7672c() {
        float f = this.f25920b;
        Interpolator interpolator = this.f25921c;
        return interpolator != null ? interpolator.getInterpolation(f) : f;
    }

    /* JADX INFO: renamed from: d */
    public int mo7673d() {
        return this.f25919a;
    }

    /* JADX INFO: renamed from: e */
    public void mo7674e(float f) {
        this.f25920b = f;
    }
}
