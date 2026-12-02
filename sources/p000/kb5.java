package p000;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kb5 extends FutureTask {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ n80 f17564i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb5(n80 n80Var, jb5 jb5Var) {
        super(jb5Var);
        this.f17564i = n80Var;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        n80 n80Var = this.f17564i;
        AtomicBoolean atomicBoolean = n80Var.f23424l;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            n80Var.m7446a(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            n80Var.m7446a(null);
        } catch (ExecutionException e2) {
            b85.m943m("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            b85.m943m("An error occurred while executing doInBackground()", th);
        }
    }
}
