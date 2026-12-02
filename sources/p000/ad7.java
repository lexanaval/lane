package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ad7 {

    /* JADX INFO: renamed from: A */
    public t07 f574A;

    /* JADX INFO: renamed from: B */
    public xf8 f575B;

    /* JADX INFO: renamed from: C */
    public final xf5 f576C;

    /* JADX INFO: renamed from: D */
    public final ArrayList f577D;

    /* JADX INFO: renamed from: a */
    public final zo1 f578a;

    /* JADX INFO: renamed from: b */
    public final se7 f579b;

    /* JADX INFO: renamed from: c */
    public final C0056bf f580c;

    /* JADX INFO: renamed from: d */
    public final j05 f581d;

    /* JADX INFO: renamed from: e */
    public final w73 f582e;

    /* JADX INFO: renamed from: f */
    public final m83 f583f;

    /* JADX INFO: renamed from: g */
    public final w73 f584g;

    /* JADX INFO: renamed from: h */
    public final n83 f585h;

    /* JADX INFO: renamed from: i */
    public final mg8 f586i;

    /* JADX INFO: renamed from: j */
    public final se7 f587j;

    /* JADX INFO: renamed from: k */
    public final mg8 f588k;

    /* JADX INFO: renamed from: l */
    public boolean f589l;

    /* JADX INFO: renamed from: m */
    public boolean f590m;

    /* JADX INFO: renamed from: n */
    public boolean f591n;

    /* JADX INFO: renamed from: o */
    public boolean f592o;

    /* JADX INFO: renamed from: p */
    public boolean f593p;

    /* JADX INFO: renamed from: q */
    public t07 f594q;

    /* JADX INFO: renamed from: r */
    public C0066bp f595r;

    /* JADX INFO: renamed from: s */
    public long f596s;

    /* JADX INFO: renamed from: t */
    public long f597t;

    /* JADX INFO: renamed from: u */
    public long f598u;

    /* JADX INFO: renamed from: v */
    public long f599v;

    /* JADX INFO: renamed from: w */
    public long f600w;

    /* JADX INFO: renamed from: x */
    public nc7 f601x;

    /* JADX INFO: renamed from: y */
    public nc7 f602y;

    /* JADX INFO: renamed from: z */
    public nc7 f603z;

    public ad7(zo1 zo1Var, se7 se7Var, C0056bf c0056bf, vi3 vi3Var, f84 f84Var, C0056bf c0056bf2) {
        j05 j05Var = uc7.f35428b;
        C0271h8 c0271h8 = new C0271h8(2, null, (byte) 9);
        j05Var.getClass();
        this.f578a = zo1Var;
        this.f579b = se7Var;
        this.f580c = c0056bf;
        this.f581d = j05Var;
        this.f582e = vi3Var;
        this.f583f = c0271h8;
        this.f584g = f84Var;
        this.f585h = c0056bf2;
        mg8 mg8VarM51e = a25.m51e(null);
        this.f586i = mg8VarM51e;
        this.f587j = ni0.m7572t(mg8VarM51e);
        this.f588k = a25.m51e(null);
        this.f596s = -1L;
        this.f598u = -1L;
        this.f599v = -1L;
        this.f576C = new xf5();
        this.f577D = new ArrayList();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m249c(ad7 ad7Var, t07 t07Var, pc7 pc7Var) {
        if (!ad7Var.f590m || t07Var == null || z14.m12812k(ad7Var.f574A, t07Var) || !z14.m12812k(ad7Var.f579b.f32186i.getValue(), t07Var) || !z14.m12812k(pc7Var.f27121d, t07Var.f33186c) || !z14.m12812k(pc7Var.f27122e, t07Var.f33184a)) {
            return false;
        }
        Long l = pc7Var.f27123f;
        return l != null && l.longValue() == t07Var.f33185b;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m250a(t07 t07Var) {
        return this.f590m && !z14.m12812k(this.f574A, t07Var) && z14.m12812k(this.f594q, t07Var) && z14.m12812k(this.f579b.f32186i.getValue(), t07Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m251b() {
        Object next;
        t07 t07Var = this.f594q;
        jc7 jc7Var = (jc7) ((se7) this.f581d.f15463k).f32186i.getValue();
        w73 w73Var = this.f582e;
        if (t07Var != null && m250a(t07Var)) {
            boolean z = jc7Var.f16021h;
            long j = jc7Var.f16017d;
            if (z && z14.m12812k(jc7Var.f16022i, t07Var) && j > Math.max(this.f600w, jc7Var.f16018e)) {
                this.f600w = j;
                w73Var.mo240b();
            }
        }
        Iterator it = jc7Var.f16024k.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!m249c(this, t07Var, (pc7) next));
        this.f586i.m7180l(next);
        pc7 pc7Var = jc7Var.f16025l;
        if (pc7Var != null) {
            long j2 = pc7Var.f27118a;
            if (j2 == this.f599v || !m249c(this, t07Var, pc7Var)) {
                return;
            }
            this.f599v = j2;
            this.f588k.m7181m(null, pc7Var);
            w73Var.mo240b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0152  */
    /* JADX INFO: renamed from: d */
    public final void m252d() {
        t07 t07Var;
        jc7 jc7Var;
        long j;
        nc7 nc7Var;
        int i;
        xf8 xf8Var;
        long j2;
        Object obj;
        List list;
        pc7 pc7Var;
        String str;
        Object obj2;
        pc7 pc7Var2;
        pc7 pc7VarM5392a;
        j05 j05Var = this.f581d;
        se7 se7Var = (se7) j05Var.f15463k;
        if (this.f590m) {
            t07 t07Var2 = (t07) this.f579b.f32186i.getValue();
            jc7 jc7Var2 = (jc7) se7Var.f32186i.getValue();
            boolean z = true;
            boolean z2 = (this.f593p && z14.m12812k(this.f594q, t07Var2)) ? false : true;
            C0066bp c0066bp = this.f595r;
            C0066bp c0066bp2 = jc7Var2.f16014a;
            long j3 = jc7Var2.f16016c;
            boolean z3 = c0066bp != c0066bp2;
            boolean z4 = this.f596s != j3;
            if (z2) {
                this.f594q = t07Var2;
                this.f574A = null;
                this.f603z = null;
                this.f593p = true;
                this.f597t++;
                xf8 xf8Var2 = this.f575B;
                if (xf8Var2 != null) {
                    xf8Var2.mo895i(null);
                }
                this.f601x = null;
                this.f602y = null;
                this.f586i.m7180l(null);
                this.f588k.m7180l(null);
                String str2 = (String) this.f584g.mo240b();
                if (str2 == null || t07Var2 == null || nl8.m7654p0(str2)) {
                    str2 = null;
                }
                mg8 mg8Var = (mg8) j05Var.f15462j;
                while (true) {
                    Object value = mg8Var.getValue();
                    jc7 jc7Var3 = jc7Var2;
                    jc7 jc7VarM5560a = (jc7) value;
                    boolean z5 = jc7VarM5560a.f16021h;
                    t07 t07Var3 = jc7VarM5560a.f16022i;
                    if (z5 && z14.m12812k(t07Var3, t07Var2) && z14.m12812k(jc7VarM5560a.f16023j, str2)) {
                        t07Var = t07Var2;
                        str = str2;
                        j = j3;
                        obj2 = value;
                        jc7Var = jc7Var3;
                    } else {
                        boolean z6 = (z5 || t07Var2 == null || str2 == null) ? false : z;
                        List listM12034N0 = jc7VarM5560a.f16026m;
                        List listM12034N1 = jc7VarM5560a.f16027n;
                        if (z6) {
                            List<pc7> list2 = jc7VarM5560a.f16024k;
                            ArrayList arrayList = new ArrayList();
                            for (pc7 pc7Var3 : list2) {
                                long j4 = j3;
                                oc7 oc7Var = pc7Var3.f27120c;
                                Object obj3 = value;
                                if (!oc7Var.f25221b.equals(str2) || listM12034N0.contains(oc7Var.m7983a())) {
                                    pc7VarM5392a = null;
                                } else {
                                    pc7VarM5392a = j05.m5392a(t07Var2, pc7Var3);
                                    listM12034N0 = xb1.m12034N0(128, xb1.m12074y0(listM12034N0, oc7Var.m7983a()));
                                }
                                if (pc7VarM5392a != null) {
                                    arrayList.add(pc7VarM5392a);
                                }
                                value = obj3;
                                j3 = j4;
                            }
                            j2 = j3;
                            obj = value;
                            list = arrayList;
                        } else {
                            j2 = j3;
                            obj = value;
                            list = wn2.f38991i;
                        }
                        if (!z6 || (pc7Var2 = jc7VarM5560a.f16025l) == null) {
                            pc7Var = null;
                        } else {
                            oc7 oc7Var2 = pc7Var2.f27120c;
                            if (!oc7Var2.f25221b.equals(str2) || listM12034N1.contains(oc7Var2.m7983a())) {
                                pc7Var2 = null;
                            }
                            if (pc7Var2 != null) {
                                pc7 pc7VarM5392a2 = j05.m5392a(t07Var2, pc7Var2);
                                listM12034N1 = xb1.m12034N0(128, xb1.m12074y0(listM12034N1, pc7Var2.f27120c.m7983a()));
                                pc7Var = pc7VarM5392a2;
                            } else {
                                pc7Var = null;
                            }
                        }
                        long j5 = ((z5 || t07Var2 == null) && (t07Var2 == null || !t07Var2.equals(t07Var3))) ? jc7VarM5560a.f16017d : jc7VarM5560a.f16018e;
                        str = str2;
                        t07 t07Var4 = t07Var2;
                        j = j2;
                        jc7Var = jc7Var3;
                        obj2 = obj;
                        jc7VarM5560a = jc7.m5560a(jc7VarM5560a, null, 0L, 0L, 0L, j5, null, null, t07Var4, str, list, pc7Var, listM12034N0, listM12034N1, null, jc7VarM5560a.f16029p + 1, 16495);
                        t07Var = t07Var4;
                    }
                    if (mg8Var.m7179k(obj2, jc7VarM5560a)) {
                        break;
                    }
                    jc7Var2 = jc7Var;
                    t07Var2 = t07Var;
                    str2 = str;
                    se7Var = se7Var;
                    j3 = j;
                    z = true;
                }
            } else {
                se7Var = se7Var;
                t07Var = t07Var2;
                jc7Var = jc7Var2;
                j = j3;
            }
            this.f595r = jc7Var.f16014a;
            this.f596s = j;
            if (z2 || z3 || z4) {
                m256h();
            }
            bd7 bd7Var = ((jc7) se7Var.f32186i.getValue()).f16020g;
            if (bd7Var != null) {
                long j6 = bd7Var.f2530a;
                if (j6 != this.f598u) {
                    this.f598u = j6;
                    if (bd7Var.f2531b == this.f597t && t07Var != null && (nc7Var = bd7Var.f2532c) != null && m250a(t07Var)) {
                        this.f603z = nc7Var;
                        if (!z14.m12812k(this.f601x, nc7Var)) {
                            if (!z14.m12812k(this.f602y, nc7Var) || (xf8Var = this.f575B) == null) {
                                i = 1;
                            } else {
                                i = 1;
                                if (!xf8Var.mo892g()) {
                                }
                            }
                            xf8 xf8Var3 = this.f575B;
                            if (xf8Var3 != null) {
                                xf8Var3.mo895i(null);
                            }
                            this.f602y = nc7Var;
                            xf8 xf8VarM2776G = e65.m2776G(this.f578a, null, cp1.f4895j, new wc7(this, t07Var, nc7Var, null), i);
                            this.f575B = xf8VarM2776G;
                            xf8VarM2776G.start();
                        }
                    }
                }
            }
            m251b();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m253e(boolean z) {
        boolean z2 = z && !this.f591n;
        if (this.f591n != z) {
            this.f581d.m5414t();
        }
        this.f591n = z;
        long j = this.f597t;
        m255g();
        m252d();
        if (z2 && this.f590m && this.f593p && this.f597t == j) {
            m256h();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m254f(boolean z) {
        if (this.f592o != z) {
            this.f592o = z;
            long j = this.f597t;
            m255g();
            m252d();
            if (this.f590m && this.f593p && this.f597t == j) {
                if (!z || this.f591n) {
                    m256h();
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m255g() {
        if (this.f589l) {
            return;
        }
        this.f589l = true;
        this.f581d.f15464l = new pt3((Object) this, (byte) 18);
        nn1 nn1Var = null;
        yc7 yc7Var = new yc7(this, nn1Var, (byte) 0);
        zo1 zo1Var = this.f578a;
        cp1 cp1Var = cp1.f4897l;
        xf8 xf8VarM2776G = e65.m2776G(zo1Var, null, cp1Var, yc7Var, 1);
        ArrayList arrayList = this.f577D;
        arrayList.add(xf8VarM2776G);
        arrayList.add(e65.m2776G(zo1Var, null, cp1Var, new yc7(this, nn1Var, (byte) 1), 1));
    }

    /* JADX INFO: renamed from: h */
    public final void m256h() {
        C0066bp c0066bp;
        t07 t07Var = this.f594q;
        if ((t07Var == null || !z14.m12812k(this.f574A, t07Var)) && (c0066bp = this.f595r) != null) {
            t07 t07Var2 = this.f594q;
            String str = t07Var2 != null ? t07Var2.f33186c : null;
            boolean z = this.f591n && this.f592o && str != null;
            long j = this.f597t + 1;
            this.f597t = j;
            this.f581d.m5401f(j);
            e65.m2776G(c0066bp.f3050a, null, null, new C0082c5(this.f597t, c0066bp, str, z, (nn1) null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: i */
    public final Object m257i(pn1 pn1Var) throws Throwable {
        zc7 zc7Var;
        t07 t07Var;
        String str;
        xf5 xf5Var;
        String str2;
        xf5 xf5Var2;
        mg8 mg8Var = this.f579b.f32186i;
        if (pn1Var instanceof zc7) {
            zc7Var = (zc7) pn1Var;
            int i = zc7Var.f43159q;
            if ((i & Integer.MIN_VALUE) != 0) {
                zc7Var.f43159q = i - Integer.MIN_VALUE;
            } else {
                zc7Var = new zc7(this, pn1Var);
            }
        } else {
            zc7Var = new zc7(this, pn1Var);
        }
        Object obj = zc7Var.f43157o;
        int i2 = zc7Var.f43159q;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                t07Var = (t07) mg8Var.getValue();
                if (t07Var != null && z14.m12812k(this.f594q, t07Var) && !z14.m12812k(this.f574A, t07Var)) {
                    this.f574A = t07Var;
                    j05 j05Var = this.f581d;
                    j05Var.m5414t();
                    long j = this.f597t + 1;
                    this.f597t = j;
                    j05Var.m5401f(j);
                    xf8 xf8Var = this.f575B;
                    if (xf8Var != null) {
                        xf8Var.mo895i(null);
                    }
                    this.f602y = null;
                    this.f601x = null;
                    this.f586i.m7180l(null);
                    this.f588k.m7180l(null);
                    nc7 nc7Var = this.f603z;
                    if (nc7Var != null && (str = nc7Var.f23656a) != null) {
                        zc7Var.f43154l = t07Var;
                        zc7Var.f43155m = str;
                        xf5Var = this.f576C;
                        zc7Var.f43156n = xf5Var;
                        zc7Var.f43159q = 1;
                        if (xf5Var.mo11012f(zc7Var) != ap1Var) {
                            str2 = str;
                        }
                        return ap1Var;
                    }
                }
                return dc9Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = zc7Var.f43156n;
                try {
                    yy4.m12769w(obj);
                    xf5Var = xf5Var2;
                    xf5Var.mo11013g(null);
                    return dc9Var;
                } catch (Throwable th) {
                    th = th;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5Var = zc7Var.f43156n;
            str2 = zc7Var.f43155m;
            t07Var = zc7Var.f43154l;
            yy4.m12769w(obj);
            if (z14.m12812k(mg8Var.getValue(), t07Var)) {
                n83 n83Var = this.f585h;
                zc7Var.f43154l = null;
                zc7Var.f43155m = null;
                zc7Var.f43156n = xf5Var;
                zc7Var.f43159q = 2;
                if (n83Var.mo25g(t07Var, str2, zc7Var) != ap1Var) {
                    xf5Var2 = xf5Var;
                    xf5Var = xf5Var2;
                }
                return ap1Var;
            }
            xf5Var.mo11013g(null);
            return dc9Var;
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }
}
