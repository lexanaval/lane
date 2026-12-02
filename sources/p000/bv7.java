package p000;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bv7 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3297i;

    /* JADX INFO: renamed from: j */
    public final Runnable f3298j;

    public /* synthetic */ bv7(Runnable runnable, byte b) {
        this.f3297i = b;
        this.f3298j = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f3297i;
        Runnable runnable = this.f3298j;
        switch (b) {
            case 0:
                try {
                    runnable.run();
                } catch (Exception e) {
                    tt4.m10393s("Executor", "Background execution failure.", e);
                    return;
                }
                break;
            case 1:
                runnable.run();
                break;
            default:
                Process.setThreadPriority(0);
                runnable.run();
                break;
        }
    }

    public final String toString() {
        switch (this.f3297i) {
            case 1:
                return this.f3298j.toString();
            default:
                return super.toString();
        }
    }
}
