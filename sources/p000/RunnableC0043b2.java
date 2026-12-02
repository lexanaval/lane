package p000;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: b2 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0043b2 extends xy2 implements Runnable {

    /* JADX INFO: renamed from: p */
    public up4 f1957p;

    /* JADX INFO: renamed from: q */
    public Object f1958q;

    /* JADX INFO: renamed from: o */
    public static RunnableC0043b2 m830o(up4 up4Var, u83 u83Var, Executor executor) {
        RunnableC0043b2 runnableC0043b2 = new RunnableC0043b2();
        up4Var.getClass();
        runnableC0043b2.f1957p = up4Var;
        runnableC0043b2.f1958q = u83Var;
        up4Var.mo2098a(runnableC0043b2, qr4.m8887C(executor, runnableC0043b2));
        return runnableC0043b2;
    }

    @Override // p000.AbstractC0781v0
    /* JADX INFO: renamed from: c */
    public final void mo831c() {
        up4 up4Var = this.f1957p;
        boolean z = false;
        if ((up4Var != null) & (this.f36339i instanceof C0335j0)) {
            Object obj = this.f36339i;
            if ((obj instanceof C0335j0) && ((C0335j0) obj).f15450a) {
                z = true;
            }
            up4Var.cancel(z);
        }
        this.f1957p = null;
        this.f1958q = null;
    }

    @Override // p000.AbstractC0781v0
    /* JADX INFO: renamed from: i */
    public final String mo832i() {
        String str;
        up4 up4Var = this.f1957p;
        Object obj = this.f1958q;
        String strMo832i = super.mo832i();
        if (up4Var != null) {
            str = "inputFuture=[" + up4Var + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (strMo832i != null) {
                return str.concat(strMo832i);
            }
            return null;
        }
        return str + "function=[" + obj + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        up4 up4Var = this.f1957p;
        Object obj = this.f1958q;
        if (((this.f36339i instanceof C0335j0) | (up4Var == null)) || (obj == null)) {
            return;
        }
        this.f1957p = null;
        if (up4Var.isCancelled()) {
            m10855m(up4Var);
            return;
        }
        try {
            try {
                Object objApply = ((u83) obj).apply(AbstractC0021ak.m347p(up4Var));
                this.f1958q = null;
                m10853k(objApply);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    m10854l(th);
                } finally {
                    this.f1958q = null;
                }
            }
        } catch (Error e) {
            m10854l(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            m10854l(e2.getCause());
        } catch (Exception e3) {
            m10854l(e3);
        }
    }
}
