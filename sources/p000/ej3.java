package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ej3 {

    /* JADX INFO: renamed from: A */
    public long f7793A;

    /* JADX INFO: renamed from: B */
    public long f7794B;

    /* JADX INFO: renamed from: C */
    public boolean f7795C;

    /* JADX INFO: renamed from: D */
    public final long f7796D;

    /* JADX INFO: renamed from: E */
    public final LinkedHashSet f7797E;

    /* JADX INFO: renamed from: F */
    public Long f7798F;

    /* JADX INFO: renamed from: G */
    public String f7799G;

    /* JADX INFO: renamed from: H */
    public boolean f7800H;

    /* JADX INFO: renamed from: I */
    public long f7801I;

    /* JADX INFO: renamed from: J */
    public long f7802J;

    /* JADX INFO: renamed from: K */
    public Long f7803K;

    /* JADX INFO: renamed from: L */
    public Long f7804L;

    /* JADX INFO: renamed from: M */
    public long f7805M;

    /* JADX INFO: renamed from: N */
    public long f7806N;

    /* JADX INFO: renamed from: O */
    public boolean f7807O;

    /* JADX INFO: renamed from: P */
    public boolean f7808P;

    /* JADX INFO: renamed from: Q */
    public boolean f7809Q;

    /* JADX INFO: renamed from: a */
    public final db1 f7810a;

    /* JADX INFO: renamed from: b */
    public final C0308i8 f7811b;

    /* JADX INFO: renamed from: c */
    public final vi3 f7812c;

    /* JADX INFO: renamed from: d */
    public final C0234g8 f7813d;

    /* JADX INFO: renamed from: e */
    public final C0234g8 f7814e;

    /* JADX INFO: renamed from: f */
    public final y73 f7815f;

    /* JADX INFO: renamed from: g */
    public final y73 f7816g;

    /* JADX INFO: renamed from: h */
    public final m83 f7817h;

    /* JADX INFO: renamed from: i */
    public final y73 f7818i;

    /* JADX INFO: renamed from: j */
    public final m83 f7819j;

    /* JADX INFO: renamed from: k */
    public final vi3 f7820k;

    /* JADX INFO: renamed from: l */
    public final w73 f7821l;

    /* JADX INFO: renamed from: m */
    public final w73 f7822m;

    /* JADX INFO: renamed from: n */
    public final y73 f7823n;

    /* JADX INFO: renamed from: o */
    public final y73 f7824o;

    /* JADX INFO: renamed from: p */
    public final w73 f7825p;

    /* JADX INFO: renamed from: q */
    public final w73 f7826q;

    /* JADX INFO: renamed from: r */
    public final m83 f7827r;

    /* JADX INFO: renamed from: s */
    public final w73 f7828s;

    /* JADX INFO: renamed from: t */
    public final mg8 f7829t;

    /* JADX INFO: renamed from: u */
    public xf8 f7830u;

    /* JADX INFO: renamed from: v */
    public xf8 f7831v;

    /* JADX INFO: renamed from: w */
    public xf8 f7832w;

    /* JADX INFO: renamed from: x */
    public xf8 f7833x;

    /* JADX INFO: renamed from: y */
    public xf8 f7834y;

    /* JADX INFO: renamed from: z */
    public long f7835z;

    public ej3(db1 db1Var, C0308i8 c0308i8, vi3 vi3Var, C0234g8 c0234g8, C0234g8 c0234g9, C0234g8 c0234g10, C0234g8 c0234g11, C0308i8 c0308i9, C0934z5 c0934z5, vi3 vi3Var2, vi3 vi3Var3, ee1 ee1Var, w52 w52Var, w52 w52Var2, vi3 vi3Var4, vi3 vi3Var5, ni3 ni3Var) {
        C0271h8 c0271h8 = new C0271h8(2, null, (byte) 3);
        C0271h8 c0271h9 = new C0271h8(2, null, (byte) 2);
        this.f7810a = db1Var;
        this.f7811b = c0308i8;
        this.f7812c = vi3Var;
        this.f7813d = c0234g8;
        this.f7814e = c0234g9;
        this.f7815f = c0234g10;
        this.f7816g = c0234g11;
        this.f7817h = c0308i9;
        this.f7818i = c0934z5;
        this.f7819j = c0271h8;
        this.f7820k = vi3Var2;
        this.f7821l = vi3Var3;
        this.f7822m = ee1Var;
        this.f7823n = w52Var;
        this.f7824o = w52Var2;
        this.f7825p = vi3Var4;
        this.f7826q = vi3Var5;
        this.f7827r = c0271h9;
        this.f7828s = ni3Var;
        this.f7829t = a25.m51e(new hj3(null, null, false, null, 32767));
        this.f7796D = vb5.m10982b();
        this.f7797E = new LinkedHashSet();
        this.f7805M = -1L;
        this.f7806N = -1L;
        m2957q((String) vi3Var.mo240b());
        m2943a();
    }

    /* JADX INFO: renamed from: d */
    public static void m2941d(ej3 ej3Var, boolean z, boolean z2, boolean z3, int i) {
        Object value;
        hj3 hj3Var;
        oe9 oe9Var;
        boolean z4;
        boolean z5;
        Object value2;
        hj3 hj3Var2;
        boolean z6 = (i & 2) != 0 ? false : z2;
        boolean z7 = (i & 4) != 0 ? false : z3;
        mg8 mg8Var = ej3Var.f7829t;
        String str = (String) ej3Var.f7812c.mo240b();
        if (str == null) {
            ej3Var.m2957q(null);
            return;
        }
        xf8 xf8Var = ej3Var.f7830u;
        if (xf8Var != null && xf8Var.mo892g()) {
            if (z7) {
                do {
                    value2 = mg8Var.getValue();
                    hj3Var2 = (hj3) value2;
                } while (!mg8Var.m7179k(value2, hj3.m4570a(hj3Var2, null, null, null, null, false, false, hj3Var2.f12901h, false, false, null, null, null, null, 32511)));
                return;
            }
            return;
        }
        long jM2948g = ej3Var.m2948g();
        long j = ej3Var.f7801I;
        if (jM2948g < j) {
            m2942o(ej3Var, j - ej3Var.m2948g(), null, z6, 2);
            return;
        }
        long j2 = ej3Var.f7793A + 1;
        ej3Var.f7793A = j2;
        ng3 ng3Var = (ng3) ej3Var.f7821l.mo240b();
        ej3Var.f7805M = ng3Var != null ? ng3Var.f23789h : 0L;
        ej3Var.f7807O = false;
        ej3Var.f7808P = false;
        xf8 xf8Var2 = ej3Var.f7830u;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        xf8 xf8Var3 = ej3Var.f7831v;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
        ej3Var.f7831v = null;
        xf8 xf8Var4 = ej3Var.f7833x;
        if (xf8Var4 != null) {
            xf8Var4.mo895i(null);
        }
        ej3Var.f7833x = null;
        ej3Var.f7798F = null;
        ej3Var.f7799G = null;
        xf8 xf8Var5 = ej3Var.f7834y;
        if (xf8Var5 != null) {
            xf8Var5.mo895i(null);
        }
        ej3Var.f7834y = null;
        do {
            value = mg8Var.getValue();
            hj3Var = (hj3) value;
            oe9Var = hj3Var.f12894a;
            if (oe9Var == null) {
                z5 = false;
                z4 = true;
            } else {
                z4 = false;
                z5 = true;
            }
        } while (!mg8Var.m7179k(value, hj3.m4570a(hj3Var, null, null, null, null, z4, z5, z7 && oe9Var != null, false, false, null, null, null, null, 21055)));
        ej3Var.f7830u = e65.m2776G(ej3Var.f7810a, null, null, new bj3(z6, ej3Var, j2, str, z, null), 3);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m2942o(ej3 ej3Var, long j, String str, boolean z, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        ej3Var.m2955n(j, str, z);
    }

    /* JADX INFO: renamed from: a */
    public final void m2943a() {
        mg8 mg8Var;
        Object value;
        hj3 hj3Var;
        oe9 oe9Var;
        List arrayList;
        List list;
        List list2;
        ng3 ng3Var = (ng3) this.f7821l.mo240b();
        if (ng3Var != null) {
            List<og3> list3 = ng3Var.f23783b;
            og3 og3Var = (og3) xb1.m12068s0(list3);
            og3 og3VarM7496b = ng3Var.m7496b();
            oe9 oe9VarM8001a = null;
            this.f7803K = og3VarM7496b != null ? Long.valueOf(og3VarM7496b.f25345c) : null;
            this.f7804L = ng3Var.f23785d;
            LinkedHashSet linkedHashSet = this.f7797E;
            linkedHashSet.clear();
            ArrayList arrayList2 = new ArrayList();
            for (og3 og3Var2 : list3) {
                String str = og3Var2.f25344b;
                ox5 ox5Var = str != null ? new ox5(og3Var2.f25343a.f25264c, str) : null;
                if (ox5Var != null) {
                    arrayList2.add(ox5Var);
                }
            }
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                linkedHashSet.add((ox5) obj);
            }
            if (og3Var != null) {
                oe9 oe9Var2 = og3Var.f25343a;
                String str2 = oe9Var2.f25271j;
                if (str2 == null || linkedHashSet.contains(new ox5(oe9Var2.f25264c, str2))) {
                    str2 = null;
                }
                oe9VarM8001a = oe9.m8001a(oe9Var2, null, str2, 511);
            }
            do {
                mg8Var = this.f7829t;
                value = mg8Var.getValue();
                hj3Var = (hj3) value;
                oe9Var = oe9VarM8001a == null ? hj3Var.f12894a : oe9VarM8001a;
                if (og3Var != null) {
                    arrayList = new ArrayList();
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        xb1.m12045Y(arrayList, x11.m11796r(((og3) it.next()).f25343a));
                    }
                } else {
                    arrayList = hj3Var.f12898e;
                }
                list = arrayList;
                vf7 vf7Var = ng3Var.f23784c;
                if (vf7Var == null || (list2 = vf7Var.f37008a) == null) {
                    list2 = hj3Var.f12899f;
                }
            } while (!mg8Var.m7179k(value, hj3.m4570a(hj3Var, oe9Var, ng3Var.f23786e, list, list2, og3Var == null && hj3Var.f12894a == null, false, false, false, false, null, null, null, null, 32646)));
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m2944b(long j) {
        long jM2948g = m2948g();
        if (j > Long.MAX_VALUE - jM2948g) {
            return Long.MAX_VALUE;
        }
        return jM2948g + j;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2945c(String str) {
        return z14.m12812k(this.f7812c.mo240b(), str) && z14.m12812k(((hj3) this.f7829t.getValue()).f12896c, this.f7822m.mo240b());
    }

    /* JADX INFO: renamed from: e */
    public final void m2946e() {
        oe9 oe9Var;
        String str;
        Object value;
        mg8 mg8Var = this.f7829t;
        hj3 hj3Var = (hj3) mg8Var.getValue();
        String str2 = (String) this.f7812c.mo240b();
        if (str2 == null || (oe9Var = hj3Var.f12894a) == null || (str = oe9Var.f25271j) == null) {
            return;
        }
        if (nl8.m7654p0(str)) {
            str = null;
        }
        if (str == null || !this.f7795C || this.f7807O || !z14.m12812k(hj3Var.f12895b, str2) || hj3Var.f12900g || hj3Var.f12901h || hj3Var.f12904k) {
            return;
        }
        xf8 xf8Var = this.f7831v;
        if ((xf8Var == null || !xf8Var.mo892g()) && z14.m12812k(oe9Var.f25267f, "ready")) {
            long jM2948g = m2948g();
            long j = this.f7801I;
            if (jM2948g < j) {
                m2942o(this, j - m2948g(), str, false, 4);
                return;
            }
            String str3 = str;
            ox5 ox5Var = new ox5(oe9Var.f25264c, str3);
            if (this.f7797E.contains(ox5Var)) {
                return;
            }
            long j2 = this.f7793A;
            do {
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, hj3.m4570a((hj3) value, null, null, null, null, false, false, false, false, true, null, null, null, null, 23551)));
            this.f7831v = e65.m2776G(this.f7810a, null, null, new C0160e8(this, str3, j2, str2, oe9Var, ox5Var, null, (byte) 2), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m2947f(w73 w73Var, y73 y73Var, pn1 pn1Var) {
        cj3 cj3Var;
        w73 w73Var2;
        qq7 qq7Var;
        if (pn1Var instanceof cj3) {
            cj3Var = (cj3) pn1Var;
            int i = cj3Var.f4393q;
            if ((i & Integer.MIN_VALUE) != 0) {
                cj3Var.f4393q = i - Integer.MIN_VALUE;
            } else {
                cj3Var = new cj3(this, pn1Var);
            }
        } else {
            cj3Var = new cj3(this, pn1Var);
        }
        Object objMo37c = cj3Var.f4391o;
        int i2 = cj3Var.f4393q;
        w73 w73Var3 = this.f7828s;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objMo37c);
            cj3Var.f4388l = w73Var;
            cj3Var.f4389m = y73Var;
            cj3Var.f4393q = 1;
            objMo37c = y73Var.mo37c(cj3Var);
            if (objMo37c != ap1Var) {
            }
        }
        if (i2 == 1) {
            y73Var = cj3Var.f4389m;
            w73Var = cj3Var.f4388l;
            yy4.m12769w(objMo37c);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    yy4.m12769w(objMo37c);
                    return objMo37c;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qq7Var = cj3Var.f4390n;
            y73Var = cj3Var.f4389m;
            w73Var2 = cj3Var.f4388l;
            yy4.m12769w(objMo37c);
        }
        if (this.f7795C || !((Boolean) w73Var3.mo240b()).booleanValue() || !((Boolean) w73Var2.mo240b()).booleanValue()) {
            return qq7Var;
        }
        cj3Var.f4388l = null;
        cj3Var.f4389m = null;
        cj3Var.f4390n = null;
        cj3Var.f4393q = 3;
        Object objMo37c2 = y73Var.mo37c(cj3Var);
        return objMo37c2 == ap1Var ? ap1Var : objMo37c2;
        qq7 qq7Var2 = (qq7) objMo37c;
        if (!z14.m12812k(qq7Var2, new nq7(qk5.f28926i)) || !this.f7795C || !((Boolean) w73Var3.mo240b()).booleanValue() || !((Boolean) w73Var.mo240b()).booleanValue()) {
            return qq7Var2;
        }
        Long l = new Long(1000L);
        cj3Var.f4388l = w73Var;
        cj3Var.f4389m = y73Var;
        cj3Var.f4390n = qq7Var2;
        cj3Var.f4393q = 2;
        if (this.f7819j.mo5o(l, cj3Var) != ap1Var) {
            w73Var2 = w73Var;
            qq7Var = qq7Var2;
            if (this.f7795C) {
            }
            return qq7Var;
        }
    }

    /* JADX INFO: renamed from: g */
    public final long m2948g() {
        vi3 vi3Var = this.f7820k;
        return vi3Var != null ? ((Number) vi3Var.mo240b()).longValue() : re2.m9258d(yy8.m12773a(this.f7796D));
    }

    /* JADX INFO: renamed from: h */
    public final qh3 m2949h() {
        Iterator it = ((hj3) this.f7829t.getValue()).f12898e.iterator();
        while (it.hasNext()) {
            qh3 qh3Var = ((yi3) it.next()).f41909a.f16242g;
            if (qh3Var != null) {
                return qh3Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m2950i() {
        ng3 ng3Var = (ng3) this.f7821l.mo240b();
        w73 w73Var = this.f7826q;
        w73 w73Var2 = this.f7825p;
        if (ng3Var != null) {
            return ng3Var.m7498d(((Number) w73Var2.mo240b()).longValue(), (String) w73Var.mo240b());
        }
        qh3 qh3VarM2949h = m2949h();
        if (qh3VarM2949h != null) {
            return ((Number) w73Var2.mo240b()).longValue() < qh3VarM2949h.f28813f && z14.m12812k(w73Var.mo240b(), qh3VarM2949h.f28810c);
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final void m2951j(boolean z) {
        mg8 mg8Var;
        Object value;
        Long l;
        String str = (String) this.f7812c.mo240b();
        if (str != null) {
            m2957q(str);
            xf8 xf8Var = this.f7832w;
            if (xf8Var == null || !xf8Var.mo892g()) {
                w73 w73Var = this.f7821l;
                if (!z) {
                    ng3 ng3Var = (ng3) w73Var.mo240b();
                    if (ng3Var != null) {
                        long jM2948g = m2948g();
                        if (!ng3Var.f23788g && ng3Var.f23784c != null && (l = ng3Var.f23785d) != null) {
                            long jLongValue = l.longValue();
                            if (jM2948g >= jLongValue && jM2948g - jLongValue < 45000) {
                                return;
                            }
                        }
                    } else {
                        Long l2 = this.f7804L;
                        if (l2 != null) {
                            if (m2948g() - l2.longValue() < 45000) {
                                return;
                            }
                        }
                    }
                }
                if (m2948g() < this.f7802J) {
                    return;
                }
                long j = this.f7794B + 1;
                this.f7794B = j;
                ng3 ng3Var2 = (ng3) w73Var.mo240b();
                this.f7806N = ng3Var2 != null ? ng3Var2.f23790i : 0L;
                this.f7809Q = false;
                do {
                    mg8Var = this.f7829t;
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, hj3.m4570a((hj3) value, null, null, null, null, false, false, false, true, false, null, null, null, null, 28159)));
                this.f7832w = e65.m2776G(this.f7810a, null, null, new C0082c5(this, j, str, (nn1) null, (byte) 11), 3);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m2952k() {
        Long l;
        long jLongValue;
        og3 og3Var;
        Long l2 = this.f7798F;
        if (l2 != null) {
            long jLongValue2 = l2.longValue() - m2948g();
            m2955n(jLongValue2 >= 0 ? jLongValue2 : 0L, this.f7799G, this.f7800H);
            return;
        }
        oe9 oe9Var = ((hj3) this.f7829t.getValue()).f12894a;
        if (oe9Var != null) {
            if ((z14.m12812k(oe9Var.f25267f, "preparing") || oe9Var.f25268g) && (l = oe9Var.f25269h) != null) {
                long jLongValue3 = l.longValue();
                ng3 ng3Var = (ng3) this.f7821l.mo240b();
                if (ng3Var == null || (og3Var = (og3) xb1.m12068s0(ng3Var.f23783b)) == null) {
                    Long l3 = this.f7803K;
                    jLongValue = l3 != null ? l3.longValue() : m2948g();
                } else {
                    jLongValue = og3Var.f25345c;
                }
                if (jLongValue3 < 1000) {
                    jLongValue3 = 1000;
                }
                long jM2948g = jLongValue3 - (m2948g() - jLongValue);
                m2942o(this, jM2948g < 0 ? 0L : jM2948g, null, false, 6);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m2953l(oe9 oe9Var) {
        Long l;
        if ((z14.m12812k(oe9Var.f25267f, "preparing") || oe9Var.f25268g) && (l = oe9Var.f25269h) != null) {
            long jLongValue = l.longValue();
            m2942o(this, jLongValue < 1000 ? 1000L : jLongValue, null, false, 6);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m2954m() {
        qh3 qh3VarM2949h;
        long jM7754m;
        xf8 xf8Var = this.f7834y;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f7834y = null;
        if (this.f7795C) {
            vi3 vi3Var = this.f7812c;
            if (vi3Var.mo240b() == null || (qh3VarM2949h = m2949h()) == null) {
                return;
            }
            long jLongValue = ((Number) this.f7825p.mo240b()).longValue();
            xf8 xf8Var2 = this.f7830u;
            if (xf8Var2 != null && xf8Var2.mo892g()) {
                jM7754m = 60000;
            } else if (m2950i()) {
                jM7754m = nv4.m7754m(qh3VarM2949h.f28813f - jLongValue, 1L, 60000L);
            } else {
                long j = this.f7835z - jLongValue;
                jM7754m = 0;
                if (j >= 0) {
                    jM7754m = j;
                }
            }
            this.f7834y = e65.m2776G(this.f7810a, null, null, new C0081c4(this, jM7754m, (String) vi3Var.mo240b(), this.f7793A, (nn1) null, (byte) 4), 3);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m2955n(long j, String str, boolean z) {
        this.f7798F = Long.valueOf(m2944b(j));
        this.f7799G = str;
        this.f7800H = z;
        xf8 xf8Var = this.f7833x;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        if (this.f7795C) {
            this.f7833x = e65.m2776G(this.f7810a, null, null, new dj3(this, j, (String) this.f7812c.mo240b(), this.f7793A, str, z, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6  */
    /* JADX INFO: renamed from: p */
    public final void m2956p(boolean z) {
        oe9 oe9Var;
        String str;
        oe9 oe9Var2;
        boolean zM7497c;
        Long l;
        boolean z2 = this.f7795C;
        vi3 vi3Var = this.f7812c;
        mg8 mg8Var = this.f7829t;
        if (z2 == z && z14.m12812k(((hj3) mg8Var.getValue()).f12895b, vi3Var.mo240b()) && z14.m12812k(((hj3) mg8Var.getValue()).f12896c, this.f7822m.mo240b())) {
            return;
        }
        this.f7795C = z;
        if (!z) {
            xf8 xf8Var = this.f7833x;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            this.f7833x = null;
            xf8 xf8Var2 = this.f7834y;
            if (xf8Var2 != null) {
                xf8Var2.mo895i(null);
            }
            this.f7834y = null;
            return;
        }
        String str2 = (String) vi3Var.mo240b();
        m2957q(str2);
        if (str2 == null) {
            return;
        }
        m2943a();
        w73 w73Var = this.f7821l;
        ng3 ng3Var = (ng3) w73Var.mo240b();
        if (((hj3) mg8Var.getValue()).f12894a == null || (ng3Var != null && ng3Var.f23787f)) {
            oe9Var = ((hj3) mg8Var.getValue()).f12894a;
            if (oe9Var != null) {
                str = oe9Var.f25267f;
            } else {
                str = null;
            }
            if (z14.m12812k(str, "preparing")) {
                oe9Var2 = ((hj3) mg8Var.getValue()).f12894a;
                if ((oe9Var2 != null ? oe9Var2.f25269h : null) != null) {
                    m2952k();
                } else {
                    m2941d(this, false, false, false, 6);
                }
            } else {
                m2941d(this, false, false, false, 6);
            }
        } else {
            ng3 ng3Var2 = (ng3) w73Var.mo240b();
            if (ng3Var2 != null) {
                zM7497c = ng3Var2.m7497c(m2948g());
            } else {
                oe9 oe9Var3 = ((hj3) mg8Var.getValue()).f12894a;
                if (!z14.m12812k(oe9Var3 != null ? oe9Var3.f25267f : null, "ready") || (l = this.f7803K) == null) {
                    zM7497c = false;
                } else if (m2948g() - l.longValue() < 900000) {
                    zM7497c = true;
                } else {
                    zM7497c = false;
                }
            }
            if (!zM7497c) {
                oe9Var = ((hj3) mg8Var.getValue()).f12894a;
                if (oe9Var != null) {
                    str = oe9Var.f25267f;
                } else {
                    str = null;
                }
                if (z14.m12812k(str, "preparing")) {
                    m2941d(this, false, false, false, 6);
                } else {
                    oe9Var2 = ((hj3) mg8Var.getValue()).f12894a;
                    if ((oe9Var2 != null ? oe9Var2.f25269h : null) != null) {
                        m2952k();
                    } else {
                        m2941d(this, false, false, false, 6);
                    }
                }
            } else if (m2950i()) {
                m2952k();
            } else {
                m2941d(this, false, true, false, 4);
            }
        }
        m2954m();
        m2951j(false);
    }

    /* JADX INFO: renamed from: q */
    public final void m2957q(String str) {
        String str2 = (String) this.f7822m.mo240b();
        mg8 mg8Var = this.f7829t;
        if (z14.m12812k(((hj3) mg8Var.getValue()).f12895b, str) && z14.m12812k(((hj3) mg8Var.getValue()).f12896c, str2) && str != null) {
            return;
        }
        this.f7793A++;
        this.f7794B++;
        xf8 xf8Var = this.f7830u;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = this.f7831v;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        xf8 xf8Var3 = this.f7832w;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
        xf8 xf8Var4 = this.f7833x;
        if (xf8Var4 != null) {
            xf8Var4.mo895i(null);
        }
        xf8 xf8Var5 = this.f7834y;
        if (xf8Var5 != null) {
            xf8Var5.mo895i(null);
        }
        this.f7834y = null;
        this.f7835z = 0L;
        this.f7797E.clear();
        this.f7798F = null;
        this.f7799G = null;
        this.f7800H = false;
        this.f7801I = 0L;
        this.f7802J = 0L;
        this.f7803K = null;
        this.f7804L = null;
        this.f7808P = false;
        this.f7809Q = false;
        this.f7805M = -1L;
        this.f7806N = -1L;
        this.f7807O = false;
        mg8Var.m7181m(null, new hj3(str, str2, str != null, str == null ? jd4.m5641b(mc4.f21341J2, new Object[0]) : null, 30649));
    }
}
