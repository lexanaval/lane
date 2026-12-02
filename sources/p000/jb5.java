package p000;

import android.os.Binder;
import android.os.Process;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jb5 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ n80 f15987a;

    public jb5(n80 n80Var) {
        this.f15987a = n80Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        n80 n80Var = this.f15987a;
        n80Var.f23424l.set(true);
        try {
            Process.setThreadPriority(10);
            n80Var.f23425m.m9969b();
            Binder.flushPendingCommands();
            n80Var.m7446a(null);
            return null;
        } catch (Throwable th) {
            try {
                n80Var.f23423k.set(true);
                throw th;
            } catch (Throwable th2) {
                n80Var.m7446a(null);
                throw th2;
            }
        }
    }
}
