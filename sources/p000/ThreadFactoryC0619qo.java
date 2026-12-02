package p000;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: qo */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC0619qo implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f29103a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f29103a) {
            case 0:
                Thread thread = new Thread(runnable, "lane-push-avatar");
                thread.setDaemon(true);
                return thread;
            default:
                return new Thread(runnable, "ExoPlayer:BackgroundExecutor");
        }
    }
}
