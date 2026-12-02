package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lb1 extends nb1 {

    /* JADX INFO: renamed from: k */
    public final byte[] f19485k;

    /* JADX INFO: renamed from: l */
    public int f19486l;

    /* JADX INFO: renamed from: m */
    public int f19487m;

    /* JADX INFO: renamed from: n */
    public int f19488n;

    /* JADX INFO: renamed from: o */
    public final int f19489o;

    /* JADX INFO: renamed from: p */
    public int f19490p;

    /* JADX INFO: renamed from: q */
    public int f19491q = Integer.MAX_VALUE;

    public lb1(byte[] bArr, int i, int i2, boolean z) {
        this.f19485k = bArr;
        this.f19486l = i2 + i;
        this.f19488n = i;
        this.f19489o = i;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: A */
    public final int mo6683A() {
        return m6688G();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: B */
    public final long mo6684B() {
        return m6689H();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: C */
    public final boolean mo6685C(int i) throws k24 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                m6692K(8);
                return true;
            }
            if (i2 == 2) {
                m6692K(m6688G());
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
            m6692K(4);
            return true;
        }
        int i4 = this.f19486l - this.f19488n;
        byte[] bArr = this.f19485k;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.f19488n;
                this.f19488n = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw k24.m5977c();
        }
        while (i3 < 10) {
            int i6 = this.f19488n;
            if (i6 == this.f19486l) {
                throw k24.m5979e();
            }
            this.f19488n = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw k24.m5977c();
        return true;
    }

    /* JADX INFO: renamed from: E */
    public final int m6686E() throws k24 {
        int i = this.f19488n;
        if (this.f19486l - i < 4) {
            throw k24.m5979e();
        }
        this.f19488n = i + 4;
        byte[] bArr = this.f19485k;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    /* JADX INFO: renamed from: F */
    public final long m6687F() throws k24 {
        int i = this.f19488n;
        if (this.f19486l - i < 8) {
            throw k24.m5979e();
        }
        this.f19488n = i + 8;
        byte[] bArr = this.f19485k;
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
    
        if (r3[r2] < 0) goto L32;
     */
    /* JADX INFO: renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m6688G() {
        /*
            r6 = this;
            int r0 = r6.f19488n
            int r1 = r6.f19486l
            if (r1 == r0) goto L68
            int r2 = r0 + 1
            byte[] r3 = r6.f19485k
            r4 = r3[r0]
            if (r4 < 0) goto L11
            r6.f19488n = r2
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
            long r0 = r6.m6690I()
            int r6 = (int) r0
            return r6
        L6e:
            r6.f19488n = r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.lb1.m6688G():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ad, code lost:
    
        if (r3[r2] < 0) goto L39;
     */
    /* JADX INFO: renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long m6689H() {
        /*
            r12 = this;
            int r0 = r12.f19488n
            int r1 = r12.f19486l
            if (r1 == r0) goto Laf
            int r2 = r0 + 1
            byte[] r3 = r12.f19485k
            r4 = r3[r0]
            if (r4 < 0) goto L12
            r12.f19488n = r2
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
            long r0 = r12.m6690I()
            return r0
        Lb4:
            r2 = r4
            goto Lb8
        Lb6:
            r1 = r2
            goto Lb4
        Lb8:
            r12.f19488n = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.lb1.m6689H():long");
    }

    /* JADX INFO: renamed from: I */
    public final long m6690I() throws k24 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.f19488n;
            if (i2 == this.f19486l) {
                throw k24.m5979e();
            }
            this.f19488n = i2 + 1;
            byte b = this.f19485k[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw k24.m5977c();
    }

    /* JADX INFO: renamed from: J */
    public final void m6691J() {
        int i = this.f19486l + this.f19487m;
        this.f19486l = i;
        int i2 = i - this.f19489o;
        int i3 = this.f19491q;
        if (i2 <= i3) {
            this.f19487m = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f19487m = i4;
        this.f19486l = i - i4;
    }

    /* JADX INFO: renamed from: K */
    public final void m6692K(int i) throws k24 {
        if (i < 0) {
            throw k24.m5978d();
        }
        int i2 = this.f19486l;
        int i3 = this.f19488n;
        if (i > i2 - i3) {
            throw k24.m5979e();
        }
        this.f19488n = i3 + i;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: a */
    public final void mo6693a(int i) throws k24 {
        if (this.f19490p != i) {
            throw new k24("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: b */
    public final int mo6694b() {
        return this.f19488n - this.f19489o;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: c */
    public final boolean mo6695c() {
        return this.f19488n == this.f19486l;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: h */
    public final void mo6696h(int i) {
        this.f19491q = i;
        m6691J();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: j */
    public final int mo6697j(int i) {
        if (i < 0) {
            throw k24.m5978d();
        }
        int iMo6694b = mo6694b() + i;
        if (iMo6694b < 0) {
            throw new k24("Failed to parse the message.");
        }
        int i2 = this.f19491q;
        if (iMo6694b > i2) {
            throw k24.m5979e();
        }
        this.f19491q = iMo6694b;
        m6691J();
        return i2;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: k */
    public final boolean mo6698k() {
        return m6689H() != 0;
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: l */
    public final i41 mo6699l() throws k24 {
        byte[] bArrCopyOfRange;
        int iM6688G = m6688G();
        byte[] bArr = this.f19485k;
        if (iM6688G > 0) {
            int i = this.f19486l;
            int i2 = this.f19488n;
            if (iM6688G <= i - i2) {
                i41 i41VarM4868c = i41.m4868c(bArr, i2, iM6688G);
                this.f19488n += iM6688G;
                return i41VarM4868c;
            }
        }
        if (iM6688G == 0) {
            return i41.f13703k;
        }
        if (iM6688G > 0) {
            int i3 = this.f19486l;
            int i4 = this.f19488n;
            if (iM6688G > i3 - i4) {
                throw k24.m5979e();
            }
            int i5 = iM6688G + i4;
            this.f19488n = i5;
            bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
        } else {
            if (iM6688G != 0) {
                throw k24.m5978d();
            }
            bArrCopyOfRange = i14.f13606b;
        }
        i41 i41Var = i41.f13703k;
        return new i41(bArrCopyOfRange);
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: m */
    public final double mo6700m() {
        return Double.longBitsToDouble(m6687F());
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: n */
    public final int mo6701n() {
        return m6688G();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: o */
    public final int mo6702o() {
        return m6686E();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: p */
    public final long mo6703p() {
        return m6687F();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: q */
    public final float mo6704q() {
        return Float.intBitsToFloat(m6686E());
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: r */
    public final int mo6705r() {
        return m6688G();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: s */
    public final long mo6706s() {
        return m6689H();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: t */
    public final int mo6707t() {
        return m6686E();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: u */
    public final long mo6708u() {
        return m6687F();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: v */
    public final int mo6709v() {
        int iM6688G = m6688G();
        return (iM6688G >>> 1) ^ (-(iM6688G & 1));
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: w */
    public final long mo6710w() {
        long jM6689H = m6689H();
        return (jM6689H >>> 1) ^ (-(jM6689H & 1));
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: x */
    public final String mo6711x() throws k24 {
        int iM6688G = m6688G();
        if (iM6688G > 0) {
            int i = this.f19486l;
            int i2 = this.f19488n;
            if (iM6688G <= i - i2) {
                String str = new String(this.f19485k, i2, iM6688G, i14.f13605a);
                this.f19488n += iM6688G;
                return str;
            }
        }
        if (iM6688G == 0) {
            return "";
        }
        if (iM6688G < 0) {
            throw k24.m5978d();
        }
        throw k24.m5979e();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: y */
    public final String mo6712y() throws k24 {
        int iM6688G = m6688G();
        if (iM6688G > 0) {
            int i = this.f19486l;
            int i2 = this.f19488n;
            if (iM6688G <= i - i2) {
                String strMo1743S = eh9.f7701a.mo1743S(this.f19485k, i2, iM6688G);
                this.f19488n += iM6688G;
                return strMo1743S;
            }
        }
        if (iM6688G == 0) {
            return "";
        }
        if (iM6688G <= 0) {
            throw k24.m5978d();
        }
        throw k24.m5979e();
    }

    @Override // p000.nb1
    /* JADX INFO: renamed from: z */
    public final int mo6713z() throws k24 {
        if (mo6695c()) {
            this.f19490p = 0;
            return 0;
        }
        int iM6688G = m6688G();
        this.f19490p = iM6688G;
        if ((iM6688G >>> 3) != 0) {
            return iM6688G;
        }
        throw new k24("Protocol message contained an invalid tag (zero).");
    }
}
