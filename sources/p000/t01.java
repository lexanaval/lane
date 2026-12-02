package p000;

import java.io.EOFException;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t01 implements af8, AutoCloseable, Flushable {

    /* JADX INFO: renamed from: i */
    public w18 f33166i;

    /* JADX INFO: renamed from: j */
    public w18 f33167j;

    /* JADX INFO: renamed from: k */
    public long f33168k;

    /* JADX INFO: renamed from: A */
    public final void m9972A(t01 t01Var, long j) {
        w18 w18VarM838b;
        if (t01Var == this) {
            fr2.m3618q("source == this");
            return;
        }
        e65.m2792p(t01Var.f33168k, j);
        while (j > 0) {
            w18 w18Var = t01Var.f33166i;
            w18Var.getClass();
            int i = 0;
            if (j < w18Var.m11235b()) {
                w18 w18Var2 = this.f33167j;
                if (w18Var2 != null && w18Var2.f37968e) {
                    long j2 = ((long) w18Var2.f37966c) + j;
                    dk7 dk7Var = w18Var2.f37967d;
                    if (j2 - ((long) ((dk7Var == null || dk7Var.f6302a <= 0) ? w18Var2.f37965b : 0)) <= 8192) {
                        w18 w18Var3 = t01Var.f33166i;
                        w18Var3.getClass();
                        w18Var3.m11240g(w18Var2, (int) j);
                        t01Var.f33168k -= j;
                        this.f33168k += j;
                        return;
                    }
                }
                w18 w18Var4 = t01Var.f33166i;
                w18Var4.getClass();
                int i2 = (int) j;
                if (i2 <= 0 || i2 > w18Var4.f37966c - w18Var4.f37965b) {
                    fr2.m3618q("byteCount out of range");
                    return;
                }
                if (i2 >= 1024) {
                    w18VarM838b = w18Var4.m11239f();
                } else {
                    w18VarM838b = b28.m838b();
                    byte[] bArr = w18Var4.f37964a;
                    byte[] bArr2 = w18VarM838b.f37964a;
                    int i3 = w18Var4.f37965b;
                    r00.m9105p(0, i3, i3 + i2, bArr, bArr2);
                }
                w18VarM838b.f37966c = w18VarM838b.f37965b + i2;
                w18Var4.f37965b += i2;
                w18 w18Var5 = w18Var4.f37970g;
                if (w18Var5 != null) {
                    w18Var5.m11238e(w18VarM838b);
                } else {
                    w18VarM838b.f37969f = w18Var4;
                    w18Var4.f37970g = w18VarM838b;
                }
                t01Var.f33166i = w18VarM838b;
            }
            w18 w18Var6 = t01Var.f33166i;
            w18Var6.getClass();
            long jM11235b = w18Var6.m11235b();
            w18 w18VarM11237d = w18Var6.m11237d();
            t01Var.f33166i = w18VarM11237d;
            if (w18VarM11237d == null) {
                t01Var.f33167j = null;
            }
            if (this.f33166i == null) {
                this.f33166i = w18Var6;
                this.f33167j = w18Var6;
            } else {
                w18 w18Var7 = this.f33167j;
                w18Var7.getClass();
                w18Var7.m11238e(w18Var6);
                w18 w18Var8 = w18Var6.f37970g;
                if (w18Var8 == null) {
                    fr2.m3619r("cannot compact");
                    return;
                }
                if (w18Var8.f37968e) {
                    int i4 = w18Var6.f37966c - w18Var6.f37965b;
                    int i5 = 8192 - w18Var8.f37966c;
                    w18Var8.getClass();
                    dk7 dk7Var2 = w18Var8.f37967d;
                    if (dk7Var2 == null || dk7Var2.f6302a <= 0) {
                        w18 w18Var9 = w18Var6.f37970g;
                        w18Var9.getClass();
                        i = w18Var9.f37965b;
                    }
                    if (i4 <= i5 + i) {
                        w18 w18Var10 = w18Var6.f37970g;
                        w18Var10.getClass();
                        w18Var6.m11240g(w18Var10, i4);
                        if (w18Var6.m11237d() != null) {
                            fr2.m3619r("Check failed.");
                            return;
                        } else {
                            b28.m837a(w18Var6);
                            w18Var6 = w18Var10;
                        }
                    }
                }
                this.f33167j = w18Var6;
                if (w18Var6.f37970g == null) {
                    this.f33166i = w18Var6;
                }
            }
            t01Var.f33168k -= jM11235b;
            this.f33168k += jM11235b;
            j -= jM11235b;
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m9973B(byte b) {
        w18 w18VarM9982w = m9982w(1);
        byte[] bArr = w18VarM9982w.f37964a;
        int i = w18VarM9982w.f37966c;
        w18VarM9982w.f37966c = i + 1;
        bArr[i] = b;
        this.f33168k++;
    }

    @Override // p000.af8
    /* JADX INFO: renamed from: V */
    public final void mo284V(long j) throws EOFException {
        if (j < 0) {
            fr2.m3611j(ml1.m7221i(j, "byteCount: "));
            return;
        }
        if (this.f33168k >= j) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.f33168k + ", required: " + j + ')');
    }

    @Override // p000.af8
    /* JADX INFO: renamed from: e */
    public final boolean mo286e(long j) {
        if (j >= 0) {
            return this.f33168k >= j;
        }
        fr2.m3611j(ml1.m7222j(j, "byteCount: ", " < 0"));
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final byte m9974f(long j) {
        long j2 = 0;
        if (j < 0 || j >= this.f33168k) {
            fr2.m3616o(ml1.m7223k(this.f33168k, "))", tc5.m10176s(j, "position (", ") is not within the range [0..size(")));
            return (byte) 0;
        }
        w18 w18Var = this.f33166i;
        if (j == 0) {
            w18Var.getClass();
            return w18Var.m11236c(0);
        }
        w18Var.getClass();
        long j3 = this.f33168k;
        if (j3 - j < j) {
            w18 w18Var2 = this.f33167j;
            while (w18Var2 != null && j3 > j) {
                j3 -= (long) (w18Var2.f37966c - w18Var2.f37965b);
                if (j3 <= j) {
                    break;
                }
                w18Var2 = w18Var2.f37970g;
            }
            w18Var2.getClass();
            return w18Var2.m11236c((int) (j - j3));
        }
        w18 w18Var3 = this.f33166i;
        while (w18Var3 != null) {
            long j4 = ((long) (w18Var3.f37966c - w18Var3.f37965b)) + j2;
            if (j4 > j) {
                break;
            }
            w18Var3 = w18Var3.f37969f;
            j2 = j4;
        }
        w18Var3.getClass();
        return w18Var3.m11236c((int) (j - j2));
    }

    /* JADX INFO: renamed from: g */
    public final int m9975g(byte[] bArr, int i, int i2) {
        e65.m2791o(bArr.length, i, i2);
        w18 w18Var = this.f33166i;
        if (w18Var == null) {
            return -1;
        }
        int iMin = Math.min(i2 - i, w18Var.m11235b());
        int i3 = (i + iMin) - i;
        byte[] bArr2 = w18Var.f37964a;
        int i4 = w18Var.f37965b;
        r00.m9105p(i, i4, i4 + i3, bArr2, bArr);
        w18Var.f37965b += i3;
        this.f33168k -= (long) iMin;
        if (w18Var.m11235b() == 0) {
            m9977j();
        }
        return iMin;
    }

    /* JADX INFO: renamed from: i */
    public final void m9976i(t01 t01Var, long j) throws EOFException {
        t01Var.getClass();
        if (j < 0) {
            fr2.m3611j(ml1.m7222j(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = this.f33168k;
        if (j2 >= j) {
            t01Var.m9972A(this, j);
        } else {
            t01Var.m9972A(this, j2);
            throw new EOFException(ml1.m7223k(this.f33168k, " bytes were written.", tc5.m10176s(j, "Buffer exhausted before writing ", " bytes. Only ")));
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m9977j() {
        w18 w18Var = this.f33166i;
        w18Var.getClass();
        w18 w18Var2 = w18Var.f37969f;
        this.f33166i = w18Var2;
        if (w18Var2 == null) {
            this.f33167j = null;
        } else {
            w18Var2.f37970g = null;
        }
        w18Var.f37969f = null;
        b28.m837a(w18Var);
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m9978l() {
        w18 w18Var = this.f33167j;
        w18Var.getClass();
        w18 w18Var2 = w18Var.f37970g;
        this.f33167j = w18Var2;
        if (w18Var2 == null) {
            this.f33166i = null;
        } else {
            w18Var2.f37969f = null;
        }
        w18Var.f37970g = null;
        b28.m837a(w18Var);
    }

    /* JADX INFO: renamed from: p */
    public final void m9979p(long j) throws EOFException {
        if (j < 0) {
            fr2.m3611j(ml1.m7222j(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            w18 w18Var = this.f33166i;
            if (w18Var == null) {
                throw new EOFException(ml1.m7222j(j, "Buffer exhausted before skipping ", " bytes."));
            }
            int iMin = (int) Math.min(j2, w18Var.f37966c - w18Var.f37965b);
            long j3 = iMin;
            this.f33168k -= j3;
            j2 -= j3;
            int i = w18Var.f37965b + iMin;
            w18Var.f37965b = i;
            if (i == w18Var.f37966c) {
                m9977j();
            }
        }
    }

    @Override // p000.af8
    public final nf7 peek() {
        return new nf7(new i06(this));
    }

    @Override // p000.af8
    /* JADX INFO: renamed from: r */
    public final boolean mo287r() {
        return this.f33168k == 0;
    }

    @Override // p000.af8
    public final byte readByte() throws EOFException {
        w18 w18Var = this.f33166i;
        if (w18Var == null) {
            throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.f33168k + ", required: 1)");
        }
        int iM11235b = w18Var.m11235b();
        if (iM11235b == 0) {
            m9977j();
            return readByte();
        }
        byte[] bArr = w18Var.f37964a;
        int i = w18Var.f37965b;
        w18Var.f37965b = i + 1;
        byte b = bArr[i];
        this.f33168k--;
        if (iM11235b == 1) {
            m9977j();
        }
        return b;
    }

    @Override // p000.ke7
    /* JADX INFO: renamed from: s */
    public final long mo4814s(t01 t01Var, long j) {
        t01Var.getClass();
        if (j < 0) {
            fr2.m3611j(ml1.m7222j(j, "byteCount (", ") < 0"));
            return 0L;
        }
        long j2 = this.f33168k;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        t01Var.m9972A(this, j);
        return j;
    }

    /* JADX INFO: renamed from: t */
    public final long m9980t(ke7 ke7Var) {
        ke7Var.getClass();
        long j = 0;
        while (true) {
            long jMo4814s = ke7Var.mo4814s(this, 8192L);
            if (jMo4814s == -1) {
                return j;
            }
            j += jMo4814s;
        }
    }

    public final String toString() {
        long j = this.f33168k;
        if (j == 0) {
            return "Buffer(size=0)";
        }
        int iMin = (int) Math.min(64L, j);
        StringBuilder sb = new StringBuilder((iMin << 1) + (this.f33168k > 64 ? 1 : 0));
        int i = 0;
        for (w18 w18Var = this.f33166i; w18Var != null; w18Var = w18Var.f37969f) {
            int i2 = 0;
            while (i < iMin && i2 < w18Var.m11235b()) {
                int i3 = i2 + 1;
                byte bM11236c = w18Var.m11236c(i2);
                i++;
                char[] cArr = e65.f7207t;
                sb.append(cArr[(bM11236c >> 4) & 15]);
                sb.append(cArr[bM11236c & 15]);
                i2 = i3;
            }
        }
        if (this.f33168k > 64) {
            sb.append((char) 8230);
        }
        return "Buffer(size=" + this.f33168k + " hex=" + ((Object) sb) + ')';
    }

    /* JADX INFO: renamed from: u */
    public final long m9981u(t01 t01Var) {
        t01Var.getClass();
        long j = this.f33168k;
        if (j > 0) {
            t01Var.m9972A(this, j);
        }
        return j;
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ w18 m9982w(int i) {
        if (i < 1 || i > 8192) {
            fr2.m3611j(tc5.m10168k(i, "unexpected capacity (", "), should be in range [1, 8192]"));
            return null;
        }
        w18 w18Var = this.f33167j;
        if (w18Var == null) {
            w18 w18VarM838b = b28.m838b();
            this.f33166i = w18VarM838b;
            this.f33167j = w18VarM838b;
            return w18VarM838b;
        }
        if (w18Var.f37966c + i <= 8192 && w18Var.f37968e) {
            return w18Var;
        }
        w18 w18VarM838b2 = b28.m838b();
        w18Var.m11238e(w18VarM838b2);
        this.f33167j = w18VarM838b2;
        return w18VarM838b2;
    }

    /* JADX INFO: renamed from: y */
    public final void m9983y(int i, byte[] bArr) {
        bArr.getClass();
        e65.m2791o(bArr.length, 0L, i);
        int i2 = 0;
        while (i2 < i) {
            w18 w18VarM9982w = m9982w(1);
            int iMin = Math.min(i - i2, w18VarM9982w.m11234a()) + i2;
            r00.m9105p(w18VarM9982w.f37966c, i2, iMin, bArr, w18VarM9982w.f37964a);
            w18VarM9982w.f37966c = (iMin - i2) + w18VarM9982w.f37966c;
            i2 = iMin;
        }
        this.f33168k += (long) i;
    }

    @Override // p000.af8
    /* JADX INFO: renamed from: b */
    public final t01 mo285b() {
        return this;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Flushable
    public final void flush() {
    }
}
