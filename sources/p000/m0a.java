package p000;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m0a implements Executor {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ m0a f20652j = new m0a(0);

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ m0a f20653k = new m0a(1);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20654i;

    public /* synthetic */ m0a(byte b) {
        this.f20654i = b;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f20654i) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
