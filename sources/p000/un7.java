package p000;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class un7 extends Thread {

    /* JADX INFO: renamed from: i */
    public final byte f35931i;

    public un7(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f35931i = (byte) 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f35931i);
        super.run();
    }
}
