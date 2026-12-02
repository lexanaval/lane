package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i77 {

    /* JADX INFO: renamed from: a */
    public final db1 f14002a;

    /* JADX INFO: renamed from: b */
    public final r60 f14003b;

    /* JADX INFO: renamed from: c */
    public final q84 f14004c;

    /* JADX INFO: renamed from: d */
    public final C0056bf f14005d;

    /* JADX INFO: renamed from: e */
    public final h86 f14006e;

    /* JADX INFO: renamed from: f */
    public final g84 f14007f;

    /* JADX INFO: renamed from: g */
    public final k77 f14008g;

    /* JADX INFO: renamed from: h */
    public final mg8 f14009h;

    /* JADX INFO: renamed from: i */
    public final se7 f14010i;

    /* JADX INFO: renamed from: j */
    public g77 f14011j;

    /* JADX INFO: renamed from: k */
    public f77 f14012k;

    /* JADX INFO: renamed from: l */
    public String f14013l;

    /* JADX INFO: renamed from: m */
    public boolean f14014m;

    /* JADX INFO: renamed from: n */
    public boolean f14015n;

    /* JADX INFO: renamed from: o */
    public long f14016o;

    /* JADX INFO: renamed from: p */
    public long f14017p;

    /* JADX INFO: renamed from: q */
    public xf8 f14018q;

    /* JADX INFO: renamed from: r */
    public final LinkedHashMap f14019r;

    /* JADX INFO: renamed from: s */
    public int f14020s;

    /* JADX INFO: renamed from: t */
    public int f14021t;

    /* JADX INFO: renamed from: u */
    public long f14022u;

    /* JADX INFO: renamed from: v */
    public final LinkedHashMap f14023v;

    public i77(db1 db1Var, r60 r60Var, q84 q84Var, C0056bf c0056bf, h86 h86Var, g84 g84Var, k77 k77Var) {
        this.f14002a = db1Var;
        this.f14003b = r60Var;
        this.f14004c = q84Var;
        this.f14005d = c0056bf;
        this.f14006e = h86Var;
        this.f14007f = g84Var;
        this.f14008g = k77Var;
        mg8 mg8VarM51e = a25.m51e(new j77(null, false, null, 127));
        this.f14009h = mg8VarM51e;
        this.f14010i = ni0.m7572t(mg8VarM51e);
        this.f14019r = new LinkedHashMap();
        this.f14020s = 1;
        this.f14023v = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4899a(f77 f77Var, long j) {
        if (!this.f14015n && this.f14016o == j && z14.m12812k(this.f14012k, f77Var)) {
            return m4900b();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4900b() {
        if (this.f14012k != null && z14.m12812k(m4902d(), this.f14012k)) {
            return true;
        }
        m4903e();
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m4901c() {
        this.f14017p++;
        xf8 xf8Var = this.f14018q;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f14018q = null;
    }

    /* JADX INFO: renamed from: d */
    public final f77 m4902d() {
        String strM5004m = this.f14007f.f10697j.m5004m();
        if (strM5004m != null) {
            return new f77(((Number) this.f14008g.mo240b()).longValue(), strM5004m);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m4903e() {
        if (this.f14015n || z14.m12812k(m4902d(), this.f14012k)) {
            return;
        }
        m4907i(this.f14007f.f10697j.m5004m() == null ? sk5.f32500i : null);
        if (!this.f14014m || m4902d() == null) {
            return;
        }
        m4905g();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX INFO: renamed from: f */
    public final void m4904f(int i, uk5 uk5Var) {
        mg8 mg8Var;
        Object value;
        j77 j77Var;
        boolean z;
        uk5 uk5Var2;
        boolean z2;
        List list;
        uk5 uk5Var3;
        if (bz4.m1397k(uk5Var)) {
            m4907i(uk5Var);
            return;
        }
        do {
            mg8Var = this.f14009h;
            value = mg8Var.getValue();
            j77Var = (j77) value;
            boolean zM2824r = e72.m2824r(uk5Var);
            z = false;
            boolean z3 = zM2824r || i == 1 || j77Var.f15865b.isEmpty();
            uk5Var2 = null;
            if (zM2824r) {
                z2 = true;
            } else {
                if (i == 1) {
                    Set setM9108q0 = r00.m9108q0(new Integer[]{403, 404});
                    pk5 pk5Var = uk5Var instanceof pk5 ? (pk5) uk5Var : null;
                    if (xb1.m12051b0(setM9108q0, pk5Var != null ? Integer.valueOf(pk5Var.f27406i) : null)) {
                        z2 = true;
                    }
                }
                z2 = false;
            }
            list = z2 ? wn2.f38991i : j77Var.f15865b;
            if (!z2 && j77Var.f15868e) {
                z = true;
            }
            if (z3) {
                uk5Var3 = uk5Var;
            } else {
                uk5Var3 = null;
                uk5Var2 = uk5Var;
            }
        } while (!mg8Var.m7179k(value, j77.m5523a(j77Var, list, false, false, z, uk5Var3, uk5Var2, 1)));
    }

    /* JADX INFO: renamed from: g */
    public final void m4905g() {
        if (this.f14015n || !this.f14014m || this.f14011j == null) {
            return;
        }
        f77 f77VarM4902d = m4902d();
        if (f77VarM4902d == null) {
            m4907i(sk5.f32500i);
            return;
        }
        if (!z14.m12812k(this.f14012k, f77VarM4902d)) {
            m4907i(null);
        }
        this.f14012k = f77VarM4902d;
        m4906h(1);
    }

    /* JADX INFO: renamed from: h */
    public final void m4906h(int i) {
        g77 g77Var;
        f77 f77Var;
        Object value;
        j77 j77Var;
        Object value2;
        if (this.f14015n || !this.f14014m || !m4900b() || (g77Var = this.f14011j) == null || (f77Var = this.f14012k) == null) {
            return;
        }
        int length = g77Var.f10679a.length();
        mg8 mg8Var = this.f14009h;
        if (length == 0) {
            do {
                value2 = mg8Var.getValue();
            } while (!mg8Var.m7179k(value2, j77.m5523a((j77) value2, null, false, false, false, new rk5(jd4.m5641b(mc4.f21392M8, new Object[0])), null, 91)));
            return;
        }
        m4901c();
        long j = this.f14017p;
        long j2 = this.f14016o;
        do {
            value = mg8Var.getValue();
            j77Var = (j77) value;
        } while (!mg8Var.m7179k(value, j77.m5523a(j77Var, null, i == 1, i > 1 && !j77Var.f15865b.isEmpty(), false, null, null, 19)));
        xf8 xf8VarM2776G = e65.m2776G(this.f14002a, null, cp1.f4895j, new h77(this, f77Var, j2, j, i, g77Var, null), 1);
        this.f14018q = xf8VarM2776G;
        xf8VarM2776G.start();
    }

    /* JADX INFO: renamed from: i */
    public final void m4907i(uk5 uk5Var) {
        x67 x67Var;
        this.f14016o++;
        m4901c();
        LinkedHashMap linkedHashMap = this.f14019r;
        Iterator it = xb1.m12040T0(linkedHashMap.values()).iterator();
        while (it.hasNext()) {
            ((p34) it.next()).mo895i(null);
        }
        linkedHashMap.clear();
        this.f14012k = null;
        this.f14013l = null;
        this.f14020s = 1;
        this.f14021t = 0;
        this.f14022u = 0L;
        this.f14023v.clear();
        g77 g77Var = this.f14011j;
        if (g77Var == null || (x67Var = g77Var.f10680b) == null) {
            x67Var = x67.Followers;
        }
        this.f14009h.m7181m(null, new j77(x67Var, false, uk5Var, 90));
    }

    /* JADX INFO: renamed from: j */
    public final void m4908j(String str, y73 y73Var) {
        mg8 mg8Var;
        Object value;
        j77 j77Var;
        ArrayList arrayList;
        do {
            mg8Var = this.f14009h;
            value = mg8Var.getValue();
            j77Var = (j77) value;
            List<w67> list = j77Var.f15865b;
            arrayList = new ArrayList(yb1.m12566V(list, 10));
            for (w67 w67Var : list) {
                if (w67Var.f38296a.equals(str)) {
                    w67Var = (w67) y73Var.mo37c(w67Var);
                }
                arrayList.add(w67Var);
            }
        } while (!mg8Var.m7179k(value, j77.m5523a(j77Var, arrayList, false, false, false, null, null, 125)));
    }
}
