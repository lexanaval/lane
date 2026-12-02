package p000;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class da3 extends rr1 {

    /* JADX INFO: renamed from: c */
    public final Context f5764c;

    /* JADX INFO: renamed from: d */
    public lr1 f5765d;

    /* JADX INFO: renamed from: e */
    public Executor f5766e;

    /* JADX INFO: renamed from: f */
    public CancellationSignal f5767f;

    /* JADX INFO: renamed from: g */
    public final pr1 f5768g;

    public da3(Context context) {
        context.getClass();
        this.f5764c = context;
        this.f5768g = new pr1(this, new Handler(Looper.getMainLooper()), (byte) 2);
    }
}
