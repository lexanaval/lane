package p000;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sd8 {

    /* JADX INFO: renamed from: a */
    public static final a78 f32152a = new a78((byte) 1);

    /* JADX INFO: renamed from: b */
    public static final j05 f32153b = new j05((byte) 17);

    /* JADX INFO: renamed from: c */
    public static final Object f32154c = new Object();

    /* JADX INFO: renamed from: d */
    public static rd8 f32155d;

    /* JADX INFO: renamed from: e */
    public static long f32156e;

    /* JADX INFO: renamed from: f */
    public static final C0844wq f32157f;

    /* JADX INFO: renamed from: g */
    public static final C0950zl f32158g;

    /* JADX INFO: renamed from: h */
    public static List f32159h;

    /* JADX INFO: renamed from: i */
    public static List f32160i;

    /* JADX INFO: renamed from: j */
    public static final wb3 f32161j;

    /* JADX INFO: renamed from: k */
    public static final h90 f32162k;

    static {
        rd8 rd8Var = rd8.f30331m;
        f32155d = rd8Var;
        f32156e = 2L;
        C0844wq c0844wq = new C0844wq();
        c0844wq.f39125d = new long[16];
        c0844wq.f39123b = new int[16];
        int[] iArr = new int[16];
        int i = 0;
        while (i < 16) {
            int i2 = i + 1;
            iArr[i] = i2;
            i = i2;
        }
        c0844wq.f39126e = iArr;
        f32157f = c0844wq;
        C0950zl c0950zl = new C0950zl((byte) 9);
        c0950zl.f43517k = new int[16];
        c0950zl.f43518l = new il9[16];
        f32158g = c0950zl;
        wn2 wn2Var = wn2.f38991i;
        f32159h = wn2Var;
        f32160i = wn2Var;
        long j = f32156e;
        f32156e = 1 + j;
        wb3 wb3Var = new wb3(j, rd8Var, null, new va3((byte) 7));
        f32155d = f32155d.m9254h(wb3Var.f23698b);
        f32161j = wb3Var;
        f32162k = new h90(0);
    }

    /* JADX INFO: renamed from: a */
    public static final rd8 m9754a(rd8 rd8Var, long j, long j2) {
        while (z14.m12821u(j, j2) < 0) {
            rd8Var = rd8Var.m9254h(j);
            j++;
        }
        return rd8Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0088 A[LOOP:1: B:27:0x0051->B:37:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x008b A[EDGE_INSN: B:54:0x008b->B:38:0x008b BREAK  A[LOOP:1: B:27:0x0051->B:37:0x0088], SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final Object m9755b(y73 y73Var) {
        ye5 ye5Var;
        Object objM9774u;
        wb3 wb3Var = f32161j;
        synchronized (f32154c) {
            ye5Var = wb3Var.f4177h;
            if (ye5Var != null) {
                f32162k.addAndGet(1);
            }
            objM9774u = m9774u(wb3Var, y73Var);
        }
        if (ye5Var != null) {
            try {
                List list = f32159h;
                ix7 ix7Var = new ix7(ye5Var);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((m83) list.get(i)).mo5o(ix7Var, wb3Var);
                }
                f32162k.addAndGet(-1);
            } catch (Throwable th) {
                f32162k.addAndGet(-1);
                throw th;
            }
        }
        synchronized (f32154c) {
            m9757d();
            if (ye5Var != null) {
                Object[] objArr = ye5Var.f41744b;
                long[] jArr = ye5Var.f41743a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i2 != length) {
                                break;
                                break;
                            }
                            i2++;
                        } else {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j) < 128) {
                                    m9769p((sg8) objArr[(i2 << 3) + i4]);
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                            if (i2 != length) {
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
        }
        return objM9774u;
    }

    /* JADX INFO: renamed from: c */
    public static final void m9756c() {
        m9755b(f32152a);
    }

    /* JADX INFO: renamed from: d */
    public static final void m9757d() {
        C0950zl c0950zl = f32158g;
        int i = c0950zl.f43516j;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            il9 il9Var = ((il9[]) c0950zl.f43518l)[i2];
            Object obj = il9Var != null ? il9Var.get() : null;
            if (obj != null && m9768o((sg8) obj)) {
                if (i3 != i2) {
                    ((il9[]) c0950zl.f43518l)[i3] = il9Var;
                    int[] iArr = (int[]) c0950zl.f43517k;
                    iArr[i3] = iArr[i2];
                }
                i3++;
            }
            i2++;
        }
        for (int i4 = i3; i4 < i; i4++) {
            ((il9[]) c0950zl.f43518l)[i4] = null;
            ((int[]) c0950zl.f43517k)[i4] = 0;
        }
        if (i3 != i) {
            c0950zl.f43516j = i3;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final nd8 m9758e(nd8 nd8Var, y73 y73Var, boolean z) {
        boolean z2 = nd8Var instanceof cf5;
        if (z2 || nd8Var == null) {
            return new e89(z2 ? (cf5) nd8Var : null, y73Var, null, false, z);
        }
        return new f89(nd8Var, y73Var, false, z);
    }

    /* JADX INFO: renamed from: f */
    public static final ug8 m9759f(ug8 ug8Var) {
        ug8 ug8VarM9771r;
        nd8 nd8VarM9761h = m9761h();
        ug8 ug8VarM9771r2 = m9771r(ug8Var, nd8VarM9761h.mo2857g(), nd8VarM9761h.mo2855d());
        if (ug8VarM9771r2 != null) {
            return ug8VarM9771r2;
        }
        synchronized (f32154c) {
            nd8 nd8VarM9761h2 = m9761h();
            ug8VarM9771r = m9771r(ug8Var, nd8VarM9761h2.mo2857g(), nd8VarM9761h2.mo2855d());
        }
        if (ug8VarM9771r != null) {
            return ug8VarM9771r;
        }
        m9770q();
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public static final ug8 m9760g(ug8 ug8Var, nd8 nd8Var) {
        ug8 ug8VarM9771r;
        ug8 ug8VarM9771r2 = m9771r(ug8Var, nd8Var.mo2857g(), nd8Var.mo2855d());
        if (ug8VarM9771r2 != null) {
            return ug8VarM9771r2;
        }
        synchronized (f32154c) {
            ug8VarM9771r = m9771r(ug8Var, nd8Var.mo2857g(), nd8Var.mo2855d());
        }
        if (ug8VarM9771r != null) {
            return ug8VarM9771r;
        }
        m9770q();
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public static final nd8 m9761h() {
        nd8 nd8Var = (nd8) f32153b.get();
        return nd8Var == null ? f32161j : nd8Var;
    }

    /* JADX INFO: renamed from: i */
    public static final y73 m9762i(y73 y73Var, y73 y73Var2, boolean z) {
        if (!z) {
            y73Var2 = null;
        }
        if (y73Var == null || y73Var2 == null || y73Var == y73Var2) {
            return y73Var == null ? y73Var2 : y73Var;
        }
        return new om3(y73Var, y73Var2, (byte) 2);
    }

    /* JADX INFO: renamed from: j */
    public static final y73 m9763j(y73 y73Var, y73 y73Var2) {
        if (y73Var == null || y73Var2 == null || y73Var == y73Var2) {
            return y73Var == null ? y73Var2 : y73Var;
        }
        return new om3(y73Var, y73Var2, (byte) 3);
    }

    /* JADX INFO: renamed from: k */
    public static final ug8 m9764k(ug8 ug8Var, sg8 sg8Var) {
        long j = f32156e;
        C0844wq c0844wq = f32157f;
        if (c0844wq.f39122a > 0) {
            j = ((long[]) c0844wq.f39125d)[0];
        }
        long j2 = j - 1;
        ug8 ug8Var2 = null;
        ug8 ug8Var3 = null;
        for (ug8 ug8VarMo2374a = sg8Var.mo2374a(); ug8VarMo2374a != null; ug8VarMo2374a = ug8VarMo2374a.f35653b) {
            long j3 = ug8VarMo2374a.f35652a;
            if (j3 != 0) {
                if (j3 != 0 && z14.m12821u(j3, j2) <= 0 && !rd8.f30331m.m9252f(j3)) {
                    if (ug8Var3 != null) {
                        if (z14.m12821u(ug8VarMo2374a.f35652a, ug8Var3.f35652a) >= 0) {
                            ug8Var2 = ug8Var3;
                            break;
                        }
                        break;
                    }
                    ug8Var3 = ug8VarMo2374a;
                }
            }
            ug8Var2 = ug8VarMo2374a;
            break;
        }
        if (ug8Var2 != null) {
            ug8Var2.f35652a = Long.MAX_VALUE;
            return ug8Var2;
        }
        ug8 ug8VarMo2888c = ug8Var.mo2888c(Long.MAX_VALUE);
        ug8VarMo2888c.f35653b = sg8Var.mo2374a();
        sg8Var.mo2375f(ug8VarMo2888c);
        return ug8VarMo2888c;
    }

    /* JADX INFO: renamed from: l */
    public static final void m9765l(nd8 nd8Var, sg8 sg8Var) {
        nd8Var.mo1713t(nd8Var.mo1706h() + 1);
        y73 y73VarMo1707i = nd8Var.mo1707i();
        if (y73VarMo1707i != null) {
            y73VarMo1707i.mo37c(sg8Var);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final HashMap m9766m(long j, cf5 cf5Var, rd8 rd8Var) {
        long[] jArr;
        rd8 rd8Var2;
        long[] jArr2;
        int i;
        int i2;
        ug8 ug8VarM9771r;
        ye5 ye5VarMo1717x = cf5Var.mo1717x();
        if (ye5VarMo1717x != null) {
            long jMo2857g = cf5Var.mo2857g();
            rd8 rd8VarM9253g = cf5Var.mo2855d().m9254h(jMo2857g).m9253g(cf5Var.f4179j);
            Object[] objArr = ye5VarMo1717x.f41744b;
            long[] jArr3 = ye5VarMo1717x.f41743a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i3 = 0;
                HashMap map = null;
                while (true) {
                    long j2 = jArr3[i3];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8;
                        int i5 = 8 - ((~(i3 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j2 & 255) < 128) {
                                sg8 sg8Var = (sg8) objArr[(i3 << 3) + i6];
                                ug8 ug8VarMo2374a = sg8Var.mo2374a();
                                jArr2 = jArr3;
                                i = i4;
                                i2 = i6;
                                ug8 ug8VarM9771r2 = m9771r(ug8VarMo2374a, j, rd8Var);
                                if (ug8VarM9771r2 != null && (ug8VarM9771r = m9771r(ug8VarMo2374a, jMo2857g, rd8VarM9253g)) != null && !ug8VarM9771r2.equals(ug8VarM9771r)) {
                                    ug8 ug8VarM9771r3 = m9771r(ug8VarMo2374a, jMo2857g, cf5Var.mo2855d());
                                    if (ug8VarM9771r3 == null) {
                                        m9770q();
                                        throw null;
                                    }
                                    ug8 ug8VarMo4299c = sg8Var.mo4299c(ug8VarM9771r, ug8VarM9771r2, ug8VarM9771r3);
                                    if (ug8VarMo4299c == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(ug8VarM9771r2, ug8VarMo4299c);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                i = i4;
                                i2 = i6;
                            }
                            j2 >>= i;
                            i6 = i2 + 1;
                            i4 = i;
                            jArr3 = jArr2;
                            rd8VarM9253g = rd8VarM9253g;
                        }
                        jArr = jArr3;
                        rd8Var2 = rd8VarM9253g;
                        if (i5 != i4) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        rd8Var2 = rd8VarM9253g;
                    }
                    if (i3 == length) {
                        return map;
                    }
                    i3++;
                    jArr3 = jArr;
                    rd8VarM9253g = rd8Var2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static final ug8 m9767n(ug8 ug8Var, tg8 tg8Var, nd8 nd8Var, ug8 ug8Var2) {
        ug8 ug8VarM9764k;
        if (nd8Var.mo2856f()) {
            nd8Var.mo1711n(tg8Var);
        }
        long jMo2857g = nd8Var.mo2857g();
        if (ug8Var2.f35652a == jMo2857g) {
            return ug8Var2;
        }
        synchronized (f32154c) {
            ug8VarM9764k = m9764k(ug8Var, tg8Var);
        }
        ug8VarM9764k.f35652a = jMo2857g;
        nd8Var.mo1711n(tg8Var);
        return ug8VarM9764k;
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m9768o(sg8 sg8Var) {
        ug8 ug8Var;
        long j = f32156e;
        C0844wq c0844wq = f32157f;
        if (c0844wq.f39122a > 0) {
            j = ((long[]) c0844wq.f39125d)[0];
        }
        ug8 ug8Var2 = null;
        ug8 ug8VarMo2374a = null;
        int i = 0;
        for (ug8 ug8VarMo2374a2 = sg8Var.mo2374a(); ug8VarMo2374a2 != null; ug8VarMo2374a2 = ug8VarMo2374a2.f35653b) {
            long j2 = ug8VarMo2374a2.f35652a;
            if (j2 != 0) {
                if (z14.m12821u(j2, j) >= 0) {
                    i++;
                } else if (ug8Var2 == null) {
                    i++;
                    ug8Var2 = ug8VarMo2374a2;
                } else {
                    if (z14.m12821u(ug8VarMo2374a2.f35652a, ug8Var2.f35652a) < 0) {
                        ug8Var = ug8Var2;
                        ug8Var2 = ug8VarMo2374a2;
                    } else {
                        ug8Var = ug8VarMo2374a2;
                    }
                    if (ug8VarMo2374a == null) {
                        ug8VarMo2374a = sg8Var.mo2374a();
                        ug8 ug8Var3 = ug8VarMo2374a;
                        while (true) {
                            if (ug8VarMo2374a == null) {
                                ug8VarMo2374a = ug8Var3;
                                break;
                            }
                            if (z14.m12821u(ug8VarMo2374a.f35652a, j) >= 0) {
                                break;
                            }
                            if (z14.m12821u(ug8Var3.f35652a, ug8VarMo2374a.f35652a) < 0) {
                                ug8Var3 = ug8VarMo2374a;
                            }
                            ug8VarMo2374a = ug8VarMo2374a.f35653b;
                        }
                    }
                    ug8Var2.f35652a = 0L;
                    ug8Var2.mo2575a(ug8VarMo2374a);
                    ug8Var2 = ug8Var;
                }
            }
        }
        return i > 1;
    }

    /* JADX INFO: renamed from: p */
    public static final void m9769p(sg8 sg8Var) {
        if (m9768o(sg8Var)) {
            C0950zl c0950zl = f32158g;
            int i = c0950zl.f43516j;
            int iIdentityHashCode = System.identityHashCode(sg8Var);
            int i2 = -1;
            if (i > 0) {
                int i3 = c0950zl.f43516j - 1;
                int i4 = 0;
                while (true) {
                    if (i4 <= i3) {
                        int i5 = (i4 + i3) >>> 1;
                        int i6 = ((int[]) c0950zl.f43517k)[i5];
                        if (i6 >= iIdentityHashCode) {
                            if (i6 <= iIdentityHashCode) {
                                il9 il9Var = ((il9[]) c0950zl.f43518l)[i5];
                                if (sg8Var == (il9Var != null ? il9Var.get() : null)) {
                                    i2 = i5;
                                    break;
                                }
                                int i7 = i5 - 1;
                                while (true) {
                                    if (-1 >= i7 || ((int[]) c0950zl.f43517k)[i7] != iIdentityHashCode) {
                                        i5++;
                                        int i8 = c0950zl.f43516j;
                                        while (true) {
                                            if (i5 >= i8) {
                                                i2 = -(c0950zl.f43516j + 1);
                                                break;
                                            }
                                            if (((int[]) c0950zl.f43517k)[i5] != iIdentityHashCode) {
                                                i2 = -(i5 + 1);
                                                break;
                                            }
                                            il9 il9Var2 = ((il9[]) c0950zl.f43518l)[i5];
                                            if ((il9Var2 != null ? il9Var2.get() : null) == sg8Var) {
                                                i2 = i5;
                                                break;
                                            }
                                            i5++;
                                        }
                                    } else {
                                        il9 il9Var3 = ((il9[]) c0950zl.f43518l)[i7];
                                        if ((il9Var3 != null ? il9Var3.get() : null) == sg8Var) {
                                            i2 = i7;
                                            break;
                                        }
                                        i7--;
                                    }
                                }
                            } else {
                                i3 = i5 - 1;
                            }
                        } else {
                            i4 = i5 + 1;
                        }
                    } else {
                        i2 = -(i4 + 1);
                        break;
                    }
                }
                if (i2 >= 0) {
                    return;
                }
            }
            int i9 = -(i2 + 1);
            il9[] il9VarArr = (il9[]) c0950zl.f43518l;
            int length = il9VarArr.length;
            if (i == length) {
                int i10 = length << 1;
                il9[] il9VarArr2 = new il9[i10];
                int[] iArr = new int[i10];
                int i11 = i9 + 1;
                System.arraycopy(il9VarArr, i9, il9VarArr2, i11, i - i9);
                System.arraycopy((il9[]) c0950zl.f43518l, 0, il9VarArr2, 0, i9);
                r00.m9107q(i11, i9, i, (int[]) c0950zl.f43517k, iArr);
                r00.m9117v(0, i9, 6, (int[]) c0950zl.f43517k, iArr);
                c0950zl.f43518l = il9VarArr2;
                c0950zl.f43517k = iArr;
            } else {
                int i12 = i9 + 1;
                System.arraycopy(il9VarArr, i9, il9VarArr, i12, i - i9);
                int[] iArr2 = (int[]) c0950zl.f43517k;
                r00.m9107q(i12, i9, i, iArr2, iArr2);
            }
            ((il9[]) c0950zl.f43518l)[i9] = new il9(sg8Var);
            ((int[]) c0950zl.f43517k)[i9] = iIdentityHashCode;
            c0950zl.f43516j++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m9770q() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* JADX INFO: renamed from: r */
    public static final ug8 m9771r(ug8 ug8Var, long j, rd8 rd8Var) {
        ug8 ug8Var2 = null;
        while (ug8Var != null) {
            long j2 = ug8Var.f35652a;
            if (j2 != 0 && z14.m12821u(j2, j) <= 0 && !rd8Var.m9252f(j2) && (ug8Var2 == null || z14.m12821u(ug8Var2.f35652a, ug8Var.f35652a) < 0)) {
                ug8Var2 = ug8Var;
            }
            ug8Var = ug8Var.f35653b;
        }
        if (ug8Var2 != null) {
            return ug8Var2;
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static final ug8 m9772s(ug8 ug8Var, sg8 sg8Var) {
        ug8 ug8VarM9771r;
        nd8 nd8VarM9761h = m9761h();
        y73 y73VarMo1705e = nd8VarM9761h.mo1705e();
        if (y73VarMo1705e != null) {
            y73VarMo1705e.mo37c(sg8Var);
        }
        ug8 ug8VarM9771r2 = m9771r(ug8Var, nd8VarM9761h.mo2857g(), nd8VarM9761h.mo2855d());
        if (ug8VarM9771r2 != null) {
            return ug8VarM9771r2;
        }
        synchronized (f32154c) {
            nd8 nd8VarM9761h2 = m9761h();
            ug8 ug8VarMo2374a = sg8Var.mo2374a();
            ug8VarMo2374a.getClass();
            ug8VarM9771r = m9771r(ug8VarMo2374a, nd8VarM9761h2.mo2857g(), nd8VarM9761h2.mo2855d());
            if (ug8VarM9771r == null) {
                m9770q();
                throw null;
            }
        }
        return ug8VarM9771r;
    }

    /* JADX INFO: renamed from: t */
    public static final void m9773t(int i) {
        C0844wq c0844wq = f32157f;
        int i2 = ((int[]) c0844wq.f39126e)[i];
        c0844wq.m11672d(i2, c0844wq.f39122a - 1);
        c0844wq.f39122a--;
        long[] jArr = (long[]) c0844wq.f39125d;
        long j = jArr[i2];
        int i3 = i2;
        while (i3 > 0) {
            int i4 = ((i3 + 1) >> 1) - 1;
            if (z14.m12821u(jArr[i4], j) <= 0) {
                break;
            }
            c0844wq.m11672d(i4, i3);
            i3 = i4;
        }
        long[] jArr2 = (long[]) c0844wq.f39125d;
        int i5 = c0844wq.f39122a >> 1;
        while (i2 < i5) {
            int i6 = (i2 + 1) << 1;
            int i7 = i6 - 1;
            if (i6 < c0844wq.f39122a && z14.m12821u(jArr2[i6], jArr2[i7]) < 0) {
                if (z14.m12821u(jArr2[i6], jArr2[i2]) >= 0) {
                    break;
                }
                c0844wq.m11672d(i6, i2);
                i2 = i6;
            } else {
                if (z14.m12821u(jArr2[i7], jArr2[i2]) >= 0) {
                    break;
                }
                c0844wq.m11672d(i7, i2);
                i2 = i7;
            }
        }
        ((int[]) c0844wq.f39126e)[i] = c0844wq.f39124c;
        c0844wq.f39124c = i;
    }

    /* JADX INFO: renamed from: u */
    public static final Object m9774u(wb3 wb3Var, y73 y73Var) {
        long j = wb3Var.f23698b;
        Object objMo37c = y73Var.mo37c(f32155d.m9251c(j));
        long j2 = f32156e;
        f32156e = 1 + j2;
        rd8 rd8VarM9251c = f32155d.m9251c(j);
        f32155d = rd8VarM9251c;
        wb3Var.f23698b = j2;
        wb3Var.f23697a = rd8VarM9251c;
        wb3Var.f4176g = 0;
        wb3Var.f4177h = null;
        wb3Var.m7470o();
        f32155d = f32155d.m9254h(j2);
        return objMo37c;
    }

    /* JADX INFO: renamed from: v */
    public static final void m9775v(nd8 nd8Var) {
        Long lValueOf;
        if (f32155d.m9252f(nd8Var.mo2857g())) {
            return;
        }
        long jMo2857g = nd8Var.mo2857g();
        boolean z = nd8Var.f23699c;
        cf5 cf5Var = nd8Var instanceof cf5 ? (cf5) nd8Var : null;
        Object objValueOf = cf5Var != null ? Boolean.valueOf(cf5Var.f4182m) : "read-only";
        synchronized (f32154c) {
            C0844wq c0844wq = f32157f;
            lValueOf = Long.valueOf(c0844wq.f39122a > 0 ? ((long[]) c0844wq.f39125d)[0] : -1L);
        }
        throw new IllegalStateException(("Snapshot is not open: snapshotId=" + jMo2857g + ", disposed=" + z + ", applied=" + objValueOf + ", lowestPin=" + lValueOf).toString());
    }

    /* JADX INFO: renamed from: w */
    public static final ug8 m9776w(ug8 ug8Var, sg8 sg8Var, nd8 nd8Var) {
        ug8 ug8VarM9771r;
        ug8 ug8VarM9771r2;
        if (nd8Var.mo2856f()) {
            nd8Var.mo1711n(sg8Var);
        }
        long jMo2857g = nd8Var.mo2857g();
        ug8 ug8VarM9771r3 = m9771r(ug8Var, jMo2857g, nd8Var.mo2855d());
        if (ug8VarM9771r3 == null) {
            synchronized (f32154c) {
                nd8 nd8VarM9761h = m9761h();
                ug8 ug8VarMo2374a = sg8Var.mo2374a();
                ug8VarMo2374a.getClass();
                ug8VarM9771r2 = m9771r(ug8VarMo2374a, nd8VarM9761h.mo2857g(), nd8VarM9761h.mo2855d());
                if (ug8VarM9771r2 == null) {
                    m9770q();
                    throw null;
                }
            }
            ug8VarM9771r3 = ug8VarM9771r2;
        }
        if (ug8VarM9771r3.f35652a == nd8Var.mo2857g()) {
            return ug8VarM9771r3;
        }
        synchronized (f32154c) {
            ug8VarM9771r = m9771r(sg8Var.mo2374a(), jMo2857g, nd8Var.mo2855d());
            if (ug8VarM9771r == null) {
                m9770q();
                throw null;
            }
            if (ug8VarM9771r.f35652a != jMo2857g) {
                ug8 ug8VarM9764k = m9764k(ug8VarM9771r, sg8Var);
                ug8VarM9764k.mo2575a(ug8VarM9771r);
                ug8VarM9764k.f35652a = nd8Var.mo2857g();
                ug8VarM9771r = ug8VarM9764k;
            }
        }
        nd8Var.mo1711n(sg8Var);
        return ug8VarM9771r;
    }
}
