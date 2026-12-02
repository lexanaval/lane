package p000;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ue7 implements j11 {

    /* JADX INFO: renamed from: i */
    public final ze8 f35566i;

    /* JADX INFO: renamed from: j */
    public final s01 f35567j;

    /* JADX INFO: renamed from: k */
    public boolean f35568k;

    public ue7(ze8 ze8Var) {
        ze8Var.getClass();
        this.f35566i = ze8Var;
        this.f35567j = new s01();
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) {
        s01Var.getClass();
        if (j < 0) {
            fr2.m3611j(ml1.m7221i(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.f35568k) {
            fr2.m3619r("closed");
            return 0L;
        }
        s01 s01Var2 = this.f35567j;
        if (s01Var2.f31374j == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.f35566i.mo1811L(8192L, s01Var2) == -1) {
                return -1L;
            }
        }
        return s01Var2.mo1811L(Math.min(j, s01Var2.f31374j), s01Var);
    }

    /* JADX INFO: renamed from: V */
    public final void m10700V(long j) {
        if (!mo5430e(j)) {
            throw new EOFException();
        }
    }

    @Override // p000.j11
    /* JADX INFO: renamed from: X */
    public final InputStream mo5428X() {
        return new fy0(this, (byte) 3);
    }

    @Override // p000.j11
    /* JADX INFO: renamed from: b */
    public final s01 mo5429b() {
        return this.f35567j;
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: c */
    public final mz8 mo1812c() {
        return this.f35566i.mo1812c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f35568k) {
            return;
        }
        this.f35568k = true;
        this.f35566i.close();
        this.f35567j.m9472f();
    }

    @Override // p000.j11
    /* JADX INFO: renamed from: e */
    public final boolean mo5430e(long j) {
        s01 s01Var;
        if (j < 0) {
            fr2.m3611j(ml1.m7221i(j, "byteCount < 0: "));
            return false;
        }
        if (this.f35568k) {
            fr2.m3619r("closed");
            return false;
        }
        do {
            s01Var = this.f35567j;
            if (s01Var.f31374j >= j) {
                return true;
            }
        } while (this.f35566i.mo1811L(8192L, s01Var) != -1);
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final long m10701f(byte b, long j, long j2) {
        if (this.f35568k) {
            fr2.m3619r("closed");
            return 0L;
        }
        if (0 > j2) {
            fr2.m3611j(ml1.m7221i(j2, "fromIndex=0 toIndex="));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            s01 s01Var = this.f35567j;
            byte b2 = b;
            long j3 = j2;
            long jM9476j = s01Var.m9476j(b2, jMax, j3);
            if (jM9476j != -1) {
                return jM9476j;
            }
            long j4 = s01Var.f31374j;
            if (j4 >= j3 || this.f35566i.mo1811L(8192L, s01Var) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: g */
    public final k41 m10702g(long j) {
        m10700V(j);
        return this.f35567j.m9481u(j);
    }

    /* JADX INFO: renamed from: i */
    public final int m10703i() {
        m10700V(4L);
        return this.f35567j.m9483y();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f35568k;
    }

    /* JADX INFO: renamed from: j */
    public final int m10704j() {
        m10700V(4L);
        int iM9483y = this.f35567j.m9483y();
        return (((-16777216) & iM9483y) >>> 24) | ((16711680 & iM9483y) >>> 8) | ((65280 & iM9483y) << 8) | ((iM9483y & 255) << 24);
    }

    @Override // p000.j11
    /* JADX INFO: renamed from: k */
    public final boolean mo5431k(long j, k41 k41Var) {
        long jM721a;
        boolean z;
        boolean z2;
        long j2;
        k41Var.getClass();
        byte[] bArr = k41Var.f17259i;
        int length = bArr.length;
        if (this.f35568k) {
            fr2.m3619r("closed");
            return false;
        }
        if (length < 0 || j < 0 || length > bArr.length) {
            return false;
        }
        if (length == 0) {
            return true;
        }
        long j3 = 1;
        long j4 = j + 1;
        long j5 = length;
        ni0.m7575w(bArr.length, 0L, j5);
        if (this.f35568k) {
            fr2.m3619r("closed");
            return false;
        }
        long jMax = j;
        loop0: while (true) {
            s01 s01Var = this.f35567j;
            jM721a = AbstractC0040b.m721a(s01Var, k41Var, jMax, j4, length);
            if (jM721a == -1) {
                long j6 = s01Var.f31374j;
                z = false;
                z2 = true;
                long j7 = (j6 - j5) + j3;
                if (j7 < j4) {
                    if (j6 < j4) {
                        j2 = j3;
                    } else {
                        int iMax = (int) Math.max(j3, (j6 - j4) + j3);
                        j2 = j3;
                        int iMin = ((int) Math.min(j5, (s01Var.f31374j - jMax) + j2)) - 1;
                        if (iMax <= iMin) {
                            while (true) {
                                if (!s01Var.m9478p(s01Var.f31374j - ((long) iMin), k41Var, iMin)) {
                                    if (iMin != iMax) {
                                        iMin--;
                                    }
                                }
                            }
                        }
                    }
                    if (this.f35566i.mo1811L(8192L, s01Var) != -1) {
                        jMax = Math.max(jMax, j7);
                        j4 = j4;
                        j3 = j2;
                    }
                }
                jM721a = -1;
                break;
            }
            z = false;
            z2 = true;
            break;
        }
        return jM721a != -1 ? z2 : z;
    }

    /* JADX INFO: renamed from: l */
    public final long m10705l() throws EOFException {
        char c;
        char c2;
        long jM9483y;
        m10700V(8L);
        s01 s01Var = this.f35567j;
        if (s01Var.f31374j < 8) {
            throw new EOFException();
        }
        x18 x18Var = s01Var.f31373i;
        x18Var.getClass();
        int i = x18Var.f39589b;
        int i2 = x18Var.f39590c;
        if (i2 - i < 8) {
            jM9483y = ((((long) s01Var.m9483y()) & 4294967295L) << 32) | (((long) s01Var.m9483y()) & 4294967295L);
            c = 24;
            c2 = '(';
        } else {
            byte[] bArr = x18Var.f39588a;
            c = 24;
            c2 = '(';
            int i3 = i + 7;
            long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
            int i4 = i + 8;
            jM9483y = j | (((long) bArr[i3]) & 255);
            s01Var.f31374j -= 8;
            if (i4 == i2) {
                s01Var.f31373i = x18Var.m11803a();
                a28.m73a(x18Var);
            } else {
                x18Var.f39589b = i4;
            }
        }
        return (((-72057594037927936L) & jM9483y) >>> 56) | ((71776119061217280L & jM9483y) >>> c2) | ((280375465082880L & jM9483y) >>> c) | ((1095216660480L & jM9483y) >>> 8) | ((4278190080L & jM9483y) << 8) | ((16711680 & jM9483y) << c) | ((65280 & jM9483y) << c2) | ((jM9483y & 255) << 56);
    }

    /* JADX INFO: renamed from: p */
    public final short m10706p() {
        m10700V(2L);
        return this.f35567j.m9457A();
    }

    /* JADX INFO: renamed from: r */
    public final boolean m10707r() {
        if (this.f35568k) {
            fr2.m3619r("closed");
            return false;
        }
        s01 s01Var = this.f35567j;
        return s01Var.m9479r() && this.f35566i.mo1811L(8192L, s01Var) == -1;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        s01 s01Var = this.f35567j;
        if (s01Var.f31374j == 0 && this.f35566i.mo1811L(8192L, s01Var) == -1) {
            return -1;
        }
        return s01Var.read(byteBuffer);
    }

    public final byte readByte() {
        m10700V(1L);
        return this.f35567j.readByte();
    }

    /* JADX INFO: renamed from: t */
    public final short m10708t() {
        m10700V(2L);
        return this.f35567j.m9458B();
    }

    public final String toString() {
        return "buffer(" + this.f35566i + ')';
    }

    /* JADX INFO: renamed from: u */
    public final String m10709u(long j) {
        m10700V(j);
        return this.f35567j.m9459H(j, z81.f43002a);
    }

    /* JADX INFO: renamed from: w */
    public final String m10710w(long j) {
        if (j < 0) {
            fr2.m3611j(ml1.m7221i(j, "limit < 0: "));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jM10701f = m10701f((byte) 10, 0L, j2);
        s01 s01Var = this.f35567j;
        if (jM10701f != -1) {
            return AbstractC0040b.m723c(jM10701f, s01Var);
        }
        if (j2 < Long.MAX_VALUE && mo5430e(j2) && s01Var.m9475i(j2 - 1) == 13 && mo5430e(j2 + 1) && s01Var.m9475i(j2) == 10) {
            return AbstractC0040b.m723c(j2, s01Var);
        }
        s01 s01Var2 = new s01();
        s01Var.m9474g(s01Var2, 0L, Math.min(32L, s01Var.f31374j));
        throw new EOFException("\\n not found: limit=" + Math.min(s01Var.f31374j, j) + " content=" + s01Var2.m9481u(s01Var2.f31374j).mo1487e() + (char) 8230);
    }

    /* JADX INFO: renamed from: y */
    public final void m10711y(long j) {
        if (this.f35568k) {
            fr2.m3619r("closed");
            return;
        }
        while (j > 0) {
            s01 s01Var = this.f35567j;
            if (s01Var.f31374j == 0 && this.f35566i.mo1811L(8192L, s01Var) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, s01Var.f31374j);
            s01Var.m9461K(jMin);
            j -= jMin;
        }
    }
}
