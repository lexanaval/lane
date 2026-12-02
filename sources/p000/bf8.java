package p000;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bf8 implements n31 {

    /* JADX INFO: renamed from: b */
    public final af8 f2590b;
    private volatile bb1 closed;

    public bf8(af8 af8Var) {
        af8Var.getClass();
        this.f2590b = af8Var;
    }

    @Override // p000.n31
    /* JADX INFO: renamed from: a */
    public final void mo1156a(Throwable th) throws Exception {
        String message;
        if (this.closed != null) {
            return;
        }
        this.f2590b.close();
        if (th == null || (message = th.getMessage()) == null) {
            message = "Channel was cancelled";
        }
        this.closed = new bb1(new IOException(message, th));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.n31
    /* JADX INFO: renamed from: b */
    public final Throwable mo1157b() {
        Throwable th;
        bb1 bb1Var = this.closed;
        if (bb1Var == null || (th = bb1Var.f2403a) == 0) {
            return null;
        }
        if (th instanceof un1) {
            return ((un1) th).mo7678a();
        }
        return th instanceof CancellationException ? e72.m2807a(((CancellationException) th).getMessage(), bb1Var.f2403a) : new eb1(th);
    }

    @Override // p000.n31
    /* JADX INFO: renamed from: f */
    public final t01 mo1158f() throws Throwable {
        Throwable thMo1157b = mo1157b();
        if (thMo1157b == null) {
            return this.f2590b.mo285b();
        }
        throw thMo1157b;
    }

    @Override // p000.n31
    /* JADX INFO: renamed from: g */
    public final Object mo1159g(int i, nn1 nn1Var) throws Throwable {
        Throwable thMo1157b = mo1157b();
        if (thMo1157b == null) {
            return Boolean.valueOf(this.f2590b.mo286e(i));
        }
        throw thMo1157b;
    }

    @Override // p000.n31
    /* JADX INFO: renamed from: h */
    public final boolean mo1160h() {
        return this.f2590b.mo287r();
    }
}
