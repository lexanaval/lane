package p000;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: uz */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC0779uz implements Executor {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36300i;

    public /* synthetic */ ExecutorC0779uz(byte b) {
        this.f36300i = b;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f36300i) {
            case 0:
                C0816vz.m11162N().f37837b.f26675c.execute(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
