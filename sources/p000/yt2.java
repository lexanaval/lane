package p000;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yt2 implements ze8 {

    /* JADX INFO: renamed from: i */
    public final n64 f42325i;

    /* JADX INFO: renamed from: j */
    public long f42326j;

    /* JADX INFO: renamed from: k */
    public boolean f42327k;

    public yt2(n64 n64Var, long j) {
        this.f42325i = n64Var;
        this.f42326j = j;
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) {
        long j2;
        long j3;
        int i;
        s01Var.getClass();
        if (this.f42327k) {
            fr2.m3619r("closed");
            return 0L;
        }
        n64 n64Var = this.f42325i;
        long j4 = this.f42326j;
        if (j < 0) {
            fr2.m3611j(ml1.m7221i(j, "byteCount < 0: "));
            return 0L;
        }
        long j5 = j + j4;
        long j6 = j4;
        while (true) {
            if (j6 < j5) {
                x18 x18VarM9463P = s01Var.m9463P(1);
                byte[] bArr = x18VarM9463P.f39588a;
                int i2 = x18VarM9463P.f39590c;
                j2 = -1;
                int iMin = (int) Math.min(j5 - j6, 8192 - i2);
                synchronized (n64Var) {
                    bArr.getClass();
                    n64Var.f23331m.seek(j6);
                    i = 0;
                    while (true) {
                        if (i < iMin) {
                            int i3 = n64Var.f23331m.read(bArr, i2, iMin - i);
                            if (i3 != -1) {
                                i += i3;
                            } else if (i == 0) {
                                i = -1;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (i == -1) {
                    if (x18VarM9463P.f39589b == x18VarM9463P.f39590c) {
                        s01Var.f31373i = x18VarM9463P.m11803a();
                        a28.m73a(x18VarM9463P);
                    }
                    if (j4 == j6) {
                        j3 = -1;
                        break;
                    }
                } else {
                    x18VarM9463P.f39590c += i;
                    long j7 = i;
                    j6 += j7;
                    s01Var.f31374j += j7;
                }
            } else {
                j2 = -1;
            }
            j3 = j6 - j4;
            break;
        }
        if (j3 != j2) {
            this.f42326j += j3;
        }
        return j3;
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: c */
    public final mz8 mo1812c() {
        return mz8.f23054d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        n64 n64Var = this.f42325i;
        if (this.f42327k) {
            return;
        }
        this.f42327k = true;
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
}
