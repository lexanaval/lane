package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p42 extends ug8 {

    /* JADX INFO: renamed from: h */
    public static final Object f26796h = new Object();

    /* JADX INFO: renamed from: c */
    public long f26797c;

    /* JADX INFO: renamed from: d */
    public int f26798d;

    /* JADX INFO: renamed from: e */
    public le5 f26799e;

    /* JADX INFO: renamed from: f */
    public Object f26800f;

    /* JADX INFO: renamed from: g */
    public int f26801g;

    public p42(long j) {
        super(j);
        le5 le5Var = ap5.f1442a;
        le5Var.getClass();
        this.f26799e = le5Var;
        this.f26800f = f26796h;
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: a */
    public final void mo2575a(ug8 ug8Var) {
        ug8Var.getClass();
        p42 p42Var = (p42) ug8Var;
        this.f26799e = p42Var.f26799e;
        this.f26800f = p42Var.f26800f;
        this.f26801g = p42Var.f26801g;
    }

    @Override // p000.ug8
    /* JADX INFO: renamed from: c */
    public final ug8 mo2888c(long j) {
        return new p42(j);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m8314d(q42 q42Var, nd8 nd8Var) {
        boolean z;
        boolean z2;
        Object obj = sd8.f32154c;
        synchronized (obj) {
            z = true;
            z2 = (this.f26797c == nd8Var.mo2857g() && this.f26798d == nd8Var.mo1706h()) ? false : true;
        }
        if (this.f26800f == f26796h || (z2 && this.f26801g != m8315e(q42Var, nd8Var))) {
            z = false;
        }
        if (!z || !z2) {
            return z;
        }
        synchronized (obj) {
            this.f26797c = nd8Var.mo2857g();
            this.f26798d = nd8Var.mo1706h();
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d6 A[PHI: r11
  0x00d6: PHI (r11v1 int) = (r11v0 int), (r11v2 int) binds: [B:30:0x00a9, B:38:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9 A[Catch: all -> 0x014f, LOOP:3: B:29:0x009c->B:42:0x00d9, LOOP_END, TryCatch #1 {all -> 0x014f, blocks: (B:12:0x0025, B:15:0x0032, B:17:0x0041, B:19:0x004f, B:21:0x0059, B:24:0x0076, B:26:0x007a, B:29:0x009c, B:31:0x00ab, B:33:0x00b5, B:35:0x00bb, B:36:0x00cb, B:45:0x00f3, B:42:0x00d9, B:44:0x00e3), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x00f3 A[EDGE_INSN: B:82:0x00f3->B:45:0x00f3 BREAK  A[LOOP:3: B:29:0x009c->B:42:0x00d9], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [p42] */
    /* JADX WARN: Type inference failed for: r13v5, types: [ug8] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object, ug8] */
    /* JADX WARN: Type inference failed for: r18v3, types: [int] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [int] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    /* JADX INFO: renamed from: e */
    public final int m8315e(q42 q42Var, nd8 nd8Var) {
        le5 le5Var;
        int iIdentityHashCode;
        long[] jArr;
        int i;
        Object[] objArr;
        long[] jArr2;
        ?? r25;
        Object[] objArr2;
        long j;
        long j2;
        int i2;
        ?? r26;
        ?? M9760g;
        synchronized (sd8.f32154c) {
            le5Var = this.f26799e;
        }
        int i3 = 7;
        if (le5Var.f19643e == 0) {
            return 7;
        }
        kf5 kf5VarM270a = ae8.m270a();
        Object[] objArr3 = kf5VarM270a.f17776i;
        int i4 = kf5VarM270a.f17778k;
        boolean z = false;
        for (int i5 = 0; i5 < i4; i5++) {
            ((j93) objArr3[i5]).m5537b();
        }
        try {
            Object[] objArr4 = le5Var.f19640b;
            int[] iArr = le5Var.f19641c;
            long[] jArr3 = le5Var.f19639a;
            int length = jArr3.length - 2;
            if (length < 0) {
                iIdentityHashCode = i3;
                break;
            }
            iIdentityHashCode = 7;
            int i6 = 0;
            while (true) {
                long j3 = jArr3[i6];
                long j4 = -9187201950435737472L;
                if ((((~j3) << i3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8;
                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                    i = i3;
                    ?? r3 = z;
                    while (r3 < i8) {
                        if ((j3 & 255) < 128) {
                            ?? r18 = (i6 << 3) + r3;
                            j2 = j4;
                            sg8 sg8Var = (sg8) objArr4[r18];
                            int i9 = i7;
                            if (iArr[r18] != 1) {
                                jArr2 = jArr3;
                                r25 = r3;
                                objArr2 = objArr4;
                                j = j3;
                            } else {
                                if (sg8Var instanceof q42) {
                                    q42 q42Var2 = (q42) sg8Var;
                                    M9760g = q42Var2.m8641h((p42) sd8.m9760g(q42Var2.f28330l, nd8Var), nd8Var, z, q42Var2.f28328j);
                                    le5 le5Var2 = M9760g.f26799e;
                                    Object[] objArr5 = le5Var2.f19640b;
                                    long[] jArr4 = le5Var2.f19639a;
                                    int length2 = jArr4.length - 2;
                                    jArr2 = jArr3;
                                    r26 = r3;
                                    objArr2 = objArr4;
                                    if (length2 >= 0) {
                                        int i10 = 0;
                                        while (true) {
                                            long j5 = jArr4[i10];
                                            j = j3;
                                            int iIdentityHashCode2 = iIdentityHashCode;
                                            if ((((~j5) << i) & j5 & j2) != j2) {
                                                int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                for (int i12 = 0; i12 < i11; i12++) {
                                                    if ((j5 & 255) < 128) {
                                                        iIdentityHashCode2 = (iIdentityHashCode2 * 31) + System.identityHashCode((sg8) objArr5[(i10 << 3) + i12]);
                                                    }
                                                    j5 >>= i9;
                                                }
                                                if (i11 != i9) {
                                                    iIdentityHashCode = iIdentityHashCode2;
                                                    break;
                                                }
                                                iIdentityHashCode = iIdentityHashCode2;
                                                if (i10 != length2) {
                                                    break;
                                                }
                                                i10++;
                                                j3 = j;
                                                i9 = 8;
                                            } else {
                                                iIdentityHashCode = iIdentityHashCode2;
                                                if (i10 != length2) {
                                                    break;
                                                    break;
                                                }
                                                i10++;
                                                j3 = j;
                                                i9 = 8;
                                            }
                                        }
                                    } else {
                                        j = j3;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    r26 = r3;
                                    objArr2 = objArr4;
                                    j = j3;
                                    M9760g = sd8.m9760g(sg8Var.mo2374a(), nd8Var);
                                }
                                iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(M9760g)) * 31) + Long.hashCode(M9760g.f35652a);
                                r25 = r26;
                            }
                            i2 = 8;
                        } else {
                            jArr2 = jArr3;
                            r25 = r3;
                            objArr2 = objArr4;
                            j = j3;
                            j2 = j4;
                            i2 = i7;
                        }
                        j3 = j >> i2;
                        i7 = i2;
                        j4 = j2;
                        objArr4 = objArr2;
                        z = false;
                        r3 = r25 + 1;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    objArr = objArr4;
                    if (i8 != i7) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                    i = i3;
                    objArr = objArr4;
                }
                if (i6 == length) {
                    i3 = iIdentityHashCode;
                    iIdentityHashCode = i3;
                    break;
                }
                i6++;
                i3 = i;
                jArr3 = jArr;
                objArr4 = objArr;
                z = false;
            }
            Object[] objArr6 = kf5VarM270a.f17776i;
            int i13 = kf5VarM270a.f17778k;
            for (int i14 = 0; i14 < i13; i14++) {
                ((j93) objArr6[i14]).m5536a();
            }
            return iIdentityHashCode;
        } catch (Throwable th) {
            Object[] objArr7 = kf5VarM270a.f17776i;
            int i15 = kf5VarM270a.f17778k;
            for (int i16 = 0; i16 < i15; i16++) {
                ((j93) objArr7[i16]).m5536a();
            }
            throw th;
        }
    }
}
