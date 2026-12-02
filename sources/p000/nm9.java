package p000;

import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nm9 extends om9 {

    /* JADX INFO: renamed from: e */
    public final WindowInsetsAnimation f24076e;

    public nm9(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f24076e = windowInsetsAnimation;
    }

    @Override // p000.om9
    /* JADX INFO: renamed from: a */
    public final float mo7670a() {
        return this.f24076e.getAlpha();
    }

    @Override // p000.om9
    /* JADX INFO: renamed from: b */
    public final long mo7671b() {
        return this.f24076e.getDurationMillis();
    }

    @Override // p000.om9
    /* JADX INFO: renamed from: c */
    public final float mo7672c() {
        return this.f24076e.getInterpolatedFraction();
    }

    @Override // p000.om9
    /* JADX INFO: renamed from: d */
    public final int mo7673d() {
        return this.f24076e.getTypeMask();
    }

    @Override // p000.om9
    /* JADX INFO: renamed from: e */
    public final void mo7674e(float f) {
        this.f24076e.setFraction(f);
    }
}
