package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class em6 {

    /* JADX INFO: renamed from: a */
    public final db1 f7983a;

    /* JADX INFO: renamed from: b */
    public final y36 f7984b;

    /* JADX INFO: renamed from: c */
    public final zh6 f7985c;

    /* JADX INFO: renamed from: d */
    public final C0887xw f7986d;

    /* JADX INFO: renamed from: e */
    public final C0056bf f7987e;

    /* JADX INFO: renamed from: f */
    public final C0056bf f7988f;

    /* JADX INFO: renamed from: g */
    public final g84 f7989g;

    /* JADX INFO: renamed from: h */
    public final g84 f7990h;

    /* JADX INFO: renamed from: i */
    public final zh6 f7991i;

    /* JADX INFO: renamed from: j */
    public final zh6 f7992j;

    /* JADX INFO: renamed from: k */
    public final mg8 f7993k;

    /* JADX INFO: renamed from: l */
    public final se7 f7994l;

    /* JADX INFO: renamed from: m */
    public ox5 f7995m;

    /* JADX INFO: renamed from: n */
    public long f7996n;

    /* JADX INFO: renamed from: o */
    public xf8 f7997o;

    /* JADX INFO: renamed from: p */
    public xf8 f7998p;

    /* JADX INFO: renamed from: q */
    public final LinkedHashMap f7999q;

    public em6(db1 db1Var, y36 y36Var, zh6 zh6Var, C0887xw c0887xw, C0056bf c0056bf, C0056bf c0056bf2, g84 g84Var, g84 g84Var2, zh6 zh6Var2, zh6 zh6Var3) {
        this.f7983a = db1Var;
        this.f7984b = y36Var;
        this.f7985c = zh6Var;
        this.f7986d = c0887xw;
        this.f7987e = c0056bf;
        this.f7988f = c0056bf2;
        this.f7989g = g84Var;
        this.f7990h = g84Var2;
        this.f7991i = zh6Var2;
        this.f7992j = zh6Var3;
        mg8 mg8VarM51e = a25.m51e(new fm6(32767, null, null));
        this.f7993k = mg8VarM51e;
        this.f7994l = ni0.m7572t(mg8VarM51e);
        this.f7999q = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3020a(long j) {
        return j == this.f7996n && m3022c();
    }

    /* JADX INFO: renamed from: b */
    public final void m3021b() {
        this.f7996n++;
        xf8 xf8Var = this.f7997o;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = this.f7998p;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        LinkedHashMap linkedHashMap = this.f7999q;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((p34) it.next()).mo895i(null);
        }
        linkedHashMap.clear();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3022c() {
        ox5 ox5Var = this.f7995m;
        if (ox5Var != null) {
            if ((ox5Var != null ? (String) ox5Var.f26456i : null) != null && z14.m12812k(ox5Var, m3027h())) {
                return true;
            }
        }
        m3026g();
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m3023d(uk5 uk5Var) {
        Object value;
        Object value2;
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            m3026g();
            return;
        }
        boolean z = uk5Var instanceof pk5;
        mg8 mg8Var = this.f7993k;
        if (!z || !zl5.m13005E(403, 404).contains(Integer.valueOf(((pk5) uk5Var).f27406i))) {
            do {
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, fm6.m3580c((fm6) value, null, null, null, false, false, null, yb4.m12585o(uk5Var, jd4.m5641b(mc4.f21873s2, new Object[0])), null, false, null, null, null, null, 32623)));
        } else {
            do {
                value2 = mg8Var.getValue();
            } while (!mg8Var.m7179k(value2, fm6.m3580c((fm6) value2, null, null, wn2.f38991i, false, false, null, yb4.m12585o(uk5Var, jd4.m5641b(mc4.f21873s2, new Object[0])), null, false, null, null, null, null, 32609)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009f  */
    /* JADX WARN: Type inference failed for: r14v0, types: [cp1, qo1] */
    /* JADX INFO: renamed from: e */
    public final void m3024e(String str) {
        String str2;
        fm6 fm6Var;
        str.getClass();
        mg8 mg8Var = this.f7993k;
        fm6 fm6Var2 = (fm6) mg8Var.getValue();
        if (str.equals(fm6Var2.f9601a) && z14.m12812k(this.f7995m, m3027h()) && (fm6Var2.f9605e || fm6Var2.f9606f || !fm6Var2.f9607g.isEmpty() || !fm6Var2.f9613m.isEmpty())) {
            return;
        }
        boolean zM12812k = z14.m12812k(this.f7995m, m3027h());
        m3021b();
        this.f7995m = m3027h();
        long j = this.f7996n;
        if (!str.equals(fm6Var2.f9601a) || !zM12812k || fm6Var2.f9610j || fm6Var2.f9611k) {
            str2 = null;
            fm6Var = new fm6(32766, str, null);
        } else {
            ox5 ox5Var = this.f7995m;
            if ((ox5Var != null ? (String) ox5Var.f26456i : null) != null) {
                str2 = null;
                fm6Var = fm6.m3580c(fm6Var2, null, null, null, true, false, null, null, xn2.f40641i, false, null, null, null, null, 32367);
            } else {
                str2 = null;
                fm6Var = new fm6(32766, str, null);
            }
        }
        mg8Var.m7181m(str2, fm6Var);
        if (!nl8.m7654p0(str)) {
            ox5 ox5Var2 = this.f7995m;
            if ((ox5Var2 != null ? (String) ox5Var2.f26456i : str2) != null) {
                ?? r14 = str2;
                this.f7997o = e65.m2776G(this.f7983a, r14, r14, new zm4(this, j, str, (nn1) null), 3);
                return;
            }
        }
        m3026g();
    }

    /* JADX INFO: renamed from: f */
    public final void m3025f() {
        m3024e(((fm6) this.f7993k.getValue()).f9601a);
    }

    /* JADX INFO: renamed from: g */
    public final void m3026g() {
        mg8 mg8Var = this.f7993k;
        String str = ((fm6) mg8Var.getValue()).f9601a;
        m3021b();
        mg8Var.m7181m(null, new fm6(32110, str, yb4.m12585o(sk5.f32500i, "")));
    }

    /* JADX INFO: renamed from: h */
    public final ox5 m3027h() {
        return new ox5(this.f7989g.f10697j.m5004m(), this.f7990h.mo240b());
    }
}
