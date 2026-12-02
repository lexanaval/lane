package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ir2 extends jr2 {

    /* JADX INFO: renamed from: k */
    public final Runnable f15049k;

    public ir2(long j, Runnable runnable) {
        super(j);
        this.f15049k = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15049k.run();
    }

    @Override // p000.jr2
    public final String toString() {
        return super.toString() + this.f15049k;
    }
}
