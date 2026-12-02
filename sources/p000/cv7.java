package p000;

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cv7 implements Executor {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5149i;

    /* JADX INFO: renamed from: j */
    public final Object f5150j;

    public cv7() {
        this.f5149i = (byte) 2;
        gz9 gz9Var = new gz9(Looper.getMainLooper());
        Looper.getMainLooper();
        this.f5150j = gz9Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.f5149i;
        Object obj = this.f5150j;
        switch (b) {
            case 0:
                ((ExecutorService) obj).execute(new bv7(runnable, (byte) 0));
                break;
            case 1:
                ((gz9) obj).post(runnable);
                break;
            default:
                ((gz9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ cv7(Object obj, byte b) {
        this.f5149i = b;
        this.f5150j = obj;
    }
}
