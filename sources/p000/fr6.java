package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fr6 {

    /* JADX INFO: renamed from: A */
    public long f9857A;

    /* JADX INFO: renamed from: B */
    public int f9858B;

    /* JADX INFO: renamed from: C */
    public xf8 f9859C;

    /* JADX INFO: renamed from: D */
    public xf8 f9860D;

    /* JADX INFO: renamed from: E */
    public Boolean f9861E;

    /* JADX INFO: renamed from: F */
    public xf8 f9862F;

    /* JADX INFO: renamed from: G */
    public xf8 f9863G;

    /* JADX INFO: renamed from: H */
    public long f9864H;

    /* JADX INFO: renamed from: I */
    public boolean f9865I;

    /* JADX INFO: renamed from: J */
    public xf8 f9866J;

    /* JADX INFO: renamed from: K */
    public long f9867K;

    /* JADX INFO: renamed from: L */
    public xf8 f9868L;

    /* JADX INFO: renamed from: M */
    public xf8 f9869M;

    /* JADX INFO: renamed from: a */
    public final db1 f9870a;

    /* JADX INFO: renamed from: b */
    public final ks6 f9871b;

    /* JADX INFO: renamed from: c */
    public final ls6 f9872c;

    /* JADX INFO: renamed from: d */
    public final m83 f9873d;

    /* JADX INFO: renamed from: e */
    public final n83 f9874e;

    /* JADX INFO: renamed from: f */
    public final m83 f9875f;

    /* JADX INFO: renamed from: g */
    public final w73 f9876g;

    /* JADX INFO: renamed from: h */
    public final w73 f9877h;

    /* JADX INFO: renamed from: i */
    public final m83 f9878i;

    /* JADX INFO: renamed from: j */
    public final n83 f9879j;

    /* JADX INFO: renamed from: k */
    public final q83 f9880k;

    /* JADX INFO: renamed from: l */
    public final mg8 f9881l;

    /* JADX INFO: renamed from: m */
    public final se7 f9882m;

    /* JADX INFO: renamed from: n */
    public final f11 f9883n;

    /* JADX INFO: renamed from: o */
    public final v71 f9884o;

    /* JADX INFO: renamed from: p */
    public String f9885p;

    /* JADX INFO: renamed from: q */
    public String f9886q;

    /* JADX INFO: renamed from: r */
    public es6 f9887r;

    /* JADX INFO: renamed from: s */
    public long f9888s;

    /* JADX INFO: renamed from: t */
    public long f9889t;

    /* JADX INFO: renamed from: u */
    public int f9890u;

    /* JADX INFO: renamed from: v */
    public int f9891v;

    /* JADX INFO: renamed from: w */
    public xf8 f9892w;

    /* JADX INFO: renamed from: x */
    public xf8 f9893x;

    /* JADX INFO: renamed from: y */
    public xf8 f9894y;

    /* JADX INFO: renamed from: z */
    public y22 f9895z;

    public fr6(db1 db1Var, ks6 ks6Var, ls6 ls6Var, zh6 zh6Var, C0056bf c0056bf, zh6 zh6Var2, gs6 gs6Var, gs6 gs6Var2, zh6 zh6Var3, C0056bf c0056bf2, js6 js6Var) {
        this.f9870a = db1Var;
        this.f9871b = ks6Var;
        this.f9872c = ls6Var;
        this.f9873d = zh6Var;
        this.f9874e = c0056bf;
        this.f9875f = zh6Var2;
        this.f9876g = gs6Var;
        this.f9877h = gs6Var2;
        this.f9878i = zh6Var3;
        this.f9879j = c0056bf2;
        this.f9880k = js6Var;
        mg8 mg8VarM51e = a25.m51e(new fs6(null, 268435455));
        this.f9881l = mg8VarM51e;
        this.f9882m = ni0.m7572t(mg8VarM51e);
        f11 f11VarM3814c = fy5.m3814c(-2, 6, null);
        this.f9883n = f11VarM3814c;
        this.f9884o = vv6.m11111B(f11VarM3814c);
        this.f9887r = es6.f8336k;
    }

    /* JADX INFO: renamed from: j */
    public static void m3621j(fr6 fr6Var, int i, boolean z, Long l, int i2) {
        int i3 = 0;
        boolean z2 = (i2 & 2) != 0 ? false : z;
        Long l2 = (i2 & 4) != 0 ? null : l;
        mg8 mg8Var = fr6Var.f9881l;
        fs6 fs6Var = (fs6) mg8Var.getValue();
        cs6 cs6Var = fs6Var.f9925c;
        List list = cs6Var.m2102b() ? cs6Var.f5041b : fs6Var.f9924b;
        cs6 cs6Var2 = fs6Var.f9925c;
        j39 j39Var = (j39) xb1.m12061l0(i, list);
        if (j39Var == null || fs6Var.f9923a == null || fs6Var.f9931i || fs6Var.f9927e || fs6Var.f9942t || fs6Var.f9943u || cs6Var2.f5042c || !fs6Var.m3652c(j39Var)) {
            return;
        }
        if (z2 && fs6Var.f9928f) {
            return;
        }
        fr6Var.m3626a();
        if (!cs6Var2.m2102b()) {
            m3622k(fr6Var, fs6Var.f9924b, i, z2, false, null, 24);
            return;
        }
        String str = fr6Var.f9885p;
        if (str != null) {
            s39 s39VarM6950j = lq4.m6950j(j39Var);
            fs6 fs6Var2 = (fs6) mg8Var.getValue();
            boolean z3 = fs6Var2.f9947y;
            List list2 = fs6Var2.f9924b;
            if (z3) {
                List list3 = fs6Var2.f9921A;
                if (!list3.isEmpty()) {
                    list2 = list3;
                }
            }
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                } else if (lq4.m6950j((j39) it.next()).equals(s39VarM6950j)) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 >= 0) {
                m3622k(fr6Var, list2, i3, z2, !fs6Var2.f9947y, null, 16);
                return;
            }
            xf8 xf8VarM2776G = e65.m2776G(fr6Var.f9870a, null, cp1.f4895j, new xq6(fr6Var, list2, z2, l2, str, fr6Var.f9888s, fr6Var.f9857A, (String) fr6Var.f9876g.mo240b(), ((Number) fr6Var.f9877h.mo240b()).longValue(), s39VarM6950j, null), 1);
            fr6Var.f9869M = xf8VarM2776G;
            xf8VarM2776G.start();
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m3622k(fr6 fr6Var, List list, int i, boolean z, boolean z2, Long l, int i2) {
        fs6 fs6Var;
        jk4 jk4Var;
        int i3;
        int i4;
        Object value;
        boolean z3 = (i2 & 8) != 0 ? true : z2;
        Long l2 = (i2 & 16) != 0 ? null : l;
        f11 f11Var = fr6Var.f9883n;
        mg8 mg8Var = fr6Var.f9881l;
        String str = fr6Var.f9885p;
        if (str == null || (jk4Var = (fs6Var = (fs6) mg8Var.getValue()).f9923a) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (fs6Var.m3652c((j39) obj)) {
                arrayList.add(obj);
            }
        }
        if (z) {
            i4 = 0;
        } else {
            List listM12033M0 = xb1.m12033M0(list, i);
            if (listM12033M0.isEmpty()) {
                i3 = 0;
            } else {
                Iterator it = listM12033M0.iterator();
                i3 = 0;
                while (it.hasNext()) {
                    if (fs6Var.m3652c((j39) it.next()) && (i3 = i3 + 1) < 0) {
                        zl5.m13017Q();
                        throw null;
                    }
                }
            }
            i4 = i3;
        }
        int i5 = fr6Var.f9890u + 1;
        int i6 = z3 ? fr6Var.f9891v : 0;
        String strM10869A = fr6Var.f9886q;
        if (strM10869A == null) {
            strM10869A = v15.m10869A(jk4Var.f16358h);
        }
        String str2 = strM10869A;
        boolean z4 = fs6Var.f9947y;
        zj6 zj6Var = new zj6(str, arrayList, i4, i5, i6, z, str2, z4, fs6Var.f9926d, l2);
        if (!z) {
            f11Var.mo3253d(zj6Var);
            return;
        }
        if (z4 || i5 > i6) {
            List listM12043W0 = xb1.m12043W0(arrayList);
            Collections.shuffle(listM12043W0);
            f11Var.mo3253d(zj6.m12985a(zj6Var, listM12043W0, 1021));
            return;
        }
        long j = fr6Var.f9888s;
        long j2 = fr6Var.f9857A;
        String str3 = (String) fr6Var.f9876g.mo240b();
        long jLongValue = ((Number) fr6Var.f9877h.mo240b()).longValue();
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, true, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268419039)));
        xf8 xf8VarM2776G = e65.m2776G(fr6Var.f9870a, null, cp1.f4895j, new qz4(fr6Var, zj6Var, str, j, j2, str3, jLongValue, (nn1) null), 1);
        fr6Var.f9868L = xf8VarM2776G;
        xf8VarM2776G.start();
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m3623l(fr6 fr6Var, String str, long j, long j2, String str2, long j3) {
        return fr6Var.m3632g(j, str, j2) && z14.m12812k(fr6Var.f9876g.mo240b(), str2) && ((Number) fr6Var.f9877h.mo240b()).longValue() == j3 && !((fs6) fr6Var.f9881l.getValue()).f9947y;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m3624m(fr6 fr6Var, String str, long j, long j2, String str2, long j3) {
        return fr6Var.m3632g(j, str, j2) && z14.m12812k(fr6Var.f9876g.mo240b(), str2) && ((Number) fr6Var.f9877h.mo240b()).longValue() == j3 && !((fs6) fr6Var.f9881l.getValue()).f9947y;
    }

    /* JADX INFO: renamed from: a */
    public final void m3626a() {
        mg8 mg8Var;
        Object value;
        xf8 xf8Var = this.f9869M;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f9869M = null;
        xf8 xf8Var2 = this.f9868L;
        if (xf8Var2 != null) {
            this.f9868L = null;
            xf8Var2.mo895i(null);
            do {
                mg8Var = this.f9881l;
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435423)));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3627b() {
        mg8 mg8Var;
        Object value;
        this.f9867K++;
        xf8 xf8Var = this.f9866J;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f9866J = null;
        do {
            mg8Var = this.f9881l;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 255852543)));
    }

    /* JADX INFO: renamed from: c */
    public final void m3628c() {
        mg8 mg8Var;
        Object value;
        this.f9864H++;
        xf8 xf8Var = this.f9863G;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f9863G = null;
        this.f9865I = false;
        do {
            mg8Var = this.f9881l;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268042239)));
    }

    /* JADX INFO: renamed from: d */
    public final void m3629d(boolean z) {
        boolean z2 = z;
        String str = this.f9885p;
        if (str == null) {
            return;
        }
        mg8 mg8Var = this.f9881l;
        fs6 fs6Var = (fs6) mg8Var.getValue();
        jk4 jk4Var = fs6Var.f9923a;
        if (jk4Var == null || fs6Var.f9931i || fs6Var.f9938p == z2 || fs6Var.f9939q || fs6Var.f9942t || fs6Var.f9943u || fs6Var.f9940r) {
            return;
        }
        if (!z2 && (fs6Var.f9947y || jk4Var.f16365o == lk4.f19990k || str.equals("lane_likes") || jk4Var.f16366p.f11327e)) {
            return;
        }
        long j = this.f9888s;
        String str2 = (String) this.f9876g.mo240b();
        long jLongValue = ((Number) this.f9877h.mo240b()).longValue();
        this.f9889t++;
        xf8 xf8Var = this.f9893x;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        while (true) {
            Object value = mg8Var.getValue();
            if (mg8Var.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, true, false, null, false, null, false, null, false, null, null, false, 268353535))) {
                this.f9894y = e65.m2776G(this.f9870a, null, null, new uq6(this, str, j, str2, jLongValue, jk4Var, z2, null), 3);
                return;
            }
            z2 = z;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0081  */
    /* JADX WARN: Code duplicated, block: B:60:0x012e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0131  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x011f -> B:56:0x0124). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0127 -> B:58:0x012a). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: e */
    public final Object m3630e(lh6 lh6Var, nn1 nn1Var) {
        vq6 vq6Var;
        qq7 qq7Var;
        String str;
        es6 es6Var;
        lh6 lh6Var2;
        String str2;
        long jLongValue;
        long j;
        int size;
        lh6 lh6Var3;
        qq7 qq7Var2;
        fr6 fr6Var = this;
        if (nn1Var instanceof vq6) {
            vq6Var = (vq6) nn1Var;
            int i = vq6Var.f37464u;
            if ((i & Integer.MIN_VALUE) != 0) {
                vq6Var.f37464u = i - Integer.MIN_VALUE;
            } else {
                vq6Var = new vq6(fr6Var, nn1Var);
            }
        } else {
            vq6Var = new vq6(fr6Var, nn1Var);
        }
        Object obj = vq6Var.f37462s;
        int i2 = vq6Var.f37464u;
        w73 w73Var = fr6Var.f9877h;
        w73 w73Var2 = fr6Var.f9876g;
        mg8 mg8Var = fr6Var.f9881l;
        if (i2 == 0) {
            qq7Var = null;
            yy4.m12769w(obj);
            String str3 = fr6Var.f9885p;
            if (str3 == null) {
                return Boolean.FALSE;
            }
            long j2 = fr6Var.f9888s;
            str = str3;
            es6Var = ((fs6) mg8Var.getValue()).f9926d;
            lh6Var2 = lh6Var;
            str2 = (String) w73Var2.mo240b();
            jLongValue = ((Number) w73Var.mo240b()).longValue();
            j = j2;
            size = 0;
            if (fr6Var.m3631f(j, str) || !z14.m12812k(w73Var2.mo240b(), str2) || ((Number) w73Var.mo240b()).longValue() != jLongValue) {
                return Boolean.FALSE;
            }
            qo1 qo1Var = vq6Var.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            fs6 fs6Var = (fs6) mg8Var.getValue();
            es6 es6Var2 = fs6Var.f9926d;
            List list = fs6Var.f9924b;
            if (es6Var2 != es6Var || fs6Var.f9923a == null || fs6Var.f9931i || fs6Var.f9932j || fs6Var.f9927e || fs6Var.f9942t || fs6Var.f9943u) {
                return Boolean.FALSE;
            }
            Iterable iterableM7740D = nv4.m7740D(size, list.size());
            if (!(iterableM7740D instanceof Collection) || !((Collection) iterableM7740D).isEmpty()) {
                Iterator it = iterableM7740D.iterator();
                while (((r04) it).f29677k) {
                    if (lh6Var2.m6821a((j39) list.get(((l04) it).nextInt()))) {
                        return Boolean.TRUE;
                    }
                }
            }
            size = list.size();
            y22 y22VarM3636o = m3636o();
            if (y22VarM3636o != null) {
                vq6Var.f37455l = lh6Var2;
                vq6Var.f37456m = str;
                vq6Var.f37457n = es6Var;
                vq6Var.f37458o = str2;
                vq6Var.f37459p = j;
                vq6Var.f37460q = jLongValue;
                vq6Var.f37461r = size;
                vq6Var.f37464u = 1;
                Object objMo3488P = y22VarM3636o.mo3488P(vq6Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo3488P == ap1Var) {
                    return ap1Var;
                }
                lh6 lh6Var4 = lh6Var2;
                obj = objMo3488P;
                lh6Var3 = lh6Var4;
            } else {
                lh6Var3 = lh6Var2;
                qq7Var2 = qq7Var;
            }
            if (!(qq7Var2 instanceof pq7)) {
                return Boolean.FALSE;
            }
            lh6Var2 = lh6Var3;
            fr6Var = this;
            if (fr6Var.m3631f(j, str)) {
            }
            return Boolean.FALSE;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        size = vq6Var.f37461r;
        jLongValue = vq6Var.f37460q;
        j = vq6Var.f37459p;
        str2 = vq6Var.f37458o;
        es6Var = vq6Var.f37457n;
        str = vq6Var.f37456m;
        qq7Var = null;
        lh6 lh6Var5 = vq6Var.f37455l;
        yy4.m12769w(obj);
        lh6Var3 = lh6Var5;
        qq7Var2 = (qq7) obj;
        if (!(qq7Var2 instanceof pq7)) {
            return Boolean.FALSE;
        }
        lh6Var2 = lh6Var3;
        fr6Var = this;
        if (fr6Var.m3631f(j, str)) {
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3631f(long j, String str) {
        return z14.m12812k(this.f9885p, str) && this.f9888s == j;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3632g(long j, String str, long j2) {
        return m3631f(j, str) && this.f9857A == j2;
    }

    /* JADX INFO: renamed from: h */
    public final void m3633h(String str, String str2, boolean z) {
        es6 es6Var;
        xf8 xf8Var;
        str.getClass();
        boolean zM12812k = z14.m12812k(this.f9885p, str);
        mg8 mg8Var = this.f9881l;
        if (zM12812k && (((fs6) mg8Var.getValue()).f9942t || ((fs6) mg8Var.getValue()).f9943u || ((fs6) mg8Var.getValue()).f9940r)) {
            return;
        }
        String strM10869A = v15.m10869A(str2);
        if (z || !z14.m12812k(this.f9885p, str) || !z14.m12812k(this.f9886q, strM10869A) || (((xf8Var = this.f9892w) == null || !xf8Var.mo892g()) && ((fs6) mg8Var.getValue()).f9923a == null)) {
            m3626a();
            m3627b();
            m3628c();
            if (z14.m12812k(this.f9885p, str) && z14.m12812k(this.f9886q, strM10869A)) {
                es6Var = ((fs6) mg8Var.getValue()).f9926d;
            } else {
                es6Var = es6.f8336k;
                this.f9887r = es6Var;
            }
            es6 es6Var2 = es6Var;
            long j = this.f9888s + 1;
            this.f9888s = j;
            this.f9889t++;
            this.f9885p = str;
            this.f9886q = strM10869A;
            this.f9890u = 0;
            this.f9891v = 0;
            xf8 xf8Var2 = this.f9892w;
            if (xf8Var2 != null) {
                xf8Var2.mo895i(null);
            }
            xf8 xf8Var3 = this.f9862F;
            if (xf8Var3 != null) {
                xf8Var3.mo895i(null);
            }
            this.f9862F = null;
            xf8 xf8Var4 = this.f9893x;
            if (xf8Var4 != null) {
                xf8Var4.mo895i(null);
            }
            xf8 xf8Var5 = this.f9894y;
            if (xf8Var5 != null) {
                xf8Var5.mo895i(null);
            }
            p34 p34Var = this.f9895z;
            if (p34Var != null) {
                ((b44) p34Var).mo895i(null);
            }
            this.f9895z = null;
            this.f9857A++;
            xf8 xf8Var6 = this.f9859C;
            if (xf8Var6 != null) {
                xf8Var6.mo895i(null);
            }
            xf8 xf8Var7 = this.f9860D;
            if (xf8Var7 != null) {
                xf8Var7.mo895i(null);
            }
            this.f9860D = null;
            this.f9858B = 0;
            mg8Var.m7181m(null, new fs6(es6Var2, 268435447));
            this.f9892w = e65.m2776G(this.f9870a, null, null, new uf6(this, str, z, strM10869A, es6Var2, j, (nn1) null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: i */
    public final Object m3634i(String str, int i, String str2, es6 es6Var, pn1 pn1Var) {
        wq6 wq6Var;
        String str3;
        es6 es6Var2;
        int i2;
        String str4;
        ck7 ck7Var;
        qq7 qq7Var;
        qq7 qq7Var2;
        if (pn1Var instanceof wq6) {
            wq6Var = (wq6) pn1Var;
            int i3 = wq6Var.f39153t;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wq6Var.f39153t = i3 - Integer.MIN_VALUE;
            } else {
                wq6Var = new wq6(this, pn1Var);
            }
        } else {
            wq6Var = new wq6(this, pn1Var);
        }
        wq6 wq6Var2 = wq6Var;
        Object objM10915z = wq6Var2.f39151r;
        int i4 = wq6Var2.f39153t;
        ap1 ap1Var = ap1.f1423i;
        if (i4 == 0) {
            yy4.m12769w(objM10915z);
            Integer num = new Integer(1);
            Boolean bool = Boolean.TRUE;
            wq6Var2.f39145l = str;
            wq6Var2.f39146m = str2;
            wq6Var2.f39147n = es6Var;
            wq6Var2.f39150q = i;
            wq6Var2.f39153t = 1;
            Object objMo1172s = this.f9871b.mo1172s(str, num, bool, str2, es6Var, wq6Var2);
            if (objMo1172s != ap1Var) {
                str3 = str2;
                es6Var2 = es6Var;
                i2 = i;
                objM10915z = objMo1172s;
                str4 = str;
            }
            return ap1Var;
        }
        if (i4 == 1) {
            int i5 = wq6Var2.f39150q;
            es6 es6Var3 = wq6Var2.f39147n;
            String str5 = wq6Var2.f39146m;
            String str6 = wq6Var2.f39145l;
            yy4.m12769w(objM10915z);
            es6Var2 = es6Var3;
            str3 = str5;
            i2 = i5;
            str4 = str6;
        } else {
            if (i4 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ck7Var = wq6Var2.f39149p;
            qq7Var = wq6Var2.f39148o;
            yy4.m12769w(objM10915z);
        }
        qq7Var2 = (qq7) objM10915z;
        if (qq7Var2 instanceof pq7) {
            if (qq7Var2 instanceof nq7) {
                return qq7Var2;
            }
            fr2.m3615n();
            return null;
        }
        cl6 cl6Var = (cl6) ((pq7) qq7Var).f27693a;
        kx5 kx5Var = (kx5) ((pq7) qq7Var2).f27693a;
        cl6 cl6Var2 = (cl6) ck7Var.f4584i;
        boolean z = cl6Var2.f4620d;
        Set set = cl6Var2.f4621e;
        List list = cl6Var2.f4622f;
        jk4 jk4Var = cl6Var.f4617a;
        Long l = cl6Var.f4619c;
        boolean z2 = cl6Var.f4623g;
        jk4Var.getClass();
        kx5Var.getClass();
        set.getClass();
        list.getClass();
        return new pq7(new cl6(jk4Var, kx5Var, l, z, set, list, z2));
        qq7 qq7Var3 = (qq7) objM10915z;
        if (qq7Var3 instanceof nq7) {
            return qq7Var3;
        }
        qq7Var3.getClass();
        ck7 ck7Var2 = new ck7();
        Object obj = ((pq7) qq7Var3).f27693a;
        ck7Var2.f4584i = obj;
        pq7 pq7Var = new pq7(((cl6) obj).f4618b);
        pt0 pt0Var = new pt0(this, str4, str3, es6Var2, ck7Var2, (nn1) null);
        wq6Var2.f39145l = null;
        wq6Var2.f39146m = null;
        wq6Var2.f39147n = null;
        wq6Var2.f39148o = qq7Var3;
        wq6Var2.f39149p = ck7Var2;
        wq6Var2.f39150q = i2;
        wq6Var2.f39153t = 2;
        objM10915z = v15.m10915z(pq7Var, i2, pt0Var, wq6Var2);
        if (objM10915z != ap1Var) {
            ck7Var = ck7Var2;
            qq7Var = qq7Var3;
            qq7Var2 = (qq7) objM10915z;
            if (qq7Var2 instanceof pq7) {
                if (qq7Var2 instanceof nq7) {
                    return qq7Var2;
                }
                fr2.m3615n();
                return null;
            }
            cl6 cl6Var3 = (cl6) ((pq7) qq7Var).f27693a;
            kx5 kx5Var2 = (kx5) ((pq7) qq7Var2).f27693a;
            cl6 cl6Var4 = (cl6) ck7Var.f4584i;
            boolean z3 = cl6Var4.f4620d;
            Set set2 = cl6Var4.f4621e;
            List list2 = cl6Var4.f4622f;
            jk4 jk4Var2 = cl6Var3.f4617a;
            Long l2 = cl6Var3.f4619c;
            boolean z4 = cl6Var3.f4623g;
            jk4Var2.getClass();
            kx5Var2.getClass();
            set2.getClass();
            list2.getClass();
            return new pq7(new cl6(jk4Var2, kx5Var2, l2, z3, set2, list2, z4));
        }
        return ap1Var;
    }

    /* JADX INFO: renamed from: n */
    public final void m3635n(boolean z, boolean z2) {
        int i;
        Object value;
        fs6 fs6Var;
        int i2;
        String str = this.f9885p;
        if (str != null) {
            mg8 mg8Var = this.f9881l;
            fs6 fs6Var2 = (fs6) mg8Var.getValue();
            if (fs6Var2.f9931i || fs6Var2.f9927e || fs6Var2.f9942t || fs6Var2.f9943u) {
                return;
            }
            if ((fs6Var2.f9932j && z2) || fs6Var2.f9939q || fs6Var2.f9940r) {
                return;
            }
            int i3 = 1;
            if (fs6Var2.f9923a == null) {
                m3633h(str, this.f9886q, true);
                return;
            }
            m3626a();
            m3627b();
            long j = this.f9888s + 1;
            this.f9888s = j;
            String str2 = this.f9886q;
            es6 es6Var = fs6Var2.f9926d;
            if (!z || (i = this.f9890u) < 1) {
                i = 1;
            }
            if (z && (i2 = this.f9858B) >= 1) {
                i3 = i2;
            }
            String string = nl8.m7639L0(fs6Var2.f9925c.f5040a).toString();
            this.f9889t++;
            xf8 xf8Var = this.f9892w;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            xf8 xf8Var2 = this.f9893x;
            if (xf8Var2 != null) {
                xf8Var2.mo895i(null);
            }
            p34 p34Var = this.f9895z;
            if (p34Var != null) {
                ((b44) p34Var).mo895i(null);
            }
            this.f9895z = null;
            this.f9857A++;
            xf8 xf8Var3 = this.f9859C;
            if (xf8Var3 != null) {
                xf8Var3.mo895i(null);
            }
            xf8 xf8Var4 = this.f9860D;
            if (xf8Var4 != null) {
                xf8Var4.mo895i(null);
            }
            this.f9860D = null;
            do {
                value = mg8Var.getValue();
                fs6Var = (fs6) value;
            } while (!mg8Var.m7179k(value, fs6.m3650b(fs6Var, null, null, cs6.m2101a(fs6Var.f9925c, null, null, false, false, false, null, 119), null, false, false, 0L, null, true, z2, false, false, false, null, false, false, false, null, false, null, false, null, false, fs6Var.f9947y ? co2.f4694i : fs6Var.f9948z, null, false, 234852859)));
            this.f9892w = e65.m2776G(this.f9870a, null, null, new ar6(this, str, i, str2, es6Var, j, string, i3, null), 3);
        }
    }

    /* JADX INFO: renamed from: o */
    public final y22 m3636o() {
        y22 y22Var = this.f9895z;
        if (y22Var != null) {
            return y22Var;
        }
        String str = this.f9885p;
        if (str != null) {
            mg8 mg8Var = this.f9881l;
            fs6 fs6Var = (fs6) mg8Var.getValue();
            if (!fs6Var.f9931i && !fs6Var.f9932j && !fs6Var.f9927e && fs6Var.f9935m) {
                long j = this.f9888s;
                String str2 = this.f9886q;
                int i = this.f9890u + 1;
                es6 es6Var = fs6Var.f9926d;
                while (true) {
                    Object value = mg8Var.getValue();
                    if (mg8Var.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, true, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268425215))) {
                        break;
                    }
                    i = i;
                    es6Var = es6Var;
                }
                ck7 ck7Var = new ck7();
                z22 z22VarM2788l = e65.m2788l(this.f9870a, null, cp1.f4895j, new br6(this, str, i, str2, es6Var, j, ck7Var, null), 1);
                ck7Var.f4584i = z22VarM2788l;
                this.f9895z = z22VarM2788l;
                z22VarM2788l.start();
                Object obj = ck7Var.f4584i;
                if (obj != null) {
                    return (y22) obj;
                }
                z14.m12800N("request");
                throw null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final void m3637p(String str, long j, jk4 jk4Var) {
        this.f9893x = e65.m2776G(this.f9870a, null, null, new C0758ue(this, jk4Var, str, j, this.f9889t, (nn1) null, (byte) 7), 3);
    }

    /* JADX INFO: renamed from: q */
    public final void m3638q(int i, long j, String str, boolean z) {
        mg8 mg8Var;
        Object value;
        fs6 fs6Var;
        Object value2;
        fs6 fs6Var2;
        cs6 cs6Var;
        ArrayList arrayList;
        xf8 xf8Var = this.f9869M;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f9869M = null;
        long j2 = this.f9857A + 1;
        this.f9857A = j2;
        xf8 xf8Var2 = this.f9859C;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        xf8 xf8Var3 = this.f9860D;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
        this.f9860D = null;
        if (!z) {
            this.f9858B = 0;
        }
        String string = nl8.m7639L0(str).toString();
        String str2 = this.f9885p;
        do {
            mg8Var = this.f9881l;
            value = mg8Var.getValue();
            fs6Var = (fs6) value;
        } while (!mg8Var.m7179k(value, fs6.m3650b(fs6Var, null, null, z ? cs6.m2101a(fs6Var.f9925c, str, null, false, false, false, null, 6) : new cs6(122, str, string.length() > 0 && str2 != null), null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435451)));
        if (string.length() == 0 || str2 == null) {
            return;
        }
        if (!((fs6) mg8Var.getValue()).f9947y) {
            this.f9859C = e65.m2776G(this.f9870a, null, null, new dr6(j, this, str2, string, i, this.f9888s, j2, null), 3);
            return;
        }
        this.f9858B = 1;
        do {
            value2 = mg8Var.getValue();
            fs6Var2 = (fs6) value2;
            List list = fs6Var2.f9921A;
            if (list.isEmpty()) {
                list = fs6Var2.f9924b;
            }
            cs6Var = fs6Var2.f9925c;
            arrayList = new ArrayList();
            for (Object obj : list) {
                j39 j39Var = (j39) obj;
                if (nl8.m7641c0(j39Var.f15653c, string, true) || nl8.m7641c0(j39Var.f15654d, string, true)) {
                    arrayList.add(obj);
                }
            }
        } while (!mg8Var.m7179k(value2, fs6.m3650b(fs6Var2, null, null, cs6.m2101a(cs6Var, null, arrayList, false, false, false, null, 97), null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435451)));
    }

    /* JADX INFO: renamed from: s */
    public final void m3639s() {
        m3635n(true, false);
    }
}
