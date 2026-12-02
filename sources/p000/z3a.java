package p000;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z3a {

    /* JADX INFO: renamed from: a */
    public final Object f42805a = new Object();

    /* JADX INFO: renamed from: b */
    public final h12 f42806b = new h12();

    /* JADX INFO: renamed from: c */
    public boolean f42807c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f42808d;

    /* JADX INFO: renamed from: e */
    public Object f42809e;

    /* JADX INFO: renamed from: f */
    public Exception f42810f;

    /* JADX INFO: renamed from: a */
    public final void m12873a(Executor executor, xr5 xr5Var) {
        this.f42806b.m4351l(new s2a(executor, xr5Var));
        m12886n();
    }

    /* JADX INFO: renamed from: b */
    public final void m12874b(Executor executor, yr5 yr5Var) {
        this.f42806b.m4351l(new s2a(executor, yr5Var));
        m12886n();
    }

    /* JADX INFO: renamed from: c */
    public final void m12875c(Executor executor, gs5 gs5Var) {
        this.f42806b.m4351l(new s2a(executor, gs5Var));
        m12886n();
    }

    /* JADX INFO: renamed from: d */
    public final z3a m12876d(Executor executor, on1 on1Var) {
        z3a z3aVar = new z3a();
        this.f42806b.m4351l(new z1a(executor, on1Var, z3aVar, (byte) 0));
        m12886n();
        return z3aVar;
    }

    /* JADX INFO: renamed from: e */
    public final z3a m12877e(Executor executor, on1 on1Var) {
        z3a z3aVar = new z3a();
        this.f42806b.m4351l(new z1a(executor, on1Var, z3aVar, (byte) 1));
        m12886n();
        return z3aVar;
    }

    /* JADX INFO: renamed from: f */
    public final Exception m12878f() {
        Exception exc;
        synchronized (this.f42805a) {
            exc = this.f42810f;
        }
        return exc;
    }

    /* JADX INFO: renamed from: g */
    public final Object m12879g() {
        Object obj;
        synchronized (this.f42805a) {
            tt4.m10389o("Task is not yet complete", this.f42807c);
            if (this.f42808d) {
                throw new CancellationException("Task is already canceled.");
            }
            Exception exc = this.f42810f;
            if (exc != null) {
                throw new ju7(exc);
            }
            obj = this.f42809e;
        }
        return obj;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m12880h() {
        boolean z;
        synchronized (this.f42805a) {
            z = this.f42807c;
        }
        return z;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m12881i() {
        boolean z;
        synchronized (this.f42805a) {
            z = false;
            if (this.f42807c && !this.f42808d && this.f42810f == null) {
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: j */
    public final void m12882j(Object obj) {
        synchronized (this.f42805a) {
            m12885m();
            this.f42807c = true;
            this.f42809e = obj;
        }
        this.f42806b.m4352m(this);
    }

    /* JADX INFO: renamed from: k */
    public final void m12883k(Exception exc) {
        tt4.m10388n(exc, "Exception must not be null");
        synchronized (this.f42805a) {
            m12885m();
            this.f42807c = true;
            this.f42810f = exc;
        }
        this.f42806b.m4352m(this);
    }

    /* JADX INFO: renamed from: l */
    public final void m12884l() {
        synchronized (this.f42805a) {
            if (this.f42807c) {
                return;
            }
            this.f42807c = true;
            this.f42808d = true;
            this.f42806b.m4352m(this);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m12885m() {
        String strConcat;
        if (this.f42807c) {
            if (!m12880h()) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excM12878f = m12878f();
            if (excM12878f != null) {
                strConcat = "failure";
            } else if (m12881i()) {
                strConcat = "result ".concat(String.valueOf(m12879g()));
            } else {
                strConcat = this.f42808d ? "cancellation" : "unknown issue";
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m12886n() {
        synchronized (this.f42805a) {
            if (this.f42807c) {
                this.f42806b.m4352m(this);
            }
        }
    }
}
