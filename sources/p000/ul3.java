package p000;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ul3 implements ze8 {

    /* JADX INFO: renamed from: i */
    public final long f35834i;

    /* JADX INFO: renamed from: j */
    public boolean f35835j;

    /* JADX INFO: renamed from: k */
    public final s01 f35836k = new s01();

    /* JADX INFO: renamed from: l */
    public final s01 f35837l = new s01();

    /* JADX INFO: renamed from: m */
    public boolean f35838m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ wl3 f35839n;

    public ul3(wl3 wl3Var, long j, boolean z) {
        this.f35839n = wl3Var;
        this.f35834i = j;
        this.f35835j = z;
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) throws Throwable {
        boolean z;
        Throwable ti8Var;
        long j2;
        long jMo1811L;
        s01Var.getClass();
        long j3 = 0;
        if (j < 0) {
            fr2.m3611j(ml1.m7221i(j, "byteCount < 0: "));
            return 0L;
        }
        while (true) {
            wl3 wl3Var = this.f35839n;
            synchronized (wl3Var) {
                wl3Var.f38921j.getClass();
                tl3 tl3Var = wl3Var.f38928q;
                z = true;
                boolean z2 = tl3Var.f34343k || tl3Var.f34341i;
                if (z2) {
                    wl3Var.f38929r.m8334h();
                }
                try {
                    if (wl3Var.m11582h() == null || this.f35835j) {
                        ti8Var = null;
                    } else {
                        ti8Var = wl3Var.f38932u;
                        if (ti8Var == null) {
                            zq2 zq2VarM11582h = wl3Var.m11582h();
                            zq2VarM11582h.getClass();
                            ti8Var = new ti8(zq2VarM11582h);
                        }
                    }
                    if (this.f35838m) {
                        throw new IOException("stream closed");
                    }
                    s01 s01Var2 = this.f35837l;
                    long j4 = s01Var2.f31374j;
                    if (j4 > j3) {
                        jMo1811L = s01Var2.mo1811L(Math.min(j, j4), s01Var);
                        cm9.m1816b(wl3Var.f38922k, jMo1811L, 0L, 2);
                        long jM1817a = wl3Var.f38922k.m1817a();
                        if (ti8Var == null) {
                            j2 = j3;
                            if (jM1817a >= wl3Var.f38921j.f27449y.m9638a() / 2) {
                                wl3Var.f38921j.m8449u(wl3Var.f38920i, jM1817a);
                                cm9.m1816b(wl3Var.f38922k, 0L, jM1817a, 1);
                            }
                        } else {
                            j2 = j3;
                        }
                        z = false;
                    } else {
                        j2 = j3;
                        if (this.f35835j || ti8Var != null) {
                            z = false;
                        } else {
                            try {
                                wl3Var.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                throw new InterruptedIOException();
                            }
                        }
                        jMo1811L = -1;
                    }
                    if (z2) {
                        wl3Var.f38929r.m11067k();
                    }
                } catch (Throwable th) {
                    if (z2) {
                        wl3Var.f38929r.m11067k();
                    }
                    throw th;
                }
            }
            this.f35839n.f38921j.f27448x.getClass();
            if (!z) {
                if (jMo1811L != -1) {
                    return jMo1811L;
                }
                if (ti8Var == null) {
                    return -1L;
                }
                throw ti8Var;
            }
            j3 = j2;
        }
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: c */
    public final mz8 mo1812c() {
        return this.f35839n.f38929r;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        wl3 wl3Var = this.f35839n;
        synchronized (wl3Var) {
            this.f35838m = true;
            s01 s01Var = this.f35837l;
            j = s01Var.f31374j;
            s01Var.m9472f();
            wl3Var.notifyAll();
        }
        if (j > 0) {
            wl3 wl3Var2 = this.f35839n;
            TimeZone timeZone = wx9.f39436a;
            wl3Var2.f38921j.m8446l(j);
        }
        this.f35839n.m11577a();
    }
}
