package p000;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n87 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23432i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Context f23433j;

    public /* synthetic */ n87(Context context, byte b) {
        this.f23432i = b;
        this.f23433j = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f23432i;
        byte b2 = 1;
        Context context = this.f23433j;
        switch (b) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new n87(context, b2));
                break;
            default:
                r00.m9116u0(context, new ExecutorC0779uz((byte) 1), r00.f29659t, false);
                break;
        }
    }
}
