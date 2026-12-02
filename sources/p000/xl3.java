package p000;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xl3 implements Closeable {

    /* JADX INFO: renamed from: n */
    public static final Logger f40548n = Logger.getLogger(il3.class.getName());

    /* JADX INFO: renamed from: i */
    public final te7 f40549i;

    /* JADX INFO: renamed from: j */
    public final s01 f40550j;

    /* JADX INFO: renamed from: k */
    public int f40551k;

    /* JADX INFO: renamed from: l */
    public boolean f40552l;

    /* JADX INFO: renamed from: m */
    public final al3 f40553m;

    public xl3(te7 te7Var) {
        this.f40549i = te7Var;
        s01 s01Var = new s01();
        this.f40550j = s01Var;
        this.f40551k = 16384;
        this.f40553m = new al3(s01Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            this.f40552l = true;
            this.f40549i.close();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m12224f(s68 s68Var) {
        s68Var.getClass();
        synchronized (this) {
            if (this.f40552l) {
                throw new IOException("closed");
            }
            int i = this.f40551k;
            int i2 = s68Var.f31699a;
            if ((i2 & 32) != 0) {
                i = s68Var.f31700b[5];
            }
            this.f40551k = i;
            if (((i2 & 2) != 0 ? s68Var.f31700b[1] : -1) != -1) {
                al3 al3Var = this.f40553m;
                int iMin = Math.min((i2 & 2) != 0 ? s68Var.f31700b[1] : -1, 16384);
                int i3 = al3Var.f1008d;
                if (i3 != iMin) {
                    if (iMin < i3) {
                        al3Var.f1006b = Math.min(al3Var.f1006b, iMin);
                    }
                    al3Var.f1007c = true;
                    al3Var.f1008d = iMin;
                    int i4 = al3Var.f1012h;
                    if (iMin < i4) {
                        if (iMin == 0) {
                            te3[] te3VarArr = al3Var.f1009e;
                            r00.m9052D(0, te3VarArr.length, null, te3VarArr);
                            al3Var.f1010f = al3Var.f1009e.length - 1;
                            al3Var.f1011g = 0;
                            al3Var.f1012h = 0;
                        } else {
                            al3Var.m361a(i4 - iMin);
                        }
                    }
                }
            }
            m12226i(0, 0, 4, 1);
            this.f40549i.flush();
        }
    }

    public final void flush() {
        synchronized (this) {
            if (this.f40552l) {
                throw new IOException("closed");
            }
            this.f40549i.flush();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12225g(boolean z, int i, s01 s01Var, int i2) {
        synchronized (this) {
            if (this.f40552l) {
                throw new IOException("closed");
            }
            m12226i(i, i2, 0, z ? 1 : 0);
            if (i2 > 0) {
                te7 te7Var = this.f40549i;
                s01Var.getClass();
                te7Var.mo2418R(i2, s01Var);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12226i(int i, int i2, int i3, int i4) {
        if (i3 != 8) {
            Level level = Level.FINE;
            Logger logger = f40548n;
            if (logger.isLoggable(level)) {
                logger.fine(il3.m5139b(false, i, i2, i3, i4));
            }
        }
        if (i2 > this.f40551k) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f40551k + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            fr2.m3611j(ov6.m8185m(i, "reserved bit set: "));
            return;
        }
        byte[] bArr = ux9.f36267a;
        te7 te7Var = this.f40549i;
        te7Var.writeByte((i2 >>> 16) & 255);
        te7Var.writeByte((i2 >>> 8) & 255);
        te7Var.writeByte(i2 & 255);
        te7Var.writeByte(i3 & 255);
        te7Var.writeByte(i4 & 255);
        te7Var.m10272p(i & Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: j */
    public final void m12227j(int i, zq2 zq2Var, byte[] bArr) {
        synchronized (this) {
            if (this.f40552l) {
                throw new IOException("closed");
            }
            if (zq2Var.f43753i == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            m12226i(0, bArr.length + 8, 7, 0);
            this.f40549i.m10272p(i);
            this.f40549i.m10272p(zq2Var.f43753i);
            if (bArr.length != 0) {
                this.f40549i.m10269i(bArr);
            }
            this.f40549i.flush();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m12228l(boolean z, int i, ArrayList arrayList) {
        synchronized (this) {
            if (this.f40552l) {
                throw new IOException("closed");
            }
            this.f40553m.m364d(arrayList);
            long j = this.f40550j.f31374j;
            long jMin = Math.min(this.f40551k, j);
            int i2 = j == jMin ? 4 : 0;
            if (z) {
                i2 |= 1;
            }
            m12226i(i, (int) jMin, 1, i2);
            this.f40549i.mo2418R(jMin, this.f40550j);
            if (j > jMin) {
                long j2 = j - jMin;
                while (j2 > 0) {
                    long jMin2 = Math.min(this.f40551k, j2);
                    j2 -= jMin2;
                    m12226i(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                    this.f40549i.mo2418R(jMin2, this.f40550j);
                }
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m12229p(int i, int i2, boolean z) {
        synchronized (this) {
            if (this.f40552l) {
                throw new IOException("closed");
            }
            m12226i(0, 8, 6, z ? 1 : 0);
            this.f40549i.m10272p(i);
            this.f40549i.m10272p(i2);
            this.f40549i.flush();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m12230t(int i, zq2 zq2Var) {
        synchronized (this) {
            if (this.f40552l) {
                throw new IOException("closed");
            }
            if (zq2Var.f43753i == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            m12226i(i, 4, 3, 0);
            this.f40549i.m10272p(zq2Var.f43753i);
            this.f40549i.flush();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m12231u(int i, long j) {
        synchronized (this) {
            if (this.f40552l) {
                throw new IOException("closed");
            }
            if (j == 0 || j > 2147483647L) {
                throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
            }
            Logger logger = f40548n;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(il3.m5140c(i, 4, j, false));
            }
            m12226i(i, 4, 8, 0);
            this.f40549i.m10272p((int) j);
            this.f40549i.flush();
        }
    }
}
