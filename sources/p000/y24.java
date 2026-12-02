package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y24 {

    /* JADX INFO: renamed from: a */
    public final db1 f41191a;

    /* JADX INFO: renamed from: b */
    public final y36 f41192b;

    /* JADX INFO: renamed from: c */
    public final d54 f41193c;

    /* JADX INFO: renamed from: d */
    public final C0887xw f41194d;

    /* JADX INFO: renamed from: e */
    public final io5 f41195e;

    /* JADX INFO: renamed from: f */
    public final C0056bf f41196f;

    /* JADX INFO: renamed from: g */
    public final g84 f41197g;

    /* JADX INFO: renamed from: h */
    public final g84 f41198h;

    /* JADX INFO: renamed from: i */
    public final zh6 f41199i;

    /* JADX INFO: renamed from: j */
    public final zh6 f41200j;

    /* JADX INFO: renamed from: k */
    public final d54 f41201k;

    /* JADX INFO: renamed from: l */
    public final mg8 f41202l;

    /* JADX INFO: renamed from: m */
    public final se7 f41203m;

    /* JADX INFO: renamed from: n */
    public ox5 f41204n;

    /* JADX INFO: renamed from: o */
    public long f41205o;

    /* JADX INFO: renamed from: p */
    public long f41206p;

    /* JADX INFO: renamed from: q */
    public int f41207q;

    /* JADX INFO: renamed from: r */
    public int f41208r;

    /* JADX INFO: renamed from: s */
    public xf8 f41209s;

    /* JADX INFO: renamed from: t */
    public xf8 f41210t;

    /* JADX INFO: renamed from: u */
    public xf8 f41211u;

    /* JADX INFO: renamed from: v */
    public xf8 f41212v;

    /* JADX INFO: renamed from: w */
    public final LinkedHashMap f41213w;

    public y24(db1 db1Var, y36 y36Var, d54 d54Var, C0887xw c0887xw, io5 io5Var, C0056bf c0056bf, g84 g84Var, g84 g84Var2, zh6 zh6Var, zh6 zh6Var2, d54 d54Var2) {
        this.f41191a = db1Var;
        this.f41192b = y36Var;
        this.f41193c = d54Var;
        this.f41194d = c0887xw;
        this.f41195e = io5Var;
        this.f41196f = c0056bf;
        this.f41197g = g84Var;
        this.f41198h = g84Var2;
        this.f41199i = zh6Var;
        this.f41200j = zh6Var2;
        this.f41201k = d54Var2;
        mg8 mg8VarM51e = a25.m51e(new z24(null, null, null, null, 4194303));
        this.f41202l = mg8VarM51e;
        this.f41203m = ni0.m7572t(mg8VarM51e);
        this.f41213w = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12399a(long j) {
        return j == this.f41205o && m12402d();
    }

    /* JADX INFO: renamed from: b */
    public final void m12400b() {
        this.f41205o++;
        this.f41206p++;
        xf8 xf8Var = this.f41209s;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = this.f41210t;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        xf8 xf8Var3 = this.f41211u;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
        xf8 xf8Var4 = this.f41212v;
        if (xf8Var4 != null) {
            xf8Var4.mo895i(null);
        }
        LinkedHashMap linkedHashMap = this.f41213w;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((p34) it.next()).mo895i(null);
        }
        linkedHashMap.clear();
    }

    /* JADX INFO: renamed from: c */
    public final void m12401c() {
        m12400b();
        this.f41204n = null;
        this.f41207q = 0;
        this.f41208r = 0;
        this.f41202l.m7181m(null, new z24(null, null, null, null, 4194047));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12402d() {
        ox5 ox5Var = this.f41204n;
        if (ox5Var != null) {
            if ((ox5Var != null ? (String) ox5Var.f26456i : null) != null && z14.m12812k(ox5Var, m12408j())) {
                return true;
            }
        }
        m12407i();
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m12403e(uk5 uk5Var) {
        mg8 mg8Var;
        Object value;
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            m12407i();
            return;
        }
        do {
            mg8Var = this.f41202l;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, z24.m12867b((z24) value, null, null, null, null, null, null, null, false, false, false, false, yb4.m12585o(uk5Var, jd4.m5641b(mc4.f21841q2, new Object[0])), null, null, null, null, null, false, null, null, 4189951)));
    }

    /* JADX INFO: renamed from: f */
    public final void m12404f(String str) {
        str.getClass();
        mg8 mg8Var = this.f41202l;
        z24 z24Var = (z24) mg8Var.getValue();
        boolean z = str.equals(z24Var.f42740a) && z14.m12812k(this.f41204n, m12408j()) && !z24Var.f42754o;
        if (!z || (!z24Var.f42748i && z24Var.f42746g.isEmpty() && z24Var.f42757r.isEmpty() && !z24Var.f42759t && z24Var.f42760u == null)) {
            Set set = z24Var.f42745f;
            if (!z) {
                set = null;
            }
            if (set == null) {
                set = co2.f4694i;
            }
            Set set2 = set;
            String str2 = z24Var.f42741b;
            if (!z) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            String str4 = z24Var.f42756q;
            if (!z) {
                str4 = null;
            }
            m12401c();
            this.f41204n = m12408j();
            String str5 = str4;
            long j = this.f41205o;
            mg8Var.m7181m(null, new z24(str, str3, set2, null, 4194268));
            if (!nl8.m7654p0(str)) {
                ox5 ox5Var = this.f41204n;
                if ((ox5Var != null ? (String) ox5Var.f26456i : null) != null) {
                    this.f41209s = e65.m2776G(this.f41191a, null, null, new o72(this, j, str, str5, null), 3);
                    return;
                }
            }
            m12407i();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12405g(int i, uk5 uk5Var) {
        mg8 mg8Var;
        Object value;
        z24 z24Var;
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            m12407i();
            return;
        }
        String strM12585o = yb4.m12585o(uk5Var, jd4.m5641b(mc4.f21841q2, new Object[0]));
        do {
            mg8Var = this.f41202l;
            value = mg8Var.getValue();
            z24Var = (z24) value;
        } while (!mg8Var.m7179k(value, z24.m12867b(z24Var, null, null, null, null, null, null, null, false, false, false, false, (i == 1 || z24Var.m12869c().isEmpty()) ? strM12585o : null, i > 1 ? strM12585o : null, null, null, null, null, false, null, null, 4181247)));
    }

    /* JADX INFO: renamed from: h */
    public final void m12406h(int i) {
        Object value;
        long j = this.f41205o;
        long j2 = this.f41206p;
        mg8 mg8Var = this.f41202l;
        String string = nl8.m7639L0(((z24) mg8Var.getValue()).f42741b).toString();
        if (string.length() <= 0) {
            string = null;
        }
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, z24.m12867b((z24) value, null, null, null, null, null, null, null, i == 1, i > 1, false, false, null, null, null, null, null, null, false, null, null, 4181247)));
        this.f41210t = e65.m2776G(this.f41191a, null, null, new w10(this, i, string, j, j2, null), 3);
    }

    /* JADX INFO: renamed from: i */
    public final void m12407i() {
        mg8 mg8Var = this.f41202l;
        String str = ((z24) mg8Var.getValue()).f42740a;
        m12400b();
        mg8Var.m7181m(null, new z24(str, null, null, yb4.m12585o(sk5.f32500i, ""), 4173566));
    }

    /* JADX INFO: renamed from: j */
    public final ox5 m12408j() {
        return new ox5(this.f41197g.f10697j.m5004m(), this.f41198h.mo240b());
    }
}
