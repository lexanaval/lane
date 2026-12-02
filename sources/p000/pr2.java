package p000;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pr2 extends d23 {

    /* JADX INFO: renamed from: j */
    public final long f27714j;

    /* JADX INFO: renamed from: k */
    public final boolean f27715k;

    /* JADX INFO: renamed from: l */
    public long f27716l;

    /* JADX INFO: renamed from: m */
    public boolean f27717m;

    /* JADX INFO: renamed from: n */
    public boolean f27718n;

    /* JADX INFO: renamed from: o */
    public boolean f27719o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ qr2 f27720p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr2(qr2 qr2Var, ze8 ze8Var, long j, boolean z) {
        super(ze8Var);
        ze8Var.getClass();
        this.f27720p = qr2Var;
        this.f27714j = j;
        this.f27715k = z;
        this.f27717m = true;
        if (j == 0) {
            m8482f(null);
        }
    }

    @Override // p000.d23, p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) throws IOException {
        qr2 qr2Var = this.f27720p;
        s01Var.getClass();
        if (this.f27719o) {
            fr2.m3619r("closed");
            return 0L;
        }
        try {
            long jMo1811L = this.f5383i.mo1811L(j, s01Var);
            if (this.f27717m) {
                this.f27717m = false;
            }
            if (jMo1811L == -1) {
                m8482f(null);
                return -1L;
            }
            long j2 = this.f27716l + jMo1811L;
            long j3 = this.f27714j;
            if (j3 == -1 || j2 <= j3) {
                this.f27716l = j2;
                if (qr2Var.f29254c.mo4602d()) {
                    m8482f(null);
                }
                return jMo1811L;
            }
            throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
        } catch (IOException e) {
            IOException iOExceptionM8482f = m8482f(e);
            iOExceptionM8482f.getClass();
            throw iOExceptionM8482f;
        }
    }

    @Override // p000.d23, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f27719o) {
            return;
        }
        this.f27719o = true;
        try {
            super.close();
            m8482f(null);
        } catch (IOException e) {
            IOException iOExceptionM8482f = m8482f(e);
            iOExceptionM8482f.getClass();
            throw iOExceptionM8482f;
        }
    }

    /* JADX INFO: renamed from: f */
    public final IOException m8482f(IOException iOException) {
        if (this.f27718n) {
            return iOException;
        }
        this.f27718n = true;
        if (iOException == null && this.f27717m) {
            this.f27717m = false;
        }
        return qr2.m8879a(this.f27720p, this.f27715k, iOException, 8);
    }
}
