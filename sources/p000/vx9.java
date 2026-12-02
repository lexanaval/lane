package p000;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vx9 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f37803a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f37804b;

    public /* synthetic */ vx9(String str, boolean z) {
        this.f37803a = str;
        this.f37804b = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f37803a);
        thread.setDaemon(this.f37804b);
        return thread;
    }
}
