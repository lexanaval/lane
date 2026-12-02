package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: bj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC0060bj implements Executor {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2708i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f2709j;

    public /* synthetic */ ExecutorC0060bj(Object obj, byte b) {
        this.f2708i = b;
        this.f2709j = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.f2708i;
        Object obj = this.f2709j;
        switch (b) {
            case 0:
                ((ViewTreeObserverOnGlobalLayoutListenerC0429lj) obj).postOnAnimation(runnable);
                break;
            case 1:
                ((Handler) obj).post(runnable);
                break;
            case 2:
                fh9.m3531f(((p25) obj).f26685p, runnable);
                break;
            case 3:
                fh9.m3531f(((g55) obj).f10525d, runnable);
                break;
            case 4:
                fh9.m3531f(((n65) obj).f23349l, runnable);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((h75) obj).m4406M(runnable);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((q85) obj).m8674E0(runnable);
                break;
            default:
                vp8 vp8Var = ((xh5) obj).f40306l;
                if (vp8Var.f37426a.getLooper() != Looper.myLooper()) {
                    vp8Var.f37426a.post(runnable);
                } else {
                    runnable.run();
                }
                break;
        }
    }
}
