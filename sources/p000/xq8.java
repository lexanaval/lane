package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xq8 extends tq8 {

    /* JADX INFO: renamed from: k */
    public final Runnable f40791k;

    public xq8(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.f40791k = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f40791k.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f40791k;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(iz1.m5334B(runnable));
        sb.append(", ");
        sb.append(this.f34547i);
        sb.append(", ");
        return tc5.m10172o(sb, this.f34548j ? "Blocking" : "Non-blocking", ']');
    }
}
