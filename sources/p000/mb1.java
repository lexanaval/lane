package p000;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mb1 extends nb1 {

    /* JADX INFO: renamed from: k */
    public final FileInputStream f21139k;

    /* JADX INFO: renamed from: l */
    public final byte[] f21140l;

    /* JADX INFO: renamed from: m */
    public int f21141m;

    /* JADX INFO: renamed from: n */
    public int f21142n;

    /* JADX INFO: renamed from: o */
    public int f21143o;

    /* JADX INFO: renamed from: p */
    public int f21144p;

    /* JADX INFO: renamed from: q */
    public int f21145q;

    /* JADX INFO: renamed from: r */
    public int f21146r = Integer.MAX_VALUE;

    public mb1(FileInputStream fileInputStream) {
        Charset charset = i14.f13605a;
        this.f21139k = fileInputStream;
        this.f21140l = new byte[4096];
        this.f21141m = 0;
        this.f21143o = 0;
        this.f21145q = 0;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: A */
    public final int mo6683A() {
        return m7127J();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: B */
    public final long mo6684B() {
        return m7128K();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: C */
    public final boolean mo6685C(int i) throws k24 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                m7132O(8);
                return true;
            }
            if (i2 == 2) {
                m7132O(m7127J());
                return true;
            }
            if (i2 == 3) {
                m7462D();
                mo6693a(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw k24.m5976b();
            }
            m7132O(4);
            return true;
        }
        int i4 = this.f21141m - this.f21143o;
        byte[] bArr = this.f21140l;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.f21143o;
                this.f21143o = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw k24.m5977c();
        }
        while (i3 < 10) {
            if (this.f21143o == this.f21141m) {
                m7131N(1);
            }
            int i6 = this.f21143o;
            this.f21143o = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw k24.m5977c();
        return true;
    }

    /* JADX INFO: renamed from: E */
    public final byte[] m7122E(int i) throws IOException {
        byte[] bArrM7123F = m7123F(i);
        if (bArrM7123F != null) {
            return bArrM7123F;
        }
        int i2 = this.f21143o;
        int i3 = this.f21141m;
        int length = i3 - i2;
        this.f21145q += i3;
        this.f21143o = 0;
        this.f21141m = 0;
        ArrayList arrayListM7124G = m7124G(i - length);
        byte[] bArr = new byte[i];
        System.arraycopy(this.f21140l, i2, bArr, 0, length);
        int size = arrayListM7124G.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListM7124G.get(i4);
            i4++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: F */
    public final byte[] m7123F(int i) throws IOException {
        if (i == 0) {
            return i14.f13606b;
        }
        if (i < 0) {
            throw k24.m5978d();
        }
        int i2 = this.f21145q;
        int i3 = this.f21143o;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw new k24("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.f21146r;
        if (i4 > i5) {
            m7132O((i5 - i2) - i3);
            throw k24.m5979e();
        }
        int i6 = this.f21141m - i3;
        int i7 = i - i6;
        FileInputStream fileInputStream = this.f21139k;
        if (i7 >= 4096) {
            try {
                if (i7 > fileInputStream.available()) {
                    return null;
                }
            } catch (k24 e) {
                e.f17174i = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f21140l, this.f21143o, bArr, 0, i6);
        this.f21145q += this.f21141m;
        this.f21143o = 0;
        this.f21141m = 0;
        while (i6 < i) {
            try {
                int i8 = fileInputStream.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    throw k24.m5979e();
                }
                this.f21145q += i8;
                i6 += i8;
            } catch (k24 e2) {
                e2.f17174i = true;
                throw e2;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: G */
    public final ArrayList m7124G(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = this.f21139k.read(bArr, i2, iMin - i2);
                if (i3 == -1) {
                    throw k24.m5979e();
                }
                this.f21145q += i3;
                i2 += i3;
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: H */
    public final int m7125H() throws k24 {
        int i = this.f21143o;
        if (this.f21141m - i < 4) {
            m7131N(4);
            i = this.f21143o;
        }
        this.f21143o = i + 4;
        byte[] bArr = this.f21140l;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    /* JADX INFO: renamed from: I */
    public final long m7126I() throws k24 {
        int i = this.f21143o;
        if (this.f21141m - i < 8) {
            m7131N(8);
            i = this.f21143o;
        }
        this.f21143o = i + 8;
        byte[] bArr = this.f21140l;
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
    
        if (r3[r2] < 0) goto L32;
     */
    /* JADX INFO: renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m7127J() {
        /*
            r6 = this;
            int r0 = r6.f21143o
            int r1 = r6.f21141m
            if (r1 == r0) goto L68
            int r2 = r0 + 1
            byte[] r3 = r6.f21140l
            r4 = r3[r0]
            if (r4 < 0) goto L11
            r6.f21143o = r2
            return r4
        L11:
            int r1 = r1 - r2
            r5 = 9
            if (r1 < r5) goto L68
            int r1 = r0 + 2
            r2 = r3[r2]
            int r2 = r2 << 7
            r4 = r4 ^ r2
            if (r4 >= 0) goto L22
            r4 = r4 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L6e
        L22:
            int r2 = r0 + 3
            r1 = r3[r1]
            int r1 = r1 << 14
            r4 = r4 ^ r1
            if (r4 < 0) goto L2f
            r4 = r4 ^ 16256(0x3f80, float:2.278E-41)
        L2d:
            r1 = r2
            goto L6e
        L2f:
            int r1 = r0 + 4
            r2 = r3[r2]
            int r2 = r2 << 21
            r4 = r4 ^ r2
            if (r4 >= 0) goto L3d
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r4 = r4 ^ r0
            goto L6e
        L3d:
            int r2 = r0 + 5
            r1 = r3[r1]
            int r5 = r1 << 28
            r4 = r4 ^ r5
            r5 = 266354560(0xfe03f80, float:2.2112565E-29)
            r4 = r4 ^ r5
            if (r1 >= 0) goto L2d
            int r1 = r0 + 6
            r2 = r3[r2]
            if (r2 >= 0) goto L6e
            int r2 = r0 + 7
            r1 = r3[r1]
            if (r1 >= 0) goto L2d
            int r1 = r0 + 8
            r2 = r3[r2]
            if (r2 >= 0) goto L6e
            int r2 = r0 + 9
            r1 = r3[r1]
            if (r1 >= 0) goto L2d
            int r1 = r0 + 10
            r0 = r3[r2]
            if (r0 >= 0) goto L6e
        L68:
            long r0 = r6.m7129L()
            int r6 = (int) r0
            return r6
        L6e:
            r6.f21143o = r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.mb1.m7127J():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ad, code lost:
    
        if (r3[r2] < 0) goto L39;
     */
    /* JADX INFO: renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long m7128K() {
        /*
            r12 = this;
            int r0 = r12.f21143o
            int r1 = r12.f21141m
            if (r1 == r0) goto Laf
            int r2 = r0 + 1
            byte[] r3 = r12.f21140l
            r4 = r3[r0]
            if (r4 < 0) goto L12
            r12.f21143o = r2
            long r0 = (long) r4
            return r0
        L12:
            int r1 = r1 - r2
            r5 = 9
            if (r1 < r5) goto Laf
            int r1 = r0 + 2
            r2 = r3[r2]
            int r2 = r2 << 7
            r4 = r4 ^ r2
            if (r4 >= 0) goto L25
            r4 = r4 ^ (-128(0xffffffffffffff80, float:NaN))
        L22:
            long r2 = (long) r4
            goto Lb8
        L25:
            int r2 = r0 + 3
            r1 = r3[r1]
            int r1 = r1 << 14
            r4 = r4 ^ r1
            if (r4 < 0) goto L36
            r4 = r4 ^ 16256(0x3f80, float:2.278E-41)
            long r0 = (long) r4
        L31:
            r10 = r0
            r1 = r2
            r2 = r10
            goto Lb8
        L36:
            int r1 = r0 + 4
            r2 = r3[r2]
            int r2 = r2 << 21
            r4 = r4 ^ r2
            if (r4 >= 0) goto L44
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r4 = r4 ^ r0
            goto L22
        L44:
            long r4 = (long) r4
            int r2 = r0 + 5
            r1 = r3[r1]
            long r6 = (long) r1
            r1 = 28
            long r6 = r6 << r1
            long r4 = r4 ^ r6
            r6 = 0
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L59
            r0 = 266354560(0xfe03f80, double:1.315966377E-315)
        L57:
            long r0 = r0 ^ r4
            goto L31
        L59:
            int r1 = r0 + 6
            r2 = r3[r2]
            long r8 = (long) r2
            r2 = 35
            long r8 = r8 << r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L6d
            r2 = -34093383808(0xfffffff80fe03f80, double:NaN)
        L6b:
            long r2 = r2 ^ r4
            goto Lb8
        L6d:
            int r2 = r0 + 7
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 42
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L80
            r0 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
            goto L57
        L80:
            int r1 = r0 + 8
            r2 = r3[r2]
            long r8 = (long) r2
            r2 = 49
            long r8 = r8 << r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L93
            r2 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
            goto L6b
        L93:
            int r2 = r0 + 9
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 56
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            r8 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 >= 0) goto Lb6
            int r1 = r0 + 10
            r0 = r3[r2]
            long r2 = (long) r0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 >= 0) goto Lb4
        Laf:
            long r0 = r12.m7129L()
            return r0
        Lb4:
            r2 = r4
            goto Lb8
        Lb6:
            r1 = r2
            goto Lb4
        Lb8:
            r12.f21143o = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.mb1.m7128K():long");
    }

    /* JADX INFO: renamed from: L */
    public final long m7129L() throws k24 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.f21143o == this.f21141m) {
                m7131N(1);
            }
            int i2 = this.f21143o;
            this.f21143o = i2 + 1;
            byte b = this.f21140l[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw k24.m5977c();
    }

    /* JADX INFO: renamed from: M */
    public final void m7130M() {
        int i = this.f21141m + this.f21142n;
        this.f21141m = i;
        int i2 = this.f21145q + i;
        int i3 = this.f21146r;
        if (i2 <= i3) {
            this.f21142n = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f21142n = i4;
        this.f21141m = i - i4;
    }

    /* JADX INFO: renamed from: N */
    public final void m7131N(int i) throws k24 {
        if (m7133P(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.f21145q) - this.f21143o) {
            throw k24.m5979e();
        }
        throw new k24("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: O */
    public final void m7132O(int i) throws k24 {
        int i2 = this.f21141m;
        int i3 = this.f21143o;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.f21143o = i3 + i;
            return;
        }
        FileInputStream fileInputStream = this.f21139k;
        if (i < 0) {
            throw k24.m5978d();
        }
        int i5 = this.f21145q;
        int i6 = i5 + i3;
        int i7 = i6 + i;
        int i8 = this.f21146r;
        if (i7 > i8) {
            m7132O((i8 - i5) - i3);
            throw k24.m5979e();
        }
        this.f21145q = i6;
        this.f21141m = 0;
        this.f21143o = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long jSkip = fileInputStream.skip(j);
                    if (jSkip >= 0 && jSkip <= j) {
                        if (jSkip == 0) {
                            break;
                        } else {
                            i4 += (int) jSkip;
                        }
                    } else {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                } catch (k24 e) {
                    e.f17174i = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f21145q += i4;
                m7130M();
                throw th;
            }
        }
        this.f21145q += i4;
        m7130M();
        if (i4 >= i) {
            return;
        }
        int i9 = this.f21141m;
        int i10 = i9 - this.f21143o;
        this.f21143o = i9;
        m7131N(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.f21141m;
            if (i11 <= i12) {
                this.f21143o = i11;
                return;
            } else {
                i10 += i12;
                this.f21143o = i12;
                m7131N(1);
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final boolean m7133P(int i) throws IOException {
        FileInputStream fileInputStream = this.f21139k;
        int i2 = this.f21143o;
        int i3 = i2 + i;
        int i4 = this.f21141m;
        if (i3 <= i4) {
            fr2.m3619r(tc5.m10168k(i, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i5 = this.f21145q;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.f21146r) {
            byte[] bArr = this.f21140l;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                i5 = this.f21145q + i2;
                this.f21145q = i5;
                i4 = this.f21141m - i2;
                this.f21141m = i4;
                this.f21143o = 0;
            }
            try {
                int i6 = fileInputStream.read(bArr, i4, Math.min(bArr.length - i4, (Integer.MAX_VALUE - i5) - i4));
                if (i6 == 0 || i6 < -1 || i6 > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i6 + "\nThe InputStream implementation is buggy.");
                }
                if (i6 > 0) {
                    this.f21141m += i6;
                    m7130M();
                    if (this.f21141m >= i) {
                        return true;
                    }
                    return m7133P(i);
                }
            } catch (k24 e) {
                e.f17174i = true;
                throw e;
            }
        }
        return false;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: a */
    public final void mo6693a(int i) throws k24 {
        if (this.f21144p != i) {
            throw new k24("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: b */
    public final int mo6694b() {
        return this.f21145q + this.f21143o;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: c */
    public final boolean mo6695c() {
        return this.f21143o == this.f21141m && !m7133P(1);
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: h */
    public final void mo6696h(int i) {
        this.f21146r = i;
        m7130M();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: j */
    public final int mo6697j(int i) throws k24 {
        if (i < 0) {
            throw k24.m5978d();
        }
        int i2 = this.f21145q + this.f21143o + i;
        if (i2 < 0) {
            throw new k24("Failed to parse the message.");
        }
        int i3 = this.f21146r;
        if (i2 > i3) {
            throw k24.m5979e();
        }
        this.f21146r = i2;
        m7130M();
        return i3;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: k */
    public final boolean mo6698k() {
        return m7128K() != 0;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: l */
    public final i41 mo6699l() throws IOException {
        int iM7127J = m7127J();
        int i = this.f21141m;
        int i2 = this.f21143o;
        int i3 = i - i2;
        byte[] bArr = this.f21140l;
        if (iM7127J <= i3 && iM7127J > 0) {
            i41 i41VarM4868c = i41.m4868c(bArr, i2, iM7127J);
            this.f21143o += iM7127J;
            return i41VarM4868c;
        }
        if (iM7127J == 0) {
            return i41.f13703k;
        }
        if (iM7127J < 0) {
            throw k24.m5978d();
        }
        byte[] bArrM7123F = m7123F(iM7127J);
        if (bArrM7123F != null) {
            return i41.m4868c(bArrM7123F, 0, bArrM7123F.length);
        }
        int i4 = this.f21143o;
        int i5 = this.f21141m;
        int length = i5 - i4;
        this.f21145q += i5;
        this.f21143o = 0;
        this.f21141m = 0;
        ArrayList arrayListM7124G = m7124G(iM7127J - length);
        byte[] bArr2 = new byte[iM7127J];
        System.arraycopy(bArr, i4, bArr2, 0, length);
        int size = arrayListM7124G.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayListM7124G.get(i6);
            i6++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        i41 i41Var = i41.f13703k;
        return new i41(bArr2);
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: m */
    public final double mo6700m() {
        return Double.longBitsToDouble(m7126I());
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: n */
    public final int mo6701n() {
        return m7127J();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: o */
    public final int mo6702o() {
        return m7125H();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: p */
    public final long mo6703p() {
        return m7126I();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: q */
    public final float mo6704q() {
        return Float.intBitsToFloat(m7125H());
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: r */
    public final int mo6705r() {
        return m7127J();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: s */
    public final long mo6706s() {
        return m7128K();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: t */
    public final int mo6707t() {
        return m7125H();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: u */
    public final long mo6708u() {
        return m7126I();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: v */
    public final int mo6709v() {
        int iM7127J = m7127J();
        return (iM7127J >>> 1) ^ (-(iM7127J & 1));
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: w */
    public final long mo6710w() {
        long jM7128K = m7128K();
        return (jM7128K >>> 1) ^ (-(jM7128K & 1));
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: x */
    public final String mo6711x() throws k24 {
        int iM7127J = m7127J();
        byte[] bArr = this.f21140l;
        if (iM7127J > 0) {
            int i = this.f21141m;
            int i2 = this.f21143o;
            if (iM7127J <= i - i2) {
                String str = new String(bArr, i2, iM7127J, i14.f13605a);
                this.f21143o += iM7127J;
                return str;
            }
        }
        if (iM7127J == 0) {
            return "";
        }
        if (iM7127J < 0) {
            throw k24.m5978d();
        }
        if (iM7127J > this.f21141m) {
            return new String(m7122E(iM7127J), i14.f13605a);
        }
        m7131N(iM7127J);
        String str2 = new String(bArr, this.f21143o, iM7127J, i14.f13605a);
        this.f21143o += iM7127J;
        return str2;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: y */
    public final String mo6712y() throws IOException {
        int iM7127J = m7127J();
        int i = this.f21143o;
        int i2 = this.f21141m;
        int i3 = i2 - i;
        byte[] bArrM7122E = this.f21140l;
        if (iM7127J <= i3 && iM7127J > 0) {
            this.f21143o = i + iM7127J;
        } else {
            if (iM7127J == 0) {
                return "";
            }
            if (iM7127J < 0) {
                throw k24.m5978d();
            }
            i = 0;
            if (iM7127J <= i2) {
                m7131N(iM7127J);
                this.f21143o = iM7127J;
            } else {
                bArrM7122E = m7122E(iM7127J);
            }
        }
        return eh9.f7701a.mo1743S(bArrM7122E, i, iM7127J);
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: z */
    public final int mo6713z() throws k24 {
        if (mo6695c()) {
            this.f21144p = 0;
            return 0;
        }
        int iM7127J = m7127J();
        this.f21144p = iM7127J;
        if ((iM7127J >>> 3) != 0) {
            return iM7127J;
        }
        throw new k24("Protocol message contained an invalid tag (zero).");
    }
}
