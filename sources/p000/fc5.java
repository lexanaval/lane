package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fc5 extends AbstractC0632r0 implements Runnable {

    /* JADX INFO: renamed from: p */
    public final Runnable f9190p;

    public fc5(Runnable runnable) {
        runnable.getClass();
        this.f9190p = runnable;
    }

    @Override // p000.AbstractC0781v0
    /* JADX INFO: renamed from: i */
    public final String mo832i() {
        return "task=[" + this.f9190p + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f9190p.run();
        } catch (Throwable th) {
            m10854l(th);
            throw th;
        }
    }
}
