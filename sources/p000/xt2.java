package p000;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xt2 implements fb8 {

    /* JADX INFO: renamed from: i */
    public final n64 f40869i;

    /* JADX INFO: renamed from: j */
    public long f40870j;

    /* JADX INFO: renamed from: k */
    public boolean f40871k;

    public xt2(n64 n64Var) {
        n64Var.getClass();
        this.f40869i = n64Var;
        this.f40870j = 0L;
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: R */
    public final void mo2418R(long j, s01 s01Var) {
        if (this.f40871k) {
            fr2.m3619r("closed");
            return;
        }
        n64 n64Var = this.f40869i;
        long j2 = this.f40870j;
        n64Var.getClass();
        ni0.m7575w(s01Var.f31374j, 0L, j);
        long j3 = j2 + j;
        while (j2 < j3) {
            x18 x18Var = s01Var.f31373i;
            x18Var.getClass();
            int iMin = (int) Math.min(j3 - j2, x18Var.f39590c - x18Var.f39589b);
            byte[] bArr = x18Var.f39588a;
            int i = x18Var.f39589b;
            synchronized (n64Var) {
                bArr.getClass();
                n64Var.f23331m.seek(j2);
                n64Var.f23331m.write(bArr, i, iMin);
            }
            int i2 = x18Var.f39589b + iMin;
            x18Var.f39589b = i2;
            long j4 = iMin;
            j2 += j4;
            s01Var.f31374j -= j4;
            if (i2 == x18Var.f39590c) {
                s01Var.f31373i = x18Var.m11803a();
                a28.m73a(x18Var);
            }
        }
        this.f40870j += j;
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: c */
    public final mz8 mo2419c() {
        return mz8.f23054d;
    }

    @Override // p000.fb8, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        n64 n64Var = this.f40869i;
        if (this.f40871k) {
            return;
        }
        this.f40871k = true;
        ReentrantLock reentrantLock = n64Var.f23330l;
        reentrantLock.lock();
        try {
            int i = n64Var.f23329k - 1;
            n64Var.f23329k = i;
            if (i == 0 && n64Var.f23328j) {
                reentrantLock.unlock();
                synchronized (n64Var) {
                    n64Var.f23331m.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000.fb8, java.io.Flushable
    public final void flush() {
        if (this.f40871k) {
            fr2.m3619r("closed");
            return;
        }
        n64 n64Var = this.f40869i;
        synchronized (n64Var) {
            n64Var.f23331m.getFD().sync();
        }
    }
}
