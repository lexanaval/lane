package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vj7 {

    /* JADX INFO: renamed from: a */
    public final ce5 f37181a;

    /* JADX INFO: renamed from: b */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f37182b;

    /* JADX INFO: renamed from: c */
    public final C0950zl f37183c;

    /* JADX INFO: renamed from: d */
    public final hy8 f37184d;

    /* JADX INFO: renamed from: e */
    public final pe5 f37185e;

    /* JADX INFO: renamed from: f */
    public boolean f37186f;

    /* JADX INFO: renamed from: g */
    public boolean f37187g;

    /* JADX INFO: renamed from: h */
    public boolean f37188h;

    /* JADX INFO: renamed from: i */
    public RunnableC0001a0 f37189i;

    /* JADX INFO: renamed from: j */
    public long f37190j;

    /* JADX INFO: renamed from: k */
    public final zj5 f37191k;

    /* JADX INFO: renamed from: l */
    public final we5 f37192l;

    public vj7(ce5 ce5Var, ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj) {
        this.f37181a = ce5Var;
        this.f37182b = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        C0950zl c0950zl = new C0950zl((byte) 8);
        c0950zl.f43517k = new long[192];
        c0950zl.f43518l = new long[192];
        this.f37183c = c0950zl;
        this.f37184d = new hy8();
        this.f37185e = new pe5();
        this.f37190j = -1L;
        this.f37191k = new zj5(this, (byte) 24);
        this.f37192l = new we5();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m11034c(im5 im5Var) {
        zv5 zv5Var = im5Var.f14812b0;
        return (zv5Var == null || m15.m7061v(((gd3) zv5Var).m4031b())) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    public static long m11035f(te4 te4Var) {
        C0288hp c0288hp = te4Var.f33828N;
        im5 im5Var = (im5) c0288hp.f13142e;
        long jM8248d = 0;
        for (im5 im5Var2 = (yy3) c0288hp.f13141d; im5Var2 != null && im5Var2 != im5Var; im5Var2 = im5Var2.f14789E) {
            if (m11034c(im5Var2)) {
                return 9223372034707292159L;
            }
            jM8248d = p04.m8248d(jM8248d, im5Var2.f14798N);
        }
        return jM8248d;
    }

    /* JADX INFO: renamed from: i */
    public static void m11036i(te4 te4Var) {
        if (!te4Var.f33842k || m11034c((im5) te4Var.f33828N.f13142e)) {
            return;
        }
        te4Var.f33842k = false;
        if (te4Var.f33844m) {
            te4Var.f33843l = m11035f(te4Var);
            te4Var.f33844m = false;
        }
        if (p04.m8246b(te4Var.f33843l, 9223372034707292159L)) {
            return;
        }
        kf5 kf5VarM10203A = te4Var.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            m11036i((te4) objArr[i2]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x024a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x024c A[LOOP:9: B:90:0x021b->B:102:0x024c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:105:0x0253 A[ADDED_TO_REGION, LOOP:12: B:105:0x0253->B:106:0x0255, LOOP_START, PHI: r1
  0x0253: PHI (r1v8 gy8) = (r1v7 gy8), (r1v9 gy8) binds: [B:104:0x0251, B:106:0x0255] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:106:0x0255 A[LOOP:12: B:105:0x0253->B:106:0x0255, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x0260  */
    /* JADX WARN: Code duplicated, block: B:131:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x024f A[EDGE_INSN: B:132:0x024f->B:103:0x024f BREAK  A[LOOP:9: B:90:0x021b->B:102:0x024c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x024f A[EDGE_INSN: B:133:0x024f->B:103:0x024f BREAK  A[LOOP:9: B:90:0x021b->B:102:0x024c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0176  */
    /* JADX WARN: Code duplicated, block: B:69:0x0180 A[ADDED_TO_REGION, LOOP:7: B:69:0x0180->B:70:0x0182, LOOP_START, PHI: r3
  0x0180: PHI (r3v6 gy8) = (r3v5 gy8), (r3v7 gy8) binds: [B:68:0x017e, B:70:0x0182] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0182 A[LOOP:7: B:69:0x0180->B:70:0x0182, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x0208  */
    /* JADX WARN: Code duplicated, block: B:87:0x020f  */
    /* JADX WARN: Code duplicated, block: B:89:0x021a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0227  */
    /* JADX WARN: Code duplicated, block: B:94:0x0232  */
    /* JADX WARN: Code duplicated, block: B:96:0x0238  */
    /* JADX WARN: Code duplicated, block: B:98:0x0241 A[LOOP:11: B:97:0x023f->B:98:0x0241, LOOP_END] */
    /* JADX INFO: renamed from: a */
    public final void m11037a() {
        boolean z;
        long j;
        int i;
        long j2;
        long j3;
        int i2;
        long j4;
        Object[] objArr;
        long[] jArr;
        int length;
        gy8 gy8Var;
        int i3;
        long j5;
        int i4;
        long j6;
        int i5;
        gy8 gy8Var2;
        long[] jArr2;
        long[] jArr3;
        int i6;
        int i7;
        int i8;
        long j7;
        long j8;
        float[] fArr;
        gy8 gy8Var3;
        long[] jArr4;
        long j9;
        long j10;
        RunnableC0001a0 runnableC0001a0 = this.f37189i;
        if (runnableC0001a0 != null) {
            this.f37182b.removeCallbacks(runnableC0001a0);
            this.f37189i = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f37186f;
        boolean z3 = z2 || this.f37187g;
        C0950zl c0950zl = this.f37183c;
        boolean z4 = true;
        hy8 hy8Var = this.f37184d;
        if (z2) {
            this.f37186f = false;
            pe5 pe5Var = this.f37185e;
            Object[] objArr2 = pe5Var.f27193a;
            int i9 = pe5Var.f27194b;
            for (int i10 = 0; i10 < i9; i10++) {
                ((w73) objArr2[i10]).mo240b();
            }
            long[] jArr5 = (long[]) c0950zl.f43517k;
            int i11 = c0950zl.f43516j;
            int i12 = 0;
            while (i12 < jArr5.length - 2 && i12 < i11) {
                long j11 = jArr5[i12 + 2];
                boolean z5 = z4;
                int i13 = i11;
                if ((((int) (j11 >> 60)) & 1) != 0) {
                    long j12 = jArr5[i12];
                    long j13 = jArr5[i12 + 1];
                    gy8 gy8Var4 = (gy8) hy8Var.f13499a.m7396b(((int) j11) & 33554431);
                    while (gy8Var4 != null) {
                        gy8 gy8Var5 = gy8Var4.f11948d;
                        boolean z6 = z3;
                        long j14 = gy8Var4.f11951g;
                        boolean z7 = (jCurrentTimeMillis - j14 >= 0 || j14 == Long.MIN_VALUE) ? z5 : false;
                        gy8Var4.f11949e = j12;
                        gy8Var4.f11950f = j13;
                        if (z7) {
                            gy8Var4.f11951g = jCurrentTimeMillis;
                            j9 = j12;
                            j10 = j13;
                            gy8Var4.m4330a(j9, j10, hy8Var.f13502d, hy8Var.f13503e, hy8Var.f13505g);
                        } else {
                            j9 = j12;
                            j10 = j13;
                        }
                        gy8Var4 = gy8Var5;
                        j12 = j9;
                        j13 = j10;
                        z3 = z6;
                    }
                }
                i12 += 3;
                z4 = z5;
                i11 = i13;
                z3 = z3;
            }
            z = z3;
            j = 0;
            long[] jArr6 = (long[]) c0950zl.f43517k;
            int i14 = c0950zl.f43516j;
            for (int i15 = 0; i15 < jArr6.length - 2 && i15 < i14; i15 += 3) {
                int i16 = i15 + 2;
                jArr6[i16] = jArr6[i16] & (-1152921504606846977L);
            }
        } else {
            z = z3;
            j = 0;
        }
        if (this.f37187g) {
            this.f37187g = false;
            long j15 = hy8Var.f13502d;
            long j16 = hy8Var.f13503e;
            float[] fArr2 = hy8Var.f13505g;
            ce5 ce5Var = hy8Var.f13499a;
            j2 = 128;
            Object[] objArr3 = ce5Var.f23083c;
            long[] jArr7 = ce5Var.f23081a;
            int length2 = jArr7.length - 2;
            if (length2 >= 0) {
                int i17 = 0;
                int i18 = 8;
                j3 = 255;
                while (true) {
                    long j17 = j15;
                    long j18 = jArr7[i17];
                    int i19 = i18;
                    c0950zl = c0950zl;
                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i20 = 8 - ((~(i17 - length2)) >>> 31);
                        long j19 = j18;
                        int i21 = 0;
                        while (i21 < i20) {
                            if ((j19 & 255) < 128) {
                                gy8 gy8Var6 = (gy8) objArr3[(i17 << 3) + i21];
                                while (gy8Var6 != null) {
                                    hy8Var.m4729a(gy8Var6, j17, j16, fArr2, jCurrentTimeMillis);
                                    gy8Var6 = gy8Var6.f11948d;
                                    i19 = i19;
                                    jArr7 = jArr7;
                                }
                            }
                            long[] jArr8 = jArr7;
                            int i22 = i19;
                            j19 >>= i22;
                            i21++;
                            j17 = j17;
                            i19 = i22;
                            jArr7 = jArr8;
                        }
                        jArr4 = jArr7;
                        i = i19;
                        j15 = j17;
                        if (i20 != i) {
                            break;
                        }
                    } else {
                        jArr4 = jArr7;
                        i = i19;
                        j15 = j17;
                    }
                    if (i17 == length2) {
                        break;
                    }
                    i17++;
                    i18 = i;
                    c0950zl = c0950zl;
                    jArr7 = jArr4;
                }
            } else {
                i = 8;
            }
            if (z) {
                j7 = hy8Var.f13502d;
                j8 = hy8Var.f13503e;
                fArr = hy8Var.f13505g;
                gy8Var3 = hy8Var.f13500b;
                if (gy8Var3 != null) {
                    while (gy8Var3 != null) {
                        te4 te4VarM11355R = C0823w5.m11355R(gy8Var3.f11946b);
                        long jM11038b = we4.m11489a(te4VarM11355R).getRectManager().m11038b(te4VarM11355R);
                        gy8Var3.f11949e = jM11038b;
                        r15 r15Var = te4VarM11355R.f33829O.f40198p;
                        gy8Var3.f11950f = (((long) (r15Var.f19043i + ((int) (jM11038b >> 32)))) << 32) | (((long) (r15Var.f19044j + ((int) (jM11038b & 4294967295L)))) & 4294967295L);
                        hy8Var.m4729a(gy8Var3, j7, j8, fArr, jCurrentTimeMillis);
                        gy8Var3 = gy8Var3.f11948d;
                    }
                }
            }
            if (this.f37188h) {
                i2 = 0;
                this.f37188h = false;
                C0950zl c0950zl2 = c0950zl;
                jArr2 = (long[]) c0950zl2.f43517k;
                int i23 = c0950zl2.f43516j;
                jArr3 = (long[]) c0950zl2.f43518l;
                i7 = 0;
                for (i6 = 0; i6 < jArr2.length - 2 && i7 < jArr3.length - 2 && i6 < i23; i6 += 3) {
                    i8 = i6 + 2;
                    if (jArr2[i8] != 1125899906842623L) {
                        jArr3[i7] = jArr2[i6];
                        jArr3[i7 + 1] = jArr2[i6 + 1];
                        jArr3[i7 + 2] = jArr2[i8];
                        i7 += 3;
                    }
                }
                c0950zl2.f43516j = i7;
                c0950zl2.f43517k = jArr3;
                c0950zl2.f43518l = jArr2;
            } else {
                i2 = 0;
            }
            j4 = hy8Var.f13501c;
            if (j4 <= jCurrentTimeMillis) {
                ce5 ce5Var2 = hy8Var.f13499a;
                objArr = ce5Var2.f23083c;
                jArr = ce5Var2.f23081a;
                length = jArr.length - 2;
                if (length >= 0) {
                    i3 = i2;
                    while (true) {
                        j5 = jArr[i3];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            i4 = 8 - ((~(i3 - length)) >>> 31);
                            j6 = j5;
                            for (i5 = i2; i5 < i4; i5++) {
                                if ((j6 & j3) < j2) {
                                    for (gy8Var2 = (gy8) objArr[(i3 << 3) + i5]; gy8Var2 != null; gy8Var2 = gy8Var2.f11948d) {
                                    }
                                }
                                j6 >>= i;
                            }
                            if (i4 == i) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                gy8Var = hy8Var.f13500b;
                if (gy8Var != null) {
                    while (gy8Var != null) {
                        gy8Var = gy8Var.f11948d;
                    }
                }
                j4 = -1;
                hy8Var.f13501c = -1L;
            }
            if (j4 > j) {
                m11043j();
            }
        }
        i = 8;
        j2 = 128;
        j3 = 255;
        if (z) {
            j7 = hy8Var.f13502d;
            j8 = hy8Var.f13503e;
            fArr = hy8Var.f13505g;
            gy8Var3 = hy8Var.f13500b;
            if (gy8Var3 != null) {
                while (gy8Var3 != null) {
                    te4 te4VarM11355R2 = C0823w5.m11355R(gy8Var3.f11946b);
                    long jM11038b2 = we4.m11489a(te4VarM11355R2).getRectManager().m11038b(te4VarM11355R2);
                    gy8Var3.f11949e = jM11038b2;
                    r15 r15Var2 = te4VarM11355R2.f33829O.f40198p;
                    gy8Var3.f11950f = (((long) (r15Var2.f19043i + ((int) (jM11038b2 >> 32)))) << 32) | (((long) (r15Var2.f19044j + ((int) (jM11038b2 & 4294967295L)))) & 4294967295L);
                    hy8Var.m4729a(gy8Var3, j7, j8, fArr, jCurrentTimeMillis);
                    gy8Var3 = gy8Var3.f11948d;
                }
            }
        }
        if (this.f37188h) {
            i2 = 0;
            this.f37188h = false;
            C0950zl c0950zl3 = c0950zl;
            jArr2 = (long[]) c0950zl3.f43517k;
            int i24 = c0950zl3.f43516j;
            jArr3 = (long[]) c0950zl3.f43518l;
            i7 = 0;
            while (i6 < jArr2.length - 2) {
                i8 = i6 + 2;
                if (jArr2[i8] != 1125899906842623L) {
                    jArr3[i7] = jArr2[i6];
                    jArr3[i7 + 1] = jArr2[i6 + 1];
                    jArr3[i7 + 2] = jArr2[i8];
                    i7 += 3;
                }
            }
            c0950zl3.f43516j = i7;
            c0950zl3.f43517k = jArr3;
            c0950zl3.f43518l = jArr2;
        } else {
            i2 = 0;
        }
        j4 = hy8Var.f13501c;
        if (j4 <= jCurrentTimeMillis) {
            ce5 ce5Var3 = hy8Var.f13499a;
            objArr = ce5Var3.f23083c;
            jArr = ce5Var3.f23081a;
            length = jArr.length - 2;
            if (length >= 0) {
                i3 = i2;
                while (true) {
                    j5 = jArr[i3];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        i4 = 8 - ((~(i3 - length)) >>> 31);
                        j6 = j5;
                        while (i5 < i4) {
                            if ((j6 & j3) < j2) {
                                while (gy8Var2 != null) {
                                }
                            }
                            j6 >>= i;
                        }
                        if (i4 == i) {
                            break;
                            break;
                        } else {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
            gy8Var = hy8Var.f13500b;
            if (gy8Var != null) {
                while (gy8Var != null) {
                    gy8Var = gy8Var.f11948d;
                }
            }
            j4 = -1;
            hy8Var.f13501c = -1L;
        }
        if (j4 > j) {
            m11043j();
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m11038b(te4 te4Var) {
        if (te4Var.f33846o == -4) {
            return 9223372034707292159L;
        }
        long j = ((long[]) this.f37183c.f43517k)[m11039d(te4Var)];
        return (((long) ((int) (j >> 32))) << 32) | (((long) ((int) j)) & 4294967295L);
    }

    /* JADX INFO: renamed from: d */
    public final int m11039d(te4 te4Var) {
        int i = te4Var.f33846o;
        if (i == -4) {
            i = -4;
            break;
        }
        int i2 = te4Var.f33841j;
        C0950zl c0950zl = this.f37183c;
        long[] jArr = (long[]) c0950zl.f43517k;
        if (i < 0 || i >= c0950zl.f43516j - 2 || (((int) jArr[i + 2]) & 33554431) != (i2 & 33554431)) {
            int i3 = i2 & 33554431;
            int i4 = c0950zl.f43516j;
            i = 0;
            while (true) {
                if (i >= i4 - 2) {
                    i = -4;
                    break;
                }
                if ((((int) jArr[i + 2]) & 33554431) == i3) {
                    break;
                }
                i += 3;
            }
        }
        if (i == -4) {
            sy3.m9964a("LayoutNode " + te4Var.f33841j + " not found in RectList");
        }
        te4Var.f33846o = i;
        return i;
    }

    /* JADX INFO: renamed from: e */
    public final void m11040e(te4 te4Var) {
        int i;
        te4Var.f33842k = true;
        C0288hp c0288hp = te4Var.f33828N;
        r15 r15Var = te4Var.f33829O.f40198p;
        int iMo3181Z = r15Var.mo3181Z();
        float fMo3180X = r15Var.mo3180X();
        we5 we5Var = this.f37192l;
        we5Var.f38613a = 0.0f;
        we5Var.f38614b = 0.0f;
        we5Var.f38615c = iMo3181Z;
        we5Var.f38616d = fMo3180X;
        for (im5 im5Var = (im5) c0288hp.f13142e; im5Var != null; im5Var = im5Var.f14789E) {
            te4 te4Var2 = im5Var.f14787C;
            if (im5Var == ((im5) te4Var2.f33828N.f13142e) && !te4Var2.f33842k) {
                long jM11038b = m11038b(te4Var2);
                if (!p04.m8246b(jM11038b, 9223372034707292159L)) {
                    we5Var.m11492c((((long) Float.floatToRawIntBits((int) (jM11038b >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jM11038b & 4294967295L))) & 4294967295L));
                    break;
                }
            }
            zv5 zv5Var = im5Var.f14812b0;
            if (zv5Var != null) {
                float[] fArrM4031b = ((gd3) zv5Var).m4031b();
                if (!m15.m7061v(fArrM4031b)) {
                    l15.m6482c(fArrM4031b, we5Var);
                }
            }
            long j = im5Var.f14798N;
            we5Var.m11492c((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L));
        }
        int i2 = (int) we5Var.f38613a;
        int i3 = (int) we5Var.f38614b;
        int i4 = (int) we5Var.f38615c;
        int i5 = (int) we5Var.f38616d;
        int i6 = te4Var.f33841j;
        int i7 = te4Var.f33846o;
        C0950zl c0950zl = this.f37183c;
        int iM11039d = -4;
        if (i7 != -4) {
            int iM11039d2 = m11039d(te4Var);
            long[] jArr = (long[]) c0950zl.f43517k;
            jArr[iM11039d2] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
            jArr[iM11039d2 + 1] = (((long) i4) << 32) | (((long) i5) & 4294967295L);
            int i8 = iM11039d2 + 2;
            long j2 = jArr[i8];
            jArr[i8] = j2 | (((j2 >> 63) & 1) << 60);
        } else {
            te4 te4VarM10252u = te4Var.m10252u();
            if (te4VarM10252u != null) {
                i = te4VarM10252u.f33841j;
                iM11039d = m11039d(te4VarM10252u);
            } else {
                i = -1;
            }
            te4Var.f33846o = c0950zl.m12997h(i6, i2, i3, i4, i5, i, iM11039d, c0288hp.m4646g(1024), c0288hp.m4646g(16), this.f37184d.f13499a.m7395a(i6));
        }
        te4Var.f33845n = false;
        this.f37186f = true;
        kf5 kf5VarM10203A = te4Var.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i9 = kf5VarM10203A.f17778k;
        for (int i10 = 0; i10 < i9; i10++) {
            te4 te4Var3 = (te4) objArr[i10];
            if (te4Var3.m10214L()) {
                m11040e(te4Var3);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m11041g(te4 te4Var) {
        long j;
        boolean zM10214L = te4Var.m10214L();
        C0288hp c0288hp = te4Var.f33828N;
        if (zM10214L && te4Var.f33845n) {
            te4 te4VarM10252u = te4Var.m10252u();
            if (te4VarM10252u == null) {
                j = 0;
            } else if (te4VarM10252u.f33842k) {
                j = 9223372034707292159L;
            } else {
                if (te4VarM10252u.f33844m) {
                    te4VarM10252u.f33844m = false;
                    te4VarM10252u.f33843l = m11035f(te4VarM10252u);
                }
                j = te4VarM10252u.f33843l;
            }
            im5 im5Var = (im5) c0288hp.f13142e;
            if (p04.m8246b(j, 9223372034707292159L) || m11034c(im5Var)) {
                m11040e(te4Var);
            } else if (te4Var.f33842k) {
                m11040e(te4Var);
                m11036i(te4Var);
            } else {
                long jM8248d = p04.m8248d(j, im5Var.f14798N);
                r15 r15Var = te4Var.f33829O.f40198p;
                int iMo3181Z = r15Var.mo3181Z();
                int iMo3180X = r15Var.mo3180X();
                int i = te4Var.f33846o;
                C0950zl c0950zl = this.f37183c;
                if (i != -4) {
                    int iM11039d = m11039d(te4Var);
                    if (te4VarM10252u != null) {
                        int iM11039d2 = m11039d(te4VarM10252u);
                        long[] jArr = (long[]) c0950zl.f43517k;
                        long j2 = jArr[iM11039d2];
                        int i2 = ((int) (j2 >> 32)) + ((int) (jM8248d >> 32));
                        int i3 = ((int) j2) + ((int) (jM8248d & 4294967295L));
                        long j3 = jArr[iM11039d];
                        int i4 = i2 - ((int) (j3 >> 32));
                        int i5 = i3 - ((int) j3);
                        int i6 = iM11039d + 2;
                        long j4 = jArr[i6];
                        jArr[iM11039d] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
                        jArr[iM11039d + 1] = (((long) (iMo3181Z + i2)) << 32) | (((long) (iMo3180X + i3)) & 4294967295L);
                        jArr[i6] = j4 | (((j4 >> 63) & 1) << 60);
                        if (i4 != 0 || i5 != 0) {
                            c0950zl.m12999m(iM11039d, i4, i5, j4);
                        }
                    } else {
                        int iM11039d3 = m11039d(te4Var);
                        int i7 = (int) (jM8248d >> 32);
                        int i8 = (int) (jM8248d & 4294967295L);
                        long[] jArr2 = (long[]) c0950zl.f43517k;
                        long j5 = jArr2[iM11039d3];
                        jArr2[iM11039d3] = (((long) i7) << 32) | (((long) i8) & 4294967295L);
                        jArr2[iM11039d3 + 1] = (((long) (iMo3181Z + i7)) << 32) | (((long) (iMo3180X + i8)) & 4294967295L);
                        int i9 = iM11039d3 + 2;
                        long j6 = jArr2[i9];
                        jArr2[i9] = (((j6 >> 63) & 1) << 60) | j6;
                        int i10 = i7 - ((int) (j5 >> 32));
                        int i11 = i8 - ((int) j5);
                        if (i10 != 0 || i11 != 0) {
                            c0950zl.m12999m(iM11039d3, i10, i11, j6);
                        }
                    }
                } else {
                    int i12 = te4Var.f33841j;
                    boolean zM4646g = c0288hp.m4646g(1024);
                    boolean zM4646g2 = c0288hp.m4646g(16);
                    boolean zM7395a = this.f37184d.f13499a.m7395a(i12);
                    if (te4VarM10252u != null) {
                        int i13 = te4VarM10252u.f33841j;
                        int iM11039d4 = m11039d(te4VarM10252u);
                        int i14 = (int) (jM8248d >> 32);
                        int i15 = (int) (jM8248d & 4294967295L);
                        int i16 = i12 & 33554431;
                        long[] jArr3 = (long[]) c0950zl.f43517k;
                        if ((((int) jArr3[iM11039d4 + 2]) & 33554431) != (33554431 & i13)) {
                            sy3.m9964a("Inserted child " + i16 + " without valid parent index or parent " + i13 + " not found");
                        }
                        long j7 = jArr3[iM11039d4];
                        int i17 = ((int) (j7 >> 32)) + i14;
                        int i18 = ((int) j7) + i15;
                        te4Var.f33846o = c0950zl.m12997h(i16, i17, i18, i17 + iMo3181Z, i18 + iMo3180X, i13, iM11039d4, zM4646g, zM4646g2, zM7395a);
                    } else {
                        int i19 = (int) (jM8248d >> 32);
                        int i20 = (int) (jM8248d & 4294967295L);
                        te4Var.f33846o = c0950zl.m12997h(i12, i19, i20, i19 + iMo3181Z, i20 + iMo3180X, -1, -4, zM4646g, zM4646g2, zM7395a);
                    }
                }
            }
            te4Var.f33845n = false;
            this.f37186f = true;
            m11043j();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m11042h(te4 te4Var) {
        if (te4Var.f33846o != -4) {
            int iM11039d = m11039d(te4Var);
            long[] jArr = (long[]) this.f37183c.f43517k;
            jArr[iM11039d] = -1;
            jArr[iM11039d + 1] = -1;
            jArr[iM11039d + 2] = 1125899906842623L;
            te4Var.f33846o = -4;
            te4Var.f33845n = true;
            this.f37186f = true;
            this.f37188h = true;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: j */
    public final void m11043j() {
        RunnableC0001a0 runnableC0001a0 = this.f37189i;
        boolean z = runnableC0001a0 != null;
        long j = this.f37184d.f13501c;
        if (j >= 0 || !z) {
            if (this.f37190j == j && z) {
                return;
            }
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f37182b;
            if (runnableC0001a0 != null) {
                viewTreeObserverOnGlobalLayoutListenerC0429lj.removeCallbacks(runnableC0001a0);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j, 16 + jCurrentTimeMillis);
            this.f37190j = jMax;
            RunnableC0001a0 runnableC0001a1 = new RunnableC0001a0(this.f37191k, (byte) 1);
            viewTreeObserverOnGlobalLayoutListenerC0429lj.postDelayed(runnableC0001a1, jMax - jCurrentTimeMillis);
            this.f37189i = runnableC0001a1;
        }
    }
}
