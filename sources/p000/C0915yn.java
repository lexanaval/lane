package p000;

/* JADX INFO: renamed from: yn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0915yn {

    /* JADX INFO: renamed from: a */
    public boolean f42085a;

    /* JADX INFO: renamed from: b */
    public long f42086b;

    /* JADX INFO: renamed from: a */
    public final long m12685a() {
        if (this.f42085a) {
            return Long.MAX_VALUE;
        }
        return Math.max(0L, this.f42086b - System.nanoTime());
    }
}
