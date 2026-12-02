package p000;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s01 implements j11, i11, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: i */
    public x18 f31373i;

    /* JADX INFO: renamed from: j */
    public long f31374j;

    /* JADX INFO: renamed from: A */
    public final short m9457A() throws EOFException {
        if (this.f31374j < 2) {
            throw new EOFException();
        }
        x18 x18Var = this.f31373i;
        x18Var.getClass();
        int i = x18Var.f39589b;
        int i2 = x18Var.f39590c;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = x18Var.f39588a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = i4 | (bArr[i3] & 255);
        this.f31374j -= 2;
        if (i5 == i2) {
            this.f31373i = x18Var.m11803a();
            a28.m73a(x18Var);
        } else {
            x18Var.f39589b = i5;
        }
        return (short) i6;
    }

    /* JADX INFO: renamed from: B */
    public final short m9458B() throws EOFException {
        short sM9457A = m9457A();
        return (short) (((65280 & sM9457A) >>> 8) | ((sM9457A & 255) << 8));
    }

    @Override // p000.i11
    /* JADX INFO: renamed from: D */
    public final /* bridge */ /* synthetic */ i11 mo4819D(String str) {
        m9471e0(str);
        return this;
    }

    /* JADX INFO: renamed from: H */
    public final String m9459H(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            fr2.m3611j(ml1.m7221i(j, "byteCount: "));
            return null;
        }
        if (this.f31374j < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        x18 x18Var = this.f31373i;
        x18Var.getClass();
        int i = x18Var.f39589b;
        if (((long) i) + j > x18Var.f39590c) {
            return new String(m9480t(j), charset);
        }
        int i2 = (int) j;
        String str = new String(x18Var.f39588a, i, i2, charset);
        int i3 = x18Var.f39589b + i2;
        x18Var.f39589b = i3;
        this.f31374j -= j;
        if (i3 == x18Var.f39590c) {
            this.f31373i = x18Var.m11803a();
            a28.m73a(x18Var);
        }
        return str;
    }

    /* JADX INFO: renamed from: J */
    public final String m9460J() {
        return m9459H(this.f31374j, z81.f43002a);
    }

    /* JADX INFO: renamed from: K */
    public final void m9461K(long j) throws EOFException {
        while (j > 0) {
            x18 x18Var = this.f31373i;
            if (x18Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, x18Var.f39590c - x18Var.f39589b);
            long j2 = iMin;
            this.f31374j -= j2;
            j -= j2;
            int i = x18Var.f39589b + iMin;
            x18Var.f39589b = i;
            if (i == x18Var.f39590c) {
                this.f31373i = x18Var.m11803a();
                a28.m73a(x18Var);
            }
        }
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) {
        s01Var.getClass();
        if (j < 0) {
            fr2.m3611j(ml1.m7221i(j, "byteCount < 0: "));
            return 0L;
        }
        long j2 = this.f31374j;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        s01Var.mo2418R(j, this);
        return j;
    }

    /* JADX INFO: renamed from: O */
    public final k41 m9462O(int i) {
        if (i == 0) {
            return k41.f17258l;
        }
        ni0.m7575w(this.f31374j, 0L, i);
        x18 x18Var = this.f31373i;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            x18Var.getClass();
            int i5 = x18Var.f39590c;
            int i6 = x18Var.f39589b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            x18Var = x18Var.f39593f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 << 1];
        x18 x18Var2 = this.f31373i;
        int i7 = 0;
        while (i2 < i) {
            x18Var2.getClass();
            bArr[i7] = x18Var2.f39588a;
            i2 += x18Var2.f39590c - x18Var2.f39589b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = x18Var2.f39589b;
            x18Var2.f39591d = true;
            i7++;
            x18Var2 = x18Var2.f39593f;
        }
        return new c28(bArr, iArr);
    }

    /* JADX INFO: renamed from: P */
    public final x18 m9463P(int i) {
        if (i < 1 || i > 8192) {
            fr2.m3618q("unexpected capacity");
            return null;
        }
        x18 x18Var = this.f31373i;
        if (x18Var == null) {
            x18 x18VarM74b = a28.m74b();
            this.f31373i = x18VarM74b;
            x18VarM74b.f39594g = x18VarM74b;
            x18VarM74b.f39593f = x18VarM74b;
            return x18VarM74b;
        }
        x18 x18Var2 = x18Var.f39594g;
        x18Var2.getClass();
        if (x18Var2.f39590c + i <= 8192 && x18Var2.f39592e) {
            return x18Var2;
        }
        x18 x18VarM74b2 = a28.m74b();
        x18Var2.m11804b(x18VarM74b2);
        return x18VarM74b2;
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: R */
    public final void mo2418R(long j, s01 s01Var) {
        x18 x18VarM74b;
        s01Var.getClass();
        if (s01Var == this) {
            fr2.m3618q("source == this");
            return;
        }
        ni0.m7575w(s01Var.f31374j, 0L, j);
        while (j > 0) {
            x18 x18Var = s01Var.f31373i;
            x18Var.getClass();
            int i = x18Var.f39590c;
            x18 x18Var2 = s01Var.f31373i;
            x18Var2.getClass();
            long j2 = i - x18Var2.f39589b;
            int i2 = 0;
            if (j < j2) {
                x18 x18Var3 = this.f31373i;
                x18 x18Var4 = x18Var3 != null ? x18Var3.f39594g : null;
                if (x18Var4 != null && x18Var4.f39592e) {
                    if ((((long) x18Var4.f39590c) + j) - ((long) (x18Var4.f39591d ? 0 : x18Var4.f39589b)) <= 8192) {
                        x18 x18Var5 = s01Var.f31373i;
                        x18Var5.getClass();
                        x18Var5.m11806d(x18Var4, (int) j);
                        s01Var.f31374j -= j;
                        this.f31374j += j;
                        return;
                    }
                }
                x18 x18Var6 = s01Var.f31373i;
                x18Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > x18Var6.f39590c - x18Var6.f39589b) {
                    fr2.m3618q("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    x18VarM74b = x18Var6.m11805c();
                } else {
                    x18VarM74b = a28.m74b();
                    byte[] bArr = x18Var6.f39588a;
                    byte[] bArr2 = x18VarM74b.f39588a;
                    int i4 = x18Var6.f39589b;
                    r00.m9105p(0, i4, i4 + i3, bArr, bArr2);
                }
                x18VarM74b.f39590c = x18VarM74b.f39589b + i3;
                x18Var6.f39589b += i3;
                x18 x18Var7 = x18Var6.f39594g;
                x18Var7.getClass();
                x18Var7.m11804b(x18VarM74b);
                s01Var.f31373i = x18VarM74b;
            }
            x18 x18Var8 = s01Var.f31373i;
            x18Var8.getClass();
            long j3 = x18Var8.f39590c - x18Var8.f39589b;
            s01Var.f31373i = x18Var8.m11803a();
            x18 x18Var9 = this.f31373i;
            if (x18Var9 == null) {
                this.f31373i = x18Var8;
                x18Var8.f39594g = x18Var8;
                x18Var8.f39593f = x18Var8;
            } else {
                x18 x18Var10 = x18Var9.f39594g;
                x18Var10.getClass();
                x18Var10.m11804b(x18Var8);
                x18 x18Var11 = x18Var8.f39594g;
                if (x18Var11 == x18Var8) {
                    fr2.m3619r("cannot compact");
                    return;
                }
                x18Var11.getClass();
                if (x18Var11.f39592e) {
                    int i5 = x18Var8.f39590c - x18Var8.f39589b;
                    x18 x18Var12 = x18Var8.f39594g;
                    x18Var12.getClass();
                    int i6 = 8192 - x18Var12.f39590c;
                    x18 x18Var13 = x18Var8.f39594g;
                    x18Var13.getClass();
                    if (!x18Var13.f39591d) {
                        x18 x18Var14 = x18Var8.f39594g;
                        x18Var14.getClass();
                        i2 = x18Var14.f39589b;
                    }
                    if (i5 <= i6 + i2) {
                        x18 x18Var15 = x18Var8.f39594g;
                        x18Var15.getClass();
                        x18Var8.m11806d(x18Var15, i5);
                        x18Var8.m11803a();
                        a28.m73a(x18Var8);
                    }
                }
            }
            s01Var.f31374j -= j3;
            this.f31374j += j3;
            j -= j3;
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m9464S(k41 k41Var) {
        k41Var.getClass();
        k41Var.mo1497s(this, k41Var.mo1486d());
    }

    @Override // p000.j11
    /* JADX INFO: renamed from: X */
    public final InputStream mo5428X() {
        return new fy0(this, (byte) 1);
    }

    /* JADX INFO: renamed from: Y */
    public final long m9465Y(ze8 ze8Var) {
        ze8Var.getClass();
        long j = 0;
        while (true) {
            long jMo1811L = ze8Var.mo1811L(8192L, this);
            if (jMo1811L == -1) {
                return j;
            }
            j += jMo1811L;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m9466Z(int i) {
        x18 x18VarM9463P = m9463P(1);
        byte[] bArr = x18VarM9463P.f39588a;
        int i2 = x18VarM9463P.f39590c;
        x18VarM9463P.f39590c = i2 + 1;
        bArr[i2] = (byte) i;
        this.f31374j++;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m9467a0(long j) {
        boolean z;
        if (j == 0) {
            m9466Z(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                m9471e0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = iNumberOfLeadingZeros + (j > AbstractC0040b.f1884b[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        x18 x18VarM9463P = m9463P(i);
        byte[] bArr = x18VarM9463P.f39588a;
        int i2 = x18VarM9463P.f39590c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = AbstractC0040b.f1883a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        x18VarM9463P.f39590c += i;
        this.f31374j += (long) i;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m9468b0(long j) {
        if (j == 0) {
            m9466Z(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        x18 x18VarM9463P = m9463P(i);
        byte[] bArr = x18VarM9463P.f39588a;
        int i2 = x18VarM9463P.f39590c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = AbstractC0040b.f1883a[(int) (15 & j)];
            j >>>= 4;
        }
        x18VarM9463P.f39590c += i;
        this.f31374j += (long) i;
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: c */
    public final mz8 mo1812c() {
        return mz8.f23054d;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m9469c0(int i) {
        x18 x18VarM9463P = m9463P(4);
        byte[] bArr = x18VarM9463P.f39588a;
        int i2 = x18VarM9463P.f39590c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        x18VarM9463P.f39590c = i2 + 4;
        this.f31374j += 4;
    }

    public final Object clone() {
        s01 s01Var = new s01();
        if (this.f31374j == 0) {
            return s01Var;
        }
        x18 x18Var = this.f31373i;
        x18Var.getClass();
        x18 x18VarM11805c = x18Var.m11805c();
        s01Var.f31373i = x18VarM11805c;
        x18VarM11805c.f39594g = x18VarM11805c;
        x18VarM11805c.f39593f = x18VarM11805c;
        x18 x18Var2 = x18Var;
        while (true) {
            x18Var2 = x18Var2.f39593f;
            if (x18Var2 == x18Var) {
                s01Var.f31374j = this.f31374j;
                return s01Var;
            }
            x18 x18Var3 = x18VarM11805c.f39594g;
            x18Var3.getClass();
            x18Var2.getClass();
            x18Var3.m11804b(x18Var2.m11805c());
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m9470d0(int i, String str, int i2) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            fr2.m3611j(ov6.m8185m(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            fr2.m3611j(tc5.m10167j(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            fr2.m3610i(str.length(), tc5.m10175r(i2, "endIndex > string.length: ", " > "));
            return;
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                x18 x18VarM9463P = m9463P(1);
                byte[] bArr = x18VarM9463P.f39588a;
                int i3 = x18VarM9463P.f39590c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = x18VarM9463P.f39590c;
                int i6 = (i3 + i) - i5;
                x18VarM9463P.f39590c = i5 + i6;
                this.f31374j += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    x18 x18VarM9463P2 = m9463P(2);
                    byte[] bArr2 = x18VarM9463P2.f39588a;
                    int i7 = x18VarM9463P2.f39590c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    x18VarM9463P2.f39590c = i7 + 2;
                    this.f31374j += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    x18 x18VarM9463P3 = m9463P(3);
                    byte[] bArr3 = x18VarM9463P3.f39588a;
                    int i8 = x18VarM9463P3.f39590c;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    x18VarM9463P3.f39590c = i8 + 3;
                    this.f31374j += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        m9466Z(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        x18 x18VarM9463P4 = m9463P(4);
                        byte[] bArr4 = x18VarM9463P4.f39588a;
                        int i11 = x18VarM9463P4.f39590c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        x18VarM9463P4.f39590c = i11 + 4;
                        this.f31374j += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    @Override // p000.j11
    /* JADX INFO: renamed from: e */
    public final boolean mo5430e(long j) {
        return this.f31374j >= j;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m9471e0(String str) {
        str.getClass();
        m9470d0(0, str, str.length());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s01)) {
            return false;
        }
        long j = this.f31374j;
        s01 s01Var = (s01) obj;
        if (j != s01Var.f31374j) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        x18 x18Var = this.f31373i;
        x18Var.getClass();
        x18 x18Var2 = s01Var.f31373i;
        x18Var2.getClass();
        int i = x18Var.f39589b;
        int i2 = x18Var2.f39589b;
        long j2 = 0;
        while (j2 < this.f31374j) {
            long jMin = Math.min(x18Var.f39590c - i, x18Var2.f39590c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (x18Var.f39588a[i] != x18Var2.f39588a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == x18Var.f39590c) {
                x18Var = x18Var.f39593f;
                x18Var.getClass();
                i = x18Var.f39589b;
            }
            if (i2 == x18Var2.f39590c) {
                x18Var2 = x18Var2.f39593f;
                x18Var2.getClass();
                i2 = x18Var2.f39589b;
            }
            j2 += jMin;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m9472f() throws EOFException {
        m9461K(this.f31374j);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m9473f0(int i) {
        if (i < 128) {
            m9466Z(i);
            return;
        }
        if (i < 2048) {
            x18 x18VarM9463P = m9463P(2);
            byte[] bArr = x18VarM9463P.f39588a;
            int i2 = x18VarM9463P.f39590c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            x18VarM9463P.f39590c = i2 + 2;
            this.f31374j += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            m9466Z(63);
            return;
        }
        if (i < 65536) {
            x18 x18VarM9463P2 = m9463P(3);
            byte[] bArr2 = x18VarM9463P2.f39588a;
            int i3 = x18VarM9463P2.f39590c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            x18VarM9463P2.f39590c = i3 + 3;
            this.f31374j += 3;
            return;
        }
        if (i > 1114111) {
            fr2.m3618q("Unexpected code point: 0x".concat(ni0.m7561m0(i)));
            return;
        }
        x18 x18VarM9463P3 = m9463P(4);
        byte[] bArr3 = x18VarM9463P3.f39588a;
        int i4 = x18VarM9463P3.f39590c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        x18VarM9463P3.f39590c = i4 + 4;
        this.f31374j += 4;
    }

    /* JADX INFO: renamed from: g */
    public final void m9474g(s01 s01Var, long j, long j2) {
        s01Var.getClass();
        long j3 = j;
        ni0.m7575w(this.f31374j, j3, j2);
        if (j2 != 0) {
            s01Var.f31374j += j2;
            x18 x18Var = this.f31373i;
            while (true) {
                x18Var.getClass();
                long j4 = x18Var.f39590c - x18Var.f39589b;
                if (j3 < j4) {
                    break;
                }
                j3 -= j4;
                x18Var = x18Var.f39593f;
            }
            long j5 = j2;
            while (j5 > 0) {
                x18Var.getClass();
                x18 x18VarM11805c = x18Var.m11805c();
                int i = x18VarM11805c.f39589b + ((int) j3);
                x18VarM11805c.f39589b = i;
                x18VarM11805c.f39590c = Math.min(i + ((int) j5), x18VarM11805c.f39590c);
                x18 x18Var2 = s01Var.f31373i;
                if (x18Var2 == null) {
                    x18VarM11805c.f39594g = x18VarM11805c;
                    x18VarM11805c.f39593f = x18VarM11805c;
                    s01Var.f31373i = x18VarM11805c;
                } else {
                    x18 x18Var3 = x18Var2.f39594g;
                    x18Var3.getClass();
                    x18Var3.m11804b(x18VarM11805c);
                }
                j5 -= (long) (x18VarM11805c.f39590c - x18VarM11805c.f39589b);
                x18Var = x18Var.f39593f;
                j3 = 0;
            }
        }
    }

    public final int hashCode() {
        x18 x18Var = this.f31373i;
        if (x18Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = x18Var.f39590c;
            for (int i3 = x18Var.f39589b; i3 < i2; i3++) {
                i = (i * 31) + x18Var.f39588a[i3];
            }
            x18Var = x18Var.f39593f;
            x18Var.getClass();
        } while (x18Var != this.f31373i);
        return i;
    }

    /* JADX INFO: renamed from: i */
    public final byte m9475i(long j) {
        ni0.m7575w(this.f31374j, j, 1L);
        x18 x18Var = this.f31373i;
        x18Var.getClass();
        long j2 = this.f31374j;
        if (j2 - j < j) {
            while (j2 > j) {
                x18Var = x18Var.f39594g;
                x18Var.getClass();
                j2 -= (long) (x18Var.f39590c - x18Var.f39589b);
            }
            return x18Var.f39588a[(int) ((((long) x18Var.f39589b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = x18Var.f39590c;
            int i2 = x18Var.f39589b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return x18Var.f39588a[(int) ((((long) i2) + j) - j3)];
            }
            x18Var = x18Var.f39593f;
            x18Var.getClass();
            j3 = j4;
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final long m9476j(byte b, long j, long j2) {
        x18 x18Var;
        long j3 = j;
        long j4 = j2;
        long j5 = 0;
        if (0 > j3 || j3 > j4) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.f31374j);
            tc5.m10182y(sb, " fromIndex=", j3, " toIndex=");
            sb.append(j4);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j6 = this.f31374j;
        if (j4 > j6) {
            j4 = j6;
        }
        long j7 = -1;
        if (j3 == j4 || (x18Var = this.f31373i) == null) {
            return -1L;
        }
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                x18Var = x18Var.f39594g;
                x18Var.getClass();
                j6 -= (long) (x18Var.f39590c - x18Var.f39589b);
            }
            while (j6 < j4) {
                byte[] bArr = x18Var.f39588a;
                long j8 = j7;
                int iMin = (int) Math.min(x18Var.f39590c, (((long) x18Var.f39589b) + j4) - j6);
                for (int i = (int) ((((long) x18Var.f39589b) + j3) - j6); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - x18Var.f39589b)) + j6;
                    }
                }
                j6 += (long) (x18Var.f39590c - x18Var.f39589b);
                x18Var = x18Var.f39593f;
                x18Var.getClass();
                j7 = j8;
                j3 = j6;
            }
            return j7;
        }
        while (true) {
            long j9 = ((long) (x18Var.f39590c - x18Var.f39589b)) + j5;
            if (j9 > j3) {
                break;
            }
            x18Var = x18Var.f39593f;
            x18Var.getClass();
            j5 = j9;
        }
        while (j5 < j4) {
            byte[] bArr2 = x18Var.f39588a;
            int iMin2 = (int) Math.min(x18Var.f39590c, (((long) x18Var.f39589b) + j4) - j5);
            for (int i2 = (int) ((((long) x18Var.f39589b) + j3) - j5); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - x18Var.f39589b)) + j5;
                }
            }
            j5 += (long) (x18Var.f39590c - x18Var.f39589b);
            x18Var = x18Var.f39593f;
            x18Var.getClass();
            j3 = j5;
        }
        return -1L;
    }

    @Override // p000.j11
    /* JADX INFO: renamed from: k */
    public final boolean mo5431k(long j, k41 k41Var) {
        k41Var.getClass();
        return m9478p(j, k41Var, k41Var.mo1486d());
    }

    /* JADX INFO: renamed from: l */
    public final long m9477l(k41 k41Var) {
        int i;
        int i2;
        k41Var.getClass();
        byte[] bArr = k41Var.f17259i;
        x18 x18Var = this.f31373i;
        if (x18Var == null) {
            return -1L;
        }
        long j = this.f31374j;
        long j2 = 0;
        if (j < 0) {
            while (j > 0) {
                x18Var = x18Var.f39594g;
                x18Var.getClass();
                j -= (long) (x18Var.f39590c - x18Var.f39589b);
            }
            if (bArr.length == 2) {
                byte b = bArr[0];
                byte b2 = bArr[1];
                while (j < this.f31374j) {
                    byte[] bArr2 = x18Var.f39588a;
                    i = (int) ((((long) x18Var.f39589b) + j2) - j);
                    int i3 = x18Var.f39590c;
                    while (true) {
                        if (i >= i3) {
                            j2 = ((long) (x18Var.f39590c - x18Var.f39589b)) + j;
                            x18Var = x18Var.f39593f;
                            x18Var.getClass();
                            j = j2;
                        } else {
                            byte b3 = bArr2[i];
                            if (b3 == b || b3 == b2) {
                                i2 = x18Var.f39589b;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                return -1L;
            }
            while (j < this.f31374j) {
                byte[] bArr3 = x18Var.f39588a;
                i = (int) ((((long) x18Var.f39589b) + j2) - j);
                int i4 = x18Var.f39590c;
                while (true) {
                    if (i < i4) {
                        byte b4 = bArr3[i];
                        int length = bArr.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                i++;
                            } else if (b4 != bArr[i5]) {
                                i5++;
                            } else {
                                i2 = x18Var.f39589b;
                            }
                        }
                    } else {
                        j2 = ((long) (x18Var.f39590c - x18Var.f39589b)) + j;
                        x18Var = x18Var.f39593f;
                        x18Var.getClass();
                        j = j2;
                    }
                }
            }
            return -1L;
        }
        j = 0;
        while (true) {
            long j3 = ((long) (x18Var.f39590c - x18Var.f39589b)) + j;
            if (j3 > 0) {
                break;
            }
            x18Var = x18Var.f39593f;
            x18Var.getClass();
            j = j3;
        }
        if (bArr.length == 2) {
            byte b5 = bArr[0];
            byte b6 = bArr[1];
            while (j < this.f31374j) {
                byte[] bArr4 = x18Var.f39588a;
                i = (int) ((((long) x18Var.f39589b) + j2) - j);
                int i6 = x18Var.f39590c;
                while (true) {
                    if (i >= i6) {
                        j2 = ((long) (x18Var.f39590c - x18Var.f39589b)) + j;
                        x18Var = x18Var.f39593f;
                        x18Var.getClass();
                        j = j2;
                    } else {
                        byte b7 = bArr4[i];
                        if (b7 == b5 || b7 == b6) {
                            i2 = x18Var.f39589b;
                        } else {
                            i++;
                        }
                    }
                }
            }
            return -1L;
        }
        while (j < this.f31374j) {
            byte[] bArr5 = x18Var.f39588a;
            i = (int) ((((long) x18Var.f39589b) + j2) - j);
            int i7 = x18Var.f39590c;
            while (true) {
                if (i < i7) {
                    byte b8 = bArr5[i];
                    int length2 = bArr.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length2) {
                            i++;
                        } else if (b8 == bArr[i8]) {
                            i2 = x18Var.f39589b;
                        } else {
                            i8++;
                        }
                    }
                } else {
                    j2 = ((long) (x18Var.f39590c - x18Var.f39589b)) + j;
                    x18Var = x18Var.f39593f;
                    x18Var.getClass();
                    j = j2;
                }
            }
        }
        return -1L;
        return ((long) (i - i2)) + j;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m9478p(long j, k41 k41Var, int i) {
        k41Var.getClass();
        if (i < 0 || j < 0 || ((long) i) + j > this.f31374j || i > k41Var.mo1486d()) {
            return false;
        }
        return i == 0 || AbstractC0040b.m721a(this, k41Var, j, j + 1, i) != -1;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m9479r() {
        return this.f31374j == 0;
    }

    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        ni0.m7575w(bArr.length, i, i2);
        x18 x18Var = this.f31373i;
        if (x18Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, x18Var.f39590c - x18Var.f39589b);
        byte[] bArr2 = x18Var.f39588a;
        int i3 = x18Var.f39589b;
        r00.m9105p(i, i3, i3 + iMin, bArr2, bArr);
        int i4 = x18Var.f39589b + iMin;
        x18Var.f39589b = i4;
        this.f31374j -= (long) iMin;
        if (i4 == x18Var.f39590c) {
            this.f31373i = x18Var.m11803a();
            a28.m73a(x18Var);
        }
        return iMin;
    }

    public final byte readByte() throws EOFException {
        if (this.f31374j == 0) {
            throw new EOFException();
        }
        x18 x18Var = this.f31373i;
        x18Var.getClass();
        int i = x18Var.f39589b;
        int i2 = x18Var.f39590c;
        int i3 = i + 1;
        byte b = x18Var.f39588a[i];
        this.f31374j--;
        if (i3 != i2) {
            x18Var.f39589b = i3;
            return b;
        }
        this.f31373i = x18Var.m11803a();
        a28.m73a(x18Var);
        return b;
    }

    /* JADX INFO: renamed from: t */
    public final byte[] m9480t(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            fr2.m3611j(ml1.m7221i(j, "byteCount: "));
            return null;
        }
        if (this.f31374j < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
        return bArr;
    }

    public final String toString() {
        long j = this.f31374j;
        if (j <= 2147483647L) {
            return m9462O((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f31374j).toString());
    }

    /* JADX INFO: renamed from: u */
    public final k41 m9481u(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            fr2.m3611j(ml1.m7221i(j, "byteCount: "));
            return null;
        }
        if (this.f31374j < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new k41(m9480t(j));
        }
        k41 k41VarM9462O = m9462O((int) j);
        m9461K(j);
        return k41VarM9462O;
    }

    /* JADX INFO: renamed from: w */
    public final long m9482w() throws EOFException {
        int i;
        if (this.f31374j == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            x18 x18Var = this.f31373i;
            x18Var.getClass();
            byte[] bArr = x18Var.f39588a;
            int i3 = x18Var.f39589b;
            int i4 = x18Var.f39590c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        z = true;
                        if (i2 != 0) {
                            break;
                        }
                        char[] cArr = AbstractC0021ak.f923a;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]})));
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    s01 s01Var = new s01();
                    s01Var.m9468b0(j);
                    s01Var.m9466Z(b);
                    throw new NumberFormatException("Number too large: ".concat(s01Var.m9460J()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.f31373i = x18Var.m11803a();
                a28.m73a(x18Var);
            } else {
                x18Var.f39589b = i3;
            }
            if (z) {
                break;
            }
        } while (this.f31373i != null);
        this.f31374j -= (long) i2;
        return j;
    }

    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        ni0.m7575w(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            x18 x18VarM9463P = m9463P(1);
            int iMin = Math.min(i3 - i, 8192 - x18VarM9463P.f39590c);
            int i4 = i + iMin;
            r00.m9105p(x18VarM9463P.f39590c, i, i4, bArr, x18VarM9463P.f39588a);
            x18VarM9463P.f39590c += iMin;
            i = i4;
        }
        this.f31374j += j;
    }

    @Override // p000.i11
    public final /* bridge */ /* synthetic */ i11 writeByte(int i) {
        m9466Z(i);
        return this;
    }

    /* JADX INFO: renamed from: y */
    public final int m9483y() throws EOFException {
        if (this.f31374j < 4) {
            throw new EOFException();
        }
        x18 x18Var = this.f31373i;
        x18Var.getClass();
        int i = x18Var.f39589b;
        int i2 = x18Var.f39590c;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = x18Var.f39588a;
        int i3 = i + 3;
        int i4 = ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = i4 | (bArr[i3] & 255);
        this.f31374j -= 4;
        if (i5 != i2) {
            x18Var.f39589b = i5;
            return i6;
        }
        this.f31373i = x18Var.m11803a();
        a28.m73a(x18Var);
        return i6;
    }

    @Override // p000.j11
    /* JADX INFO: renamed from: b */
    public final s01 mo5429b() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p000.fb8
    public final void close() {
    }

    @Override // p000.fb8, java.io.Flushable
    public final void flush() {
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            x18 x18VarM9463P = m9463P(1);
            int iMin = Math.min(i, 8192 - x18VarM9463P.f39590c);
            byteBuffer.get(x18VarM9463P.f39588a, x18VarM9463P.f39590c, iMin);
            i -= iMin;
            x18VarM9463P.f39590c += iMin;
        }
        this.f31374j += (long) iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        x18 x18Var = this.f31373i;
        if (x18Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), x18Var.f39590c - x18Var.f39589b);
        byteBuffer.put(x18Var.f39588a, x18Var.f39589b, iMin);
        int i = x18Var.f39589b + iMin;
        x18Var.f39589b = i;
        this.f31374j -= (long) iMin;
        if (i == x18Var.f39590c) {
            this.f31373i = x18Var.m11803a();
            a28.m73a(x18Var);
        }
        return iMin;
    }
}
