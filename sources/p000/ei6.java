package p000;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ei6 {

    /* JADX INFO: renamed from: a */
    public final db1 f7765a;

    /* JADX INFO: renamed from: b */
    public final zh6 f7766b;

    /* JADX INFO: renamed from: c */
    public final zh6 f7767c;

    /* JADX INFO: renamed from: d */
    public final bt5 f7768d;

    /* JADX INFO: renamed from: e */
    public final gs6 f7769e;

    /* JADX INFO: renamed from: f */
    public final gs6 f7770f;

    /* JADX INFO: renamed from: g */
    public final mg8 f7771g;

    /* JADX INFO: renamed from: h */
    public final se7 f7772h;

    /* JADX INFO: renamed from: i */
    public jk4 f7773i;

    /* JADX INFO: renamed from: j */
    public boolean f7774j;

    /* JADX INFO: renamed from: k */
    public String f7775k;

    /* JADX INFO: renamed from: l */
    public final LinkedHashSet f7776l;

    /* JADX INFO: renamed from: m */
    public ox5 f7777m;

    /* JADX INFO: renamed from: n */
    public boolean f7778n;

    /* JADX INFO: renamed from: o */
    public ci6 f7779o;

    /* JADX INFO: renamed from: p */
    public ci6 f7780p;

    /* JADX INFO: renamed from: q */
    public long f7781q;

    /* JADX INFO: renamed from: r */
    public xf8 f7782r;

    public ei6(db1 db1Var, zh6 zh6Var, zh6 zh6Var2, bt5 bt5Var, gs6 gs6Var, gs6 gs6Var2) {
        this.f7765a = db1Var;
        this.f7766b = zh6Var;
        this.f7767c = zh6Var2;
        this.f7768d = bt5Var;
        this.f7769e = gs6Var;
        this.f7770f = gs6Var2;
        mg8 mg8VarM51e = a25.m51e(wn2.f38991i);
        this.f7771g = mg8VarM51e;
        this.f7772h = ni0.m7572t(mg8VarM51e);
        this.f7776l = new LinkedHashSet();
        this.f7777m = new ox5(gs6Var.mo240b(), gs6Var2.mo240b());
    }

    /* JADX INFO: renamed from: d */
    public static ci6 m2933d(jk4 jk4Var) {
        List list = jk4Var.f16364n;
        String str = jk4Var.f16357g;
        ArrayList arrayListM12074y0 = xb1.m12074y0(list, str);
        ArrayList arrayList = new ArrayList();
        int size = arrayListM12074y0.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListM12074y0.get(i);
            i++;
            if (!nl8.m7654p0((String) obj)) {
                arrayList.add(obj);
            }
        }
        Set setM12046Y0 = xb1.m12046Y0(arrayList);
        String str2 = jk4Var.f16351a;
        if (str2 == null) {
            str2 = "";
        }
        if (jk4Var.f16365o == lk4.f19989j && !nl8.m7654p0(str)) {
            gk4 gk4Var = jk4Var.f16366p;
            if (gk4Var.f11328f || gk4Var.f11330h || gk4Var.f11331i || gk4Var.f11323a || setM12046Y0.size() > 1) {
                z = true;
            }
        }
        return new ci6(str2, str, setM12046Y0, z);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2934a(long j, ox5 ox5Var, String str) {
        return j == this.f7781q && z14.m12812k(ox5Var, new ox5(this.f7769e.mo240b(), this.f7770f.mo240b())) && z14.m12812k(this.f7775k, str) && !this.f7774j;
    }

    /* JADX INFO: renamed from: b */
    public final void m2935b() {
        this.f7781q++;
        xf8 xf8Var = this.f7782r;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f7782r = null;
    }

    /* JADX INFO: renamed from: c */
    public final void m2936c() {
        m2935b();
        this.f7773i = null;
        this.f7775k = null;
        this.f7776l.clear();
        this.f7779o = null;
        this.f7780p = null;
        this.f7778n = false;
        mg8 mg8Var = this.f7771g;
        mg8Var.getClass();
        mg8Var.m7181m(null, wn2.f38991i);
    }

    /* JADX INFO: renamed from: e */
    public final void m2937e() {
        ox5 ox5Var = new ox5(this.f7769e.mo240b(), this.f7770f.mo240b());
        if (ox5Var.equals(this.f7777m)) {
            return;
        }
        m2936c();
        this.f7777m = ox5Var;
    }

    /* JADX INFO: renamed from: f */
    public final void m2938f() {
        jk4 jk4Var = this.f7773i;
        if (jk4Var != null) {
            ci6 ci6VarM2933d = m2933d(jk4Var);
            if (!z14.m12812k(this.f7775k, ci6VarM2933d.f4364a) || this.f7774j || this.f7777m.f26456i == null || !ci6VarM2933d.f4367d) {
                return;
            }
            if (!this.f7778n && ci6VarM2933d.f4366c.size() <= 1) {
                re9 re9Var = jk4Var.f16363m;
                if (re9Var == null || !z14.m12812k(re9Var.f30389g, jk4Var.f16357g)) {
                    re9Var = null;
                }
                List listM13007G = zl5.m13007G(re9Var);
                mg8 mg8Var = this.f7771g;
                mg8Var.getClass();
                mg8Var.m7181m(null, listM13007G);
                this.f7779o = ci6VarM2933d;
                return;
            }
            xf8 xf8Var = this.f7782r;
            if (xf8Var == null || !xf8Var.mo892g()) {
                if (!z14.m12812k(this.f7779o, ci6VarM2933d) || this.f7778n) {
                    boolean z = this.f7778n;
                    long j = this.f7781q + 1;
                    this.f7781q = j;
                    xf8 xf8VarM2776G = e65.m2776G(this.f7765a, null, cp1.f4895j, new di6(jk4Var, z, this, ci6VarM2933d, j, this.f7777m, null), 1);
                    this.f7782r = xf8VarM2776G;
                    xf8VarM2776G.start();
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m2939g(jk4 jk4Var, boolean z, boolean z2) {
        m2937e();
        jk4 jk4Var2 = this.f7773i;
        ci6 ci6VarM2933d = jk4Var2 != null ? m2933d(jk4Var2) : null;
        ci6 ci6VarM2933d2 = jk4Var != null ? m2933d(jk4Var) : null;
        boolean z3 = this.f7774j && !z && ci6VarM2933d2 != null && z14.m12812k(this.f7775k, ci6VarM2933d2.f4364a);
        boolean z4 = (!z2 || ci6VarM2933d2 == null || z14.m12812k(this.f7780p, ci6VarM2933d2) || this.f7778n) ? false : true;
        boolean z5 = (z14.m12812k(ci6VarM2933d, ci6VarM2933d2) && this.f7774j == z) ? false : true;
        if (!z2 && ci6VarM2933d2 != null) {
            this.f7780p = ci6VarM2933d2;
            if (!z14.m12812k(ci6VarM2933d, ci6VarM2933d2)) {
                this.f7778n = false;
            }
        }
        this.f7773i = jk4Var;
        this.f7774j = z;
        if (z3 || z4) {
            this.f7778n = true;
        }
        if (z5 || z4 || z3) {
            m2935b();
            this.f7779o = null;
            if (!z14.m12812k(ci6VarM2933d != null ? ci6VarM2933d.f4364a : null, jk4Var != null ? jk4Var.f16351a : null)) {
                mg8 mg8Var = this.f7771g;
                mg8Var.getClass();
                mg8Var.m7181m(null, wn2.f38991i);
            }
            m2938f();
        }
    }
}
