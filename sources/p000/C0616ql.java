package p000;

import android.os.CancellationSignal;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: ql */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0616ql {

    /* JADX INFO: renamed from: a */
    public final kg1 f28929a;

    /* JADX INFO: renamed from: b */
    public final C0769up f28930b;

    public C0616ql(kg1 kg1Var) {
        kg1Var.getApplicationContext().getClass();
        C0769up c0769up = new C0769up((byte) 10);
        this.f28929a = kg1Var;
        this.f28930b = c0769up;
    }

    /* JADX INFO: renamed from: a */
    public static final void m8743a(AtomicBoolean atomicBoolean, t61 t61Var, vl7 vl7Var, Executor executor, CancellationSignal cancellationSignal, kc3 kc3Var, C0616ql c0616ql, ck7 ck7Var, vc3 vc3Var) {
        if (atomicBoolean.compareAndSet(false, true)) {
            m8744b(vl7Var, executor, cancellationSignal, kc3Var, c0616ql, ck7Var);
            t61Var.mo913k(vc3Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8744b(vl7 vl7Var, Executor executor, CancellationSignal cancellationSignal, kc3 kc3Var, C0616ql c0616ql, ck7 ck7Var) {
        vl7Var.f37251a.set(null);
        RunnableC0579pl runnableC0579pl = new RunnableC0579pl(kc3Var, c0616ql, ck7Var, (byte) 0);
        if (z14.m12812k(Looper.myLooper(), Looper.getMainLooper())) {
            runnableC0579pl.run();
        } else {
            executor.execute(runnableC0579pl);
        }
        cancellationSignal.cancel();
    }
}
