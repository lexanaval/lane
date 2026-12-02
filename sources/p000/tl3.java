package p000;

import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tl3 implements fb8 {

    /* JADX INFO: renamed from: i */
    public final boolean f34341i;

    /* JADX INFO: renamed from: j */
    public final s01 f34342j = new s01();

    /* JADX INFO: renamed from: k */
    public boolean f34343k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ wl3 f34344l;

    public tl3(wl3 wl3Var, boolean z) {
        this.f34344l = wl3Var;
        this.f34341i = z;
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: R */
    public final void mo2418R(long j, s01 s01Var) throws SocketTimeoutException {
        TimeZone timeZone = wx9.f39436a;
        s01 s01Var2 = this.f34342j;
        s01Var2.mo2418R(j, s01Var);
        while (s01Var2.f31374j >= 16384) {
            m10336f(false);
        }
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: c */
    public final mz8 mo2419c() {
        return this.f34344l.f38930s;
    }

    @Override // p000.fb8, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws SocketTimeoutException {
        wl3 wl3Var = this.f34344l;
        TimeZone timeZone = wx9.f39436a;
        synchronized (wl3Var) {
            if (this.f34343k) {
                return;
            }
            boolean z = wl3Var.m11582h() == null;
            wl3 wl3Var2 = this.f34344l;
            if (!wl3Var2.f38928q.f34341i) {
                if (this.f34342j.f31374j > 0) {
                    while (this.f34342j.f31374j > 0) {
                        m10336f(true);
                    }
                } else if (z) {
                    wl3Var2.f38921j.m8447p(wl3Var2.f38920i, true, null, 0L);
                }
            }
            wl3 wl3Var3 = this.f34344l;
            synchronized (wl3Var3) {
                this.f34343k = true;
                wl3Var3.notifyAll();
            }
            this.f34344l.f38921j.flush();
            this.f34344l.m11577a();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m10336f(boolean z) throws SocketTimeoutException {
        long jMin;
        boolean z2;
        wl3 wl3Var = this.f34344l;
        synchronized (wl3Var) {
            wl3Var.f38930s.m8334h();
            while (wl3Var.f38923l >= wl3Var.f38924m && !this.f34341i && !this.f34343k && wl3Var.m11582h() == null) {
                try {
                    try {
                        wl3Var.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    wl3Var.f38930s.m11067k();
                    throw th;
                }
            }
            wl3Var.f38930s.m11067k();
            wl3Var.m11578b();
            jMin = Math.min(wl3Var.f38924m - wl3Var.f38923l, this.f34342j.f31374j);
            wl3Var.f38923l += jMin;
            z2 = z && jMin == this.f34342j.f31374j;
        }
        this.f34344l.f38930s.m8334h();
        try {
            wl3 wl3Var2 = this.f34344l;
            wl3Var2.f38921j.m8447p(wl3Var2.f38920i, z2, this.f34342j, jMin);
        } finally {
            this.f34344l.f38930s.m11067k();
        }
    }

    @Override // p000.fb8, java.io.Flushable
    public final void flush() throws SocketTimeoutException {
        wl3 wl3Var = this.f34344l;
        TimeZone timeZone = wx9.f39436a;
        synchronized (wl3Var) {
            wl3Var.m11578b();
        }
        while (this.f34342j.f31374j > 0) {
            m10336f(false);
            this.f34344l.f38921j.flush();
        }
    }
}
