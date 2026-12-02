package p000;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pb1 {

    /* JADX INFO: renamed from: f */
    public static final Logger f27056f = Logger.getLogger(pb1.class.getName());

    /* JADX INFO: renamed from: g */
    public static final boolean f27057g = uc9.f35433e;

    /* JADX INFO: renamed from: a */
    public rg2 f27058a;

    /* JADX INFO: renamed from: b */
    public final byte[] f27059b;

    /* JADX INFO: renamed from: c */
    public final int f27060c;

    /* JADX INFO: renamed from: d */
    public int f27061d;

    /* JADX INFO: renamed from: e */
    public final rb9 f27062e;

    public pb1(rb9 rb9Var, int i) {
        if (i < 0) {
            fr2.m3618q("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(i, 20);
        this.f27059b = new byte[iMax];
        this.f27060c = iMax;
        this.f27062e = rb9Var;
    }

    /* JADX INFO: renamed from: f */
    public static int m8346f(String str) {
        int length;
        try {
            length = eh9.m2903a(str);
        } catch (dh9 unused) {
            length = str.getBytes(i14.f13605a).length;
        }
        return m8348h(length) + length;
    }

    /* JADX INFO: renamed from: g */
    public static int m8347g(int i) {
        return m8348h(i << 3);
    }

    /* JADX INFO: renamed from: h */
    public static int m8348h(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: i */
    public static int m8349i(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: A */
    public final void m8350A(int i, int i2) {
        m8352C((i << 3) | i2);
    }

    /* JADX INFO: renamed from: B */
    public final void m8351B(int i, int i2) {
        m8361k(20);
        m8357c(i, 0);
        m8358d(i2);
    }

    /* JADX INFO: renamed from: C */
    public final void m8352C(int i) {
        m8361k(5);
        m8358d(i);
    }

    /* JADX INFO: renamed from: D */
    public final void m8353D(int i, long j) {
        m8361k(20);
        m8357c(i, 0);
        m8359e(j);
    }

    /* JADX INFO: renamed from: E */
    public final void m8354E(long j) {
        m8361k(10);
        m8359e(j);
    }

    /* JADX INFO: renamed from: a */
    public final void m8355a(int i) {
        int i2 = this.f27061d;
        int i3 = i2 + 1;
        this.f27061d = i3;
        byte[] bArr = this.f27059b;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.f27061d = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.f27061d = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.f27061d = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    /* JADX INFO: renamed from: b */
    public final void m8356b(long j) {
        int i = this.f27061d;
        int i2 = i + 1;
        this.f27061d = i2;
        byte[] bArr = this.f27059b;
        bArr[i] = (byte) (j & 255);
        int i3 = i + 2;
        this.f27061d = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i + 3;
        this.f27061d = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i + 4;
        this.f27061d = i5;
        bArr[i4] = (byte) ((j >> 24) & 255);
        int i6 = i + 5;
        this.f27061d = i6;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i7 = i + 6;
        this.f27061d = i7;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int i8 = i + 7;
        this.f27061d = i8;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        this.f27061d = i + 8;
        bArr[i8] = (byte) (((int) (j >> 56)) & 255);
    }

    /* JADX INFO: renamed from: c */
    public final void m8357c(int i, int i2) {
        m8358d((i << 3) | i2);
    }

    /* JADX INFO: renamed from: d */
    public final void m8358d(int i) {
        boolean z = f27057g;
        byte[] bArr = this.f27059b;
        if (z) {
            while (true) {
                int i2 = i & (-128);
                int i3 = this.f27061d;
                if (i2 == 0) {
                    this.f27061d = i3 + 1;
                    uc9.m10682j(bArr, i3, (byte) i);
                    return;
                } else {
                    this.f27061d = i3 + 1;
                    uc9.m10682j(bArr, i3, (byte) ((i | 128) & 255));
                    i >>>= 7;
                }
            }
        } else {
            while (true) {
                int i4 = i & (-128);
                int i5 = this.f27061d;
                if (i4 == 0) {
                    this.f27061d = i5 + 1;
                    bArr[i5] = (byte) i;
                    return;
                } else {
                    this.f27061d = i5 + 1;
                    bArr[i5] = (byte) ((i | 128) & 255);
                    i >>>= 7;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m8359e(long j) {
        boolean z = f27057g;
        byte[] bArr = this.f27059b;
        if (z) {
            while (true) {
                long j2 = j & (-128);
                int i = this.f27061d;
                if (j2 == 0) {
                    this.f27061d = i + 1;
                    uc9.m10682j(bArr, i, (byte) j);
                    return;
                } else {
                    this.f27061d = i + 1;
                    uc9.m10682j(bArr, i, (byte) ((((int) j) | 128) & 255));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i2 = this.f27061d;
                if (j3 == 0) {
                    this.f27061d = i2 + 1;
                    bArr[i2] = (byte) j;
                    return;
                } else {
                    this.f27061d = i2 + 1;
                    bArr[i2] = (byte) ((((int) j) | 128) & 255);
                    j >>>= 7;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m8360j() {
        this.f27062e.f30273i.write(this.f27059b, 0, this.f27061d);
        this.f27061d = 0;
    }

    /* JADX INFO: renamed from: k */
    public final void m8361k(int i) {
        if (this.f27060c - this.f27061d < i) {
            m8360j();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m8362l(byte b) {
        if (this.f27061d == this.f27060c) {
            m8360j();
        }
        int i = this.f27061d;
        this.f27061d = i + 1;
        this.f27059b[i] = b;
    }

    /* JADX INFO: renamed from: m */
    public final void m8363m(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f27061d;
        int i4 = this.f27060c;
        int i5 = i4 - i3;
        byte[] bArr2 = this.f27059b;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f27061d += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f27061d = i4;
        m8360j();
        if (i7 > i4) {
            this.f27062e.f30273i.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f27061d = i7;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m8364n(int i, boolean z) {
        m8361k(11);
        m8357c(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.f27061d;
        this.f27061d = i2 + 1;
        this.f27059b[i2] = b;
    }

    /* JADX INFO: renamed from: o */
    public final void m8365o(int i, i41 i41Var) throws IOException {
        m8350A(i, 2);
        m8366p(i41Var);
    }

    /* JADX INFO: renamed from: p */
    public final void m8366p(i41 i41Var) throws IOException {
        m8352C(i41Var.size());
        m8373w(i41Var.f13706j, i41Var.mo3923g(), i41Var.size());
    }

    /* JADX INFO: renamed from: q */
    public final void m8367q(int i, int i2) {
        m8361k(14);
        m8357c(i, 5);
        m8355a(i2);
    }

    /* JADX INFO: renamed from: r */
    public final void m8368r(int i) {
        m8361k(4);
        m8355a(i);
    }

    /* JADX INFO: renamed from: s */
    public final void m8369s(int i, long j) {
        m8361k(18);
        m8357c(i, 1);
        m8356b(j);
    }

    /* JADX INFO: renamed from: t */
    public final void m8370t(long j) {
        m8361k(8);
        m8356b(j);
    }

    /* JADX INFO: renamed from: u */
    public final void m8371u(int i, int i2) {
        m8361k(20);
        m8357c(i, 0);
        if (i2 >= 0) {
            m8358d(i2);
        } else {
            m8359e(i2);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m8372v(int i) {
        if (i >= 0) {
            m8352C(i);
        } else {
            m8354E(i);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m8373w(byte[] bArr, int i, int i2) throws IOException {
        m8363m(bArr, i, i2);
    }

    /* JADX INFO: renamed from: x */
    public final void m8374x(int i, AbstractC0190f1 abstractC0190f1, lx7 lx7Var) {
        m8350A(i, 2);
        m8352C(abstractC0190f1.mo3231a(lx7Var));
        lx7Var.mo7003b(abstractC0190f1, this.f27058a);
    }

    /* JADX INFO: renamed from: y */
    public final void m8375y(int i, String str) throws IOException {
        m8350A(i, 2);
        m8376z(str);
    }

    /* JADX INFO: renamed from: z */
    public final void m8376z(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iM8348h = m8348h(length);
            int i = iM8348h + length;
            int i2 = this.f27060c;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int iMo1744U = eh9.f7701a.mo1744U(str, bArr, 0, length);
                m8352C(iMo1744U);
                m8363m(bArr, 0, iMo1744U);
                return;
            }
            if (i > i2 - this.f27061d) {
                m8360j();
            }
            int iM8348h2 = m8348h(str.length());
            int i3 = this.f27061d;
            byte[] bArr2 = this.f27059b;
            try {
                try {
                    if (iM8348h2 == iM8348h) {
                        int i4 = i3 + iM8348h2;
                        this.f27061d = i4;
                        int iMo1744U2 = eh9.f7701a.mo1744U(str, bArr2, i4, i2 - i4);
                        this.f27061d = i3;
                        m8358d((iMo1744U2 - i3) - iM8348h2);
                        this.f27061d = iMo1744U2;
                    } else {
                        int iM2903a = eh9.m2903a(str);
                        m8358d(iM2903a);
                        this.f27061d = eh9.f7701a.mo1744U(str, bArr2, this.f27061d, iM2903a);
                    }
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new eb1((IndexOutOfBoundsException) e);
                }
            } catch (dh9 e2) {
                this.f27061d = i3;
                throw e2;
            }
        } catch (dh9 e3) {
            f27056f.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
            byte[] bytes = str.getBytes(i14.f13605a);
            try {
                m8352C(bytes.length);
                m8373w(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e4) {
                throw new eb1(e4);
            }
        }
    }
}
