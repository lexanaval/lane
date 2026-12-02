package p000;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cg5 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final String f4254a;

    /* JADX INFO: renamed from: b */
    public final ThreadFactory f4255b = Executors.defaultThreadFactory();

    public cg5(String str) {
        this.f4254a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f4255b.newThread(new bv7(runnable, (byte) 2));
        threadNewThread.setName(this.f4254a);
        return threadNewThread;
    }
}
