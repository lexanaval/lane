package com.google.android.filament.gltfio;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class FilamentInstance {

    /* JADX INFO: renamed from: a */
    public long f4733a;

    /* JADX INFO: renamed from: b */
    public Animator f4734b;

    private static native long nGetAnimator(long j);

    /* JADX INFO: renamed from: a */
    public final Animator m1919a() {
        Animator animator = this.f4734b;
        if (animator != null) {
            return animator;
        }
        long jNGetAnimator = nGetAnimator(this.f4733a);
        Animator animator2 = new Animator();
        animator2.f4729a = jNGetAnimator;
        this.f4734b = animator2;
        return animator2;
    }
}
