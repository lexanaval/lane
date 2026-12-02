package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class e88 extends AbstractC0930z1 implements bf5, ex2, y83 {

    /* JADX INFO: renamed from: m */
    public final int f7319m;

    /* JADX INFO: renamed from: n */
    public final int f7320n;

    /* JADX INFO: renamed from: o */
    public final v01 f7321o;

    /* JADX INFO: renamed from: p */
    public Object[] f7322p;

    /* JADX INFO: renamed from: q */
    public long f7323q;

    /* JADX INFO: renamed from: r */
    public long f7324r;

    /* JADX INFO: renamed from: s */
    public int f7325s;

    /* JADX INFO: renamed from: t */
    public int f7326t;

    public e88(int i, int i2, v01 v01Var) {
        this.f7319m = i;
        this.f7320n = i2;
        this.f7321o = v01Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c A[Catch: all -> 0x00af, TRY_ENTER, TryCatch #2 {all -> 0x00af, blocks: (B:15:0x002f, B:30:0x0072, B:33:0x007c, B:37:0x008f, B:39:0x0095, B:40:0x0099, B:41:0x009a, B:20:0x0042), top: B:55:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[Catch: all -> 0x00af, TryCatch #2 {all -> 0x00af, blocks: (B:15:0x002f, B:30:0x0072, B:33:0x007c, B:37:0x008f, B:39:0x0095, B:40:0x0099, B:41:0x009a, B:20:0x0042), top: B:55:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:57:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v4, types: [fx2] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v1, types: [z1] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [e88] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [fx2] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2, types: [a2] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [f88] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [f88] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00a8 -> B:44:0x00ab). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:61:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: m */
    public static void m2840m(p000.e88 r8, p000.fx2 r9, p000.nn1 r10) {
        /*
            boolean r0 = r10 instanceof p000.d88
            if (r0 == 0) goto L13
            r0 = r10
            d88 r0 = (p000.d88) r0
            int r1 = r0.f5678r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5678r = r1
            goto L18
        L13:
            d88 r0 = new d88
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f5676p
            int r1 = r0.f5678r
            r2 = 3
            r3 = 2
            if (r1 == 0) goto L56
            r8 = 1
            if (r1 == r8) goto L46
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L34
            p34 r8 = r0.f5675o
            f88 r9 = r0.f5674n
            fx2 r1 = r0.f5673m
            e88 r4 = r0.f5672l
            p000.yy4.m12769w(r10)     // Catch: java.lang.Throwable -> Laf
            goto Lab
        L34:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r8)
            return
        L3a:
            p34 r8 = r0.f5675o
            f88 r9 = r0.f5674n
            fx2 r1 = r0.f5673m
            e88 r4 = r0.f5672l
            p000.yy4.m12769w(r10)     // Catch: java.lang.Throwable -> Laf
            goto L72
        L46:
            f88 r9 = r0.f5674n
            fx2 r8 = r0.f5673m
            e88 r1 = r0.f5672l
            p000.yy4.m12769w(r10)     // Catch: java.lang.Throwable -> L52
            r10 = r8
            r8 = r1
            goto L62
        L52:
            r8 = move-exception
            r4 = r1
            goto Lb4
        L56:
            p000.yy4.m12769w(r10)
            a2 r10 = r8.m12784c()
            f88 r10 = (p000.f88) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L62:
            qo1 r1 = r0.f27540j     // Catch: java.lang.Throwable -> Lb1
            r1.getClass()     // Catch: java.lang.Throwable -> Lb1
            ko3 r4 = p000.ko3.f18367w     // Catch: java.lang.Throwable -> Lb1
            oo1 r1 = r1.mo89O(r4)     // Catch: java.lang.Throwable -> Lb1
            p34 r1 = (p000.p34) r1     // Catch: java.lang.Throwable -> Lb1
        L6f:
            r4 = r8
            r8 = r1
            r1 = r10
        L72:
            java.lang.Object r10 = r4.m2851u(r9)     // Catch: java.lang.Throwable -> Laf
            jl9 r5 = p000.iz1.f15398k     // Catch: java.lang.Throwable -> Laf
            ap1 r6 = p000.ap1.f1423i
            if (r10 != r5) goto L8d
            r0.f5672l = r4     // Catch: java.lang.Throwable -> Laf
            r0.f5673m = r1     // Catch: java.lang.Throwable -> Laf
            r0.f5674n = r9     // Catch: java.lang.Throwable -> Laf
            r0.f5675o = r8     // Catch: java.lang.Throwable -> Laf
            r0.f5678r = r3     // Catch: java.lang.Throwable -> Laf
            java.lang.Object r10 = r4.m2842k(r9, r0)     // Catch: java.lang.Throwable -> Laf
            if (r10 != r6) goto L72
            goto Laa
        L8d:
            if (r8 == 0) goto L9a
            boolean r5 = r8.mo892g()     // Catch: java.lang.Throwable -> Laf
            if (r5 != 0) goto L9a
            java.util.concurrent.CancellationException r8 = r8.mo907w()     // Catch: java.lang.Throwable -> Laf
            throw r8     // Catch: java.lang.Throwable -> Laf
        L9a:
            r0.f5672l = r4     // Catch: java.lang.Throwable -> Laf
            r0.f5673m = r1     // Catch: java.lang.Throwable -> Laf
            r0.f5674n = r9     // Catch: java.lang.Throwable -> Laf
            r0.f5675o = r8     // Catch: java.lang.Throwable -> Laf
            r0.f5678r = r2     // Catch: java.lang.Throwable -> Laf
            java.lang.Object r10 = r1.mo104j(r10, r0)     // Catch: java.lang.Throwable -> Laf
            if (r10 != r6) goto Lab
        Laa:
            return
        Lab:
            r10 = r1
            r1 = r8
            r8 = r4
            goto L6f
        Laf:
            r8 = move-exception
            goto Lb4
        Lb1:
            r10 = move-exception
            r4 = r8
            r8 = r10
        Lb4:
            r4.m12785f(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.e88.m2840m(e88, fx2, nn1):void");
    }

    @Override // p000.ex2
    /* JADX INFO: renamed from: a */
    public final Object mo418a(fx2 fx2Var, nn1 nn1Var) {
        m2840m(this, fx2Var, nn1Var);
        return ap1.f1423i;
    }

    @Override // p000.y83
    /* JADX INFO: renamed from: b */
    public final ex2 mo2841b(qo1 qo1Var, int i, v01 v01Var) {
        return iz1.m5376z(this, qo1Var, i, v01Var);
    }

    @Override // p000.bf5
    /* JADX INFO: renamed from: h */
    public final void mo1153h() throws Throwable {
        e88 e88Var;
        synchronized (this) {
            try {
                e88Var = this;
                try {
                    e88Var.m2852v(m2847q() + ((long) this.f7325s), this.f7324r, m2847q() + ((long) this.f7325s), m2847q() + ((long) this.f7325s) + ((long) this.f7326t));
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                e88Var = this;
            }
        }
    }

    @Override // p000.bf5
    /* JADX INFO: renamed from: i */
    public final boolean mo1154i(Object obj) {
        int i;
        boolean z;
        nn1[] nn1VarArrM2846p = dz0.f6915a;
        synchronized (this) {
            if (m2849s(obj)) {
                nn1VarArrM2846p = m2846p(nn1VarArrM2846p);
                z = true;
            } else {
                z = false;
            }
        }
        for (nn1 nn1Var : nn1VarArrM2846p) {
            if (nn1Var != null) {
                nn1Var.mo913k(dc9.f5870a);
            }
        }
        return z;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) throws Throwable {
        e88 e88Var;
        Throwable th;
        nn1[] nn1VarArrM2846p;
        c88 c88Var;
        if (mo1154i(obj)) {
            return dc9.f5870a;
        }
        t61 t61Var = new t61(1, iz1.m5335C(nn1Var));
        t61Var.m10088v();
        nn1[] nn1VarArrM2846p2 = dz0.f6915a;
        synchronized (this) {
            try {
                if (m2849s(obj)) {
                    try {
                        t61Var.mo913k(dc9.f5870a);
                        nn1VarArrM2846p = m2846p(nn1VarArrM2846p2);
                        c88Var = null;
                        e88Var = this;
                    } catch (Throwable th2) {
                        th = th2;
                        e88Var = this;
                        throw th;
                    }
                } else {
                    try {
                        e88Var = this;
                        try {
                            c88 c88Var2 = new c88(e88Var, m2847q() + ((long) (this.f7325s + this.f7326t)), obj, t61Var);
                            e88Var.m2845o(c88Var2);
                            e88Var.f7326t++;
                            if (e88Var.f7320n == 0) {
                                nn1VarArrM2846p2 = e88Var.m2846p(nn1VarArrM2846p2);
                            }
                            nn1VarArrM2846p = nn1VarArrM2846p2;
                            c88Var = c88Var2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        e88Var = this;
                        th = th4;
                        throw th;
                    }
                }
                if (c88Var != null) {
                    t61Var.m10091y(new i61(c88Var, (byte) 2));
                }
                for (nn1 nn1Var2 : nn1VarArrM2846p) {
                    if (nn1Var2 != null) {
                        nn1Var2.mo913k(dc9.f5870a);
                    }
                }
                Object objM10086t = t61Var.m10086t();
                ap1 ap1Var = ap1.f1423i;
                if (objM10086t != ap1Var) {
                    objM10086t = dc9.f5870a;
                }
                return objM10086t == ap1Var ? objM10086t : dc9.f5870a;
            } catch (Throwable th5) {
                th = th5;
                e88Var = this;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final Object m2842k(f88 f88Var, nn1 nn1Var) {
        t61 t61Var = new t61(1, iz1.m5335C(nn1Var));
        t61Var.m10088v();
        synchronized (this) {
            if (m2850t(f88Var) < 0) {
                f88Var.f8988b = t61Var;
            } else {
                t61Var.mo913k(dc9.f5870a);
            }
        }
        Object objM10086t = t61Var.m10086t();
        return objM10086t == ap1.f1423i ? objM10086t : dc9.f5870a;
    }

    /* JADX INFO: renamed from: l */
    public final void m2843l() {
        if (this.f7320n != 0 || this.f7326t > 1) {
            Object[] objArr = this.f7322p;
            objArr.getClass();
            while (this.f7326t > 0) {
                long jM2847q = m2847q();
                int i = this.f7325s;
                int i2 = this.f7326t;
                if (objArr[((int) ((jM2847q + ((long) (i + i2))) - 1)) & (objArr.length - 1)] != iz1.f15398k) {
                    return;
                }
                this.f7326t = i2 - 1;
                iz1.m5343M(objArr, m2847q() + ((long) (this.f7325s + this.f7326t)), null);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m2844n() {
        AbstractC0003a2[] abstractC0003a2Arr;
        Object[] objArr = this.f7322p;
        objArr.getClass();
        iz1.m5343M(objArr, m2847q(), null);
        this.f7325s--;
        long jM2847q = m2847q() + 1;
        if (this.f7323q < jM2847q) {
            this.f7323q = jM2847q;
        }
        if (this.f7324r < jM2847q) {
            if (this.f42594j != 0 && (abstractC0003a2Arr = this.f42593i) != null) {
                for (AbstractC0003a2 abstractC0003a2 : abstractC0003a2Arr) {
                    if (abstractC0003a2 != null) {
                        f88 f88Var = (f88) abstractC0003a2;
                        long j = f88Var.f8987a;
                        if (0 <= j && j < jM2847q) {
                            f88Var.f8987a = jM2847q;
                        }
                    }
                }
            }
            this.f7324r = jM2847q;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m2845o(Object obj) {
        int i = this.f7325s + this.f7326t;
        Object[] objArrM2848r = this.f7322p;
        if (objArrM2848r == null) {
            objArrM2848r = m2848r(null, 0, 2);
        } else if (i >= objArrM2848r.length) {
            objArrM2848r = m2848r(objArrM2848r, i, objArrM2848r.length << 1);
        }
        iz1.m5343M(objArrM2848r, m2847q() + ((long) i), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [nn1[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX INFO: renamed from: p */
    public final nn1[] m2846p(nn1[] nn1VarArr) {
        AbstractC0003a2[] abstractC0003a2Arr;
        f88 f88Var;
        t61 t61Var;
        int length = nn1VarArr.length;
        if (this.f42594j != 0 && (abstractC0003a2Arr = this.f42593i) != null) {
            int length2 = abstractC0003a2Arr.length;
            int i = 0;
            nn1VarArr = nn1VarArr;
            while (i < length2) {
                AbstractC0003a2 abstractC0003a2 = abstractC0003a2Arr[i];
                if (abstractC0003a2 != null && (t61Var = (f88Var = (f88) abstractC0003a2).f8988b) != null && m2850t(f88Var) >= 0) {
                    int length3 = nn1VarArr.length;
                    nn1VarArr = nn1VarArr;
                    if (length >= length3) {
                        nn1VarArr = Arrays.copyOf((Object[]) nn1VarArr, Math.max(2, nn1VarArr.length << 1));
                    }
                    ((nn1[]) nn1VarArr)[length] = t61Var;
                    f88Var.f8988b = null;
                    length++;
                }
                i++;
                nn1VarArr = nn1VarArr;
            }
        }
        return (nn1[]) nn1VarArr;
    }

    /* JADX INFO: renamed from: q */
    public final long m2847q() {
        return Math.min(this.f7324r, this.f7323q);
    }

    /* JADX INFO: renamed from: r */
    public final Object[] m2848r(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            fr2.m3619r("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i2];
        this.f7322p = objArr2;
        if (objArr != null) {
            long jM2847q = m2847q();
            for (int i3 = 0; i3 < i; i3++) {
                long j = ((long) i3) + jM2847q;
                iz1.m5343M(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX INFO: renamed from: s */
    public final boolean m2849s(Object obj) {
        int i;
        long jM2847q;
        long j;
        int i2 = this.f42594j;
        int i3 = this.f7319m;
        if (i2 != 0) {
            int i4 = this.f7325s;
            int i5 = this.f7320n;
            if (i4 >= i5 && this.f7324r <= this.f7323q) {
                int iOrdinal = this.f7321o.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        m2845o(obj);
                        i = this.f7325s + 1;
                        this.f7325s = i;
                        if (i > i5) {
                            m2844n();
                        }
                        jM2847q = m2847q() + ((long) this.f7325s);
                        j = this.f7323q;
                        if (((int) (jM2847q - j)) > i3) {
                            m2852v(1 + j, this.f7324r, m2847q() + ((long) this.f7325s), m2847q() + ((long) this.f7325s) + ((long) this.f7326t));
                        }
                    } else if (iOrdinal != 2) {
                        fr2.m3615n();
                    }
                }
                return false;
            }
            m2845o(obj);
            i = this.f7325s + 1;
            this.f7325s = i;
            if (i > i5) {
                m2844n();
            }
            jM2847q = m2847q() + ((long) this.f7325s);
            j = this.f7323q;
            if (((int) (jM2847q - j)) > i3) {
                m2852v(1 + j, this.f7324r, m2847q() + ((long) this.f7325s), m2847q() + ((long) this.f7325s) + ((long) this.f7326t));
            }
        } else if (i3 != 0) {
            m2845o(obj);
            int i6 = this.f7325s + 1;
            this.f7325s = i6;
            if (i6 > i3) {
                m2844n();
            }
            this.f7324r = m2847q() + ((long) this.f7325s);
            return true;
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final long m2850t(f88 f88Var) {
        long j = f88Var.f8987a;
        if (j < m2847q() + ((long) this.f7325s) || (this.f7320n <= 0 && j <= m2847q() && this.f7326t != 0)) {
            return j;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: u */
    public final Object m2851u(f88 f88Var) {
        Object obj;
        nn1[] nn1VarArrM2853w = dz0.f6915a;
        synchronized (this) {
            long jM2850t = m2850t(f88Var);
            if (jM2850t < 0) {
                obj = iz1.f15398k;
            } else {
                long j = f88Var.f8987a;
                Object[] objArr = this.f7322p;
                objArr.getClass();
                Object obj2 = objArr[((int) jM2850t) & (objArr.length - 1)];
                if (obj2 instanceof c88) {
                    obj2 = ((c88) obj2).f3904k;
                }
                f88Var.f8987a = jM2850t + 1;
                Object obj3 = obj2;
                nn1VarArrM2853w = m2853w(j);
                obj = obj3;
            }
        }
        for (nn1 nn1Var : nn1VarArrM2853w) {
            if (nn1Var != null) {
                nn1Var.mo913k(dc9.f5870a);
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: v */
    public final void m2852v(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jM2847q = m2847q(); jM2847q < jMin; jM2847q++) {
            Object[] objArr = this.f7322p;
            objArr.getClass();
            iz1.m5343M(objArr, jM2847q, null);
        }
        this.f7323q = j;
        this.f7324r = j2;
        this.f7325s = (int) (j3 - jMin);
        this.f7326t = (int) (j4 - j3);
    }

    /* JADX INFO: renamed from: w */
    public final nn1[] m2853w(long j) {
        int i;
        long j2;
        nn1[] nn1VarArr;
        nn1[] nn1VarArr2;
        AbstractC0003a2[] abstractC0003a2Arr;
        jl9 jl9Var = iz1.f15398k;
        nn1[] nn1VarArr3 = dz0.f6915a;
        if (j <= this.f7324r) {
            long jM2847q = m2847q();
            long j3 = ((long) this.f7325s) + jM2847q;
            int i2 = this.f7320n;
            if (i2 == 0 && this.f7326t > 0) {
                j3++;
            }
            int i3 = 0;
            if (this.f42594j != 0 && (abstractC0003a2Arr = this.f42593i) != null) {
                for (AbstractC0003a2 abstractC0003a2 : abstractC0003a2Arr) {
                    if (abstractC0003a2 != null) {
                        long j4 = ((f88) abstractC0003a2).f8987a;
                        if (0 <= j4 && j4 < j3) {
                            j3 = j4;
                        }
                    }
                }
            }
            if (j3 > this.f7324r) {
                long jM2847q2 = m2847q() + ((long) this.f7325s);
                int i4 = this.f42594j;
                int iMin = this.f7326t;
                if (i4 > 0) {
                    iMin = Math.min(iMin, i2 - ((int) (jM2847q2 - j3)));
                }
                long j5 = ((long) this.f7326t) + jM2847q2;
                if (iMin > 0) {
                    nn1[] nn1VarArr4 = new nn1[iMin];
                    Object[] objArr = this.f7322p;
                    objArr.getClass();
                    long j6 = jM2847q2;
                    while (true) {
                        if (jM2847q2 >= j5) {
                            nn1VarArr2 = nn1VarArr4;
                            i = i2;
                            j2 = j5;
                            break;
                        }
                        nn1VarArr2 = nn1VarArr4;
                        Object obj = objArr[((int) jM2847q2) & (objArr.length - 1)];
                        if (obj != jl9Var) {
                            obj.getClass();
                            c88 c88Var = (c88) obj;
                            i = i2;
                            int i5 = i3 + 1;
                            j2 = j5;
                            nn1VarArr2[i3] = c88Var.f3905l;
                            iz1.m5343M(objArr, jM2847q2, jl9Var);
                            iz1.m5343M(objArr, j6, c88Var.f3904k);
                            j6++;
                            if (i5 >= iMin) {
                                break;
                            }
                            i3 = i5;
                        } else {
                            i = i2;
                            j2 = j5;
                        }
                        jM2847q2++;
                        nn1VarArr4 = nn1VarArr2;
                        i2 = i;
                        j5 = j2;
                    }
                    jM2847q2 = j6;
                    nn1VarArr = nn1VarArr2;
                } else {
                    i = i2;
                    j2 = j5;
                    nn1VarArr = nn1VarArr3;
                }
                long jMax = Math.max(this.f7323q, Math.max(jM2847q, jM2847q2 - ((long) this.f7319m)));
                if (i == 0 && jMax < j2) {
                    Object[] objArr2 = this.f7322p;
                    objArr2.getClass();
                    if (z14.m12812k(objArr2[((int) jMax) & (objArr2.length - 1)], jl9Var)) {
                        jM2847q2++;
                        jMax++;
                    }
                }
                long j7 = jM2847q2;
                m2852v(jMax, this.f42594j == 0 ? j7 : j3, j7, j2);
                m2843l();
                return nn1VarArr.length == 0 ? nn1VarArr : m2846p(nn1VarArr);
            }
        }
        return nn1VarArr3;
    }
}
