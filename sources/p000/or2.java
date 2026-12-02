package p000;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class or2 implements fb8 {

    /* JADX INFO: renamed from: i */
    public final fb8 f26101i;

    /* JADX INFO: renamed from: j */
    public final long f26102j;

    /* JADX INFO: renamed from: k */
    public final boolean f26103k;

    /* JADX INFO: renamed from: l */
    public boolean f26104l;

    /* JADX INFO: renamed from: m */
    public long f26105m;

    /* JADX INFO: renamed from: n */
    public boolean f26106n;

    /* JADX INFO: renamed from: o */
    public boolean f26107o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ qr2 f26108p;

    public or2(qr2 qr2Var, fb8 fb8Var, long j, boolean z) {
        fb8Var.getClass();
        this.f26108p = qr2Var;
        this.f26101i = fb8Var;
        this.f26102j = j;
        this.f26103k = z;
        this.f26106n = z;
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: R */
    public final void mo2418R(long j, s01 s01Var) throws IOException {
        if (this.f26107o) {
            fr2.m3619r("closed");
            return;
        }
        long j2 = this.f26102j;
        if (j2 != -1 && this.f26105m + j > j2) {
            StringBuilder sbM10176s = tc5.m10176s(j2, "expected ", " bytes but received ");
            sbM10176s.append(this.f26105m + j);
            throw new ProtocolException(sbM10176s.toString());
        }
        try {
            if (this.f26106n) {
                this.f26106n = false;
            }
            this.f26101i.mo2418R(j, s01Var);
            this.f26105m += j;
        } catch (IOException e) {
            IOException iOExceptionM8119g = m8119g(e);
            iOExceptionM8119g.getClass();
            throw iOExceptionM8119g;
        }
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: c */
    public final mz8 mo2419c() {
        return this.f26101i.mo2419c();
    }

    @Override // p000.fb8, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f26107o) {
            return;
        }
        this.f26107o = true;
        long j = this.f26102j;
        if (j != -1 && this.f26105m != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            m8118f();
            m8119g(null);
        } catch (IOException e) {
            IOException iOExceptionM8119g = m8119g(e);
            iOExceptionM8119g.getClass();
            throw iOExceptionM8119g;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m8118f() {
        this.f26101i.close();
    }

    @Override // p000.fb8, java.io.Flushable
    public final void flush() throws IOException {
        try {
            m8120i();
        } catch (IOException e) {
            IOException iOExceptionM8119g = m8119g(e);
            iOExceptionM8119g.getClass();
            throw iOExceptionM8119g;
        }
    }

    /* JADX INFO: renamed from: g */
    public final IOException m8119g(IOException iOException) {
        if (this.f26104l) {
            return iOException;
        }
        this.f26104l = true;
        return qr2.m8879a(this.f26108p, this.f26103k, iOException, 4);
    }

    /* JADX INFO: renamed from: i */
    public final void m8120i() {
        this.f26101i.flush();
    }

    public final String toString() {
        return or2.class.getSimpleName() + '(' + this.f26101i + ')';
    }
}
