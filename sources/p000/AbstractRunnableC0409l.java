package p000;

import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: l */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC0409l extends xy2 implements Runnable {

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ int f18873s = 0;

    /* JADX INFO: renamed from: p */
    public up4 f18874p;

    /* JADX INFO: renamed from: q */
    public Class f18875q;

    /* JADX INFO: renamed from: r */
    public Object f18876r;

    public AbstractRunnableC0409l(up4 up4Var, Class cls, Object obj) {
        this.f18874p = up4Var;
        this.f18875q = cls;
        this.f18876r = obj;
    }

    @Override // p000.AbstractC0781v0
    /* JADX INFO: renamed from: c */
    public final void mo831c() {
        up4 up4Var = this.f18874p;
        boolean z = false;
        if ((up4Var != null) & (this.f36339i instanceof C0335j0)) {
            Object obj = this.f36339i;
            if ((obj instanceof C0335j0) && ((C0335j0) obj).f15450a) {
                z = true;
            }
            up4Var.cancel(z);
        }
        this.f18874p = null;
        this.f18875q = null;
        this.f18876r = null;
    }

    @Override // p000.AbstractC0781v0
    /* JADX INFO: renamed from: i */
    public final String mo832i() {
        String str;
        up4 up4Var = this.f18874p;
        Class cls = this.f18875q;
        Object obj = this.f18876r;
        String strMo832i = super.mo832i();
        if (up4Var != null) {
            str = "inputFuture=[" + up4Var + "], ";
        } else {
            str = "";
        }
        if (cls == null || obj == null) {
            if (strMo832i != null) {
                return str.concat(strMo832i);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + obj + "]";
    }

    /* JADX INFO: renamed from: o */
    public Object mo5909o(Object obj, Throwable th) {
        z70 z70Var = (z70) obj;
        up4 up4VarApply = z70Var.apply(th);
        if (up4VarApply != null) {
            return up4VarApply;
        }
        fr2.m3614m(m15.m7062w("AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", z70Var));
        return null;
    }

    /* JADX INFO: renamed from: p */
    public void mo5910p(Object obj) {
        m10855m((up4) obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM347p;
        up4 up4Var = this.f18874p;
        Class cls = this.f18875q;
        Object obj = this.f18876r;
        if ((((up4Var == null) | (cls == null)) || (obj == null)) || (this.f36339i instanceof C0335j0)) {
            return;
        }
        this.f18874p = null;
        try {
            th = up4Var instanceof AbstractC0781v0 ? ((AbstractC0781v0) up4Var).m10856n() : null;
            objM347p = th == null ? AbstractC0021ak.m347p(up4Var) : null;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                cause = new NullPointerException("Future type " + up4Var.getClass() + " threw " + e.getClass() + " without a cause");
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            m10853k(objM347p);
            return;
        }
        if (!cls.isInstance(th)) {
            m10855m(up4Var);
            return;
        }
        try {
            Object objMo5909o = mo5909o(obj, th);
            this.f18875q = null;
            this.f18876r = null;
            mo5910p(objMo5909o);
        } catch (Throwable th2) {
            try {
                if (th2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                m10854l(th2);
            } finally {
                this.f18875q = null;
                this.f18876r = null;
            }
        }
    }
}
