package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y57 {

    /* JADX INFO: renamed from: a */
    public final db1 f41352a;

    /* JADX INFO: renamed from: b */
    public final se7 f41353b;

    /* JADX INFO: renamed from: c */
    public final q84 f41354c;

    /* JADX INFO: renamed from: d */
    public final d53 f41355d;

    /* JADX INFO: renamed from: e */
    public final zh6 f41356e;

    /* JADX INFO: renamed from: f */
    public final sn0 f41357f;

    /* JADX INFO: renamed from: g */
    public final w73 f41358g;

    /* JADX INFO: renamed from: h */
    public final mg8 f41359h;

    /* JADX INFO: renamed from: i */
    public final se7 f41360i;

    /* JADX INFO: renamed from: j */
    public t07 f41361j;

    /* JADX INFO: renamed from: k */
    public long f41362k;

    /* JADX INFO: renamed from: l */
    public e57 f41363l;

    /* JADX INFO: renamed from: m */
    public long f41364m;

    /* JADX INFO: renamed from: n */
    public String f41365n;

    /* JADX INFO: renamed from: o */
    public boolean f41366o;

    /* JADX INFO: renamed from: p */
    public xf8 f41367p;

    /* JADX INFO: renamed from: q */
    public xf8 f41368q;

    /* JADX INFO: renamed from: r */
    public xf8 f41369r;

    /* JADX INFO: renamed from: s */
    public c67 f41370s;

    /* JADX INFO: renamed from: t */
    public boolean f41371t;

    /* JADX INFO: renamed from: u */
    public boolean f41372u;

    /* JADX INFO: renamed from: v */
    public final xf8 f41373v;

    public y57(db1 db1Var, se7 se7Var, q84 q84Var, d53 d53Var, zh6 zh6Var, sn0 sn0Var) {
        ct6 ct6Var = new ct6((byte) 19);
        this.f41352a = db1Var;
        this.f41353b = se7Var;
        this.f41354c = q84Var;
        this.f41355d = d53Var;
        this.f41356e = zh6Var;
        this.f41357f = sn0Var;
        this.f41358g = ct6Var;
        mg8 mg8VarM51e = a25.m51e(new z57(1048575, null));
        this.f41359h = mg8VarM51e;
        this.f41360i = ni0.m7572t(mg8VarM51e);
        this.f41361j = (t07) se7Var.f32186i.getValue();
        this.f41373v = e65.m2776G(db1Var, null, null, new w05(this, null, (byte) 14), 3);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12436a() {
        mg8 mg8Var = this.f41359h;
        if (((z57) mg8Var.getValue()).f42932b) {
            return true;
        }
        f57 f57Var = ((z57) mg8Var.getValue()).f42939i;
        f57 f57Var2 = f57.f8850i;
        if (f57Var == f57Var2) {
            return false;
        }
        z57 z57Var = (z57) mg8Var.getValue();
        if (f57Var == f57.f8852k) {
            f57Var2 = f57.f8851j;
        }
        mg8Var.m7181m(null, z57.m12890a(z57Var, false, false, null, null, null, false, null, null, f57Var2, 0, "", null, false, false, null, null, false, false, false, false, 1047295));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m12437b(z57 z57Var) {
        this.f41370s = null;
        boolean z = false;
        this.f41371t = false;
        e57 e57Var = this.f41363l;
        if (e57Var != null && (!z14.m12812k(e57Var.f7154d, z57Var.f42937g) || !z14.m12812k(e57Var.f7155e, z57Var.f42938h))) {
            z = true;
        }
        z57 z57VarM12890a = z57.m12890a(z57Var, false, false, null, null, null, false, null, null, null, 0, null, null, false, false, null, null, z, false, false, false, 819199);
        mg8 mg8Var = this.f41359h;
        mg8Var.getClass();
        mg8Var.m7181m(null, z57VarM12890a);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12438c(long j, t07 t07Var) {
        return j == this.f41362k && t07Var != null && t07Var.equals(this.f41361j) && t07Var.equals(this.f41353b.f32186i.getValue());
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12439d() {
        t07 t07Var;
        if (this.f41363l == null || (t07Var = this.f41361j) == null || !t07Var.equals(this.f41353b.f32186i.getValue())) {
            return false;
        }
        mg8 mg8Var = this.f41359h;
        return (((z57) mg8Var.getValue()).f42931a || ((z57) mg8Var.getValue()).f42932b || nl8.m7654p0(((z57) mg8Var.getValue()).f42933c)) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m12440e() {
        boolean z = this.f41364m > ((Number) this.f41358g.mo240b()).longValue();
        mg8 mg8Var = this.f41359h;
        if (((z57) mg8Var.getValue()).f42936f != z) {
            mg8Var.m7181m(null, z57.m12890a((z57) mg8Var.getValue(), false, false, null, null, null, z, null, null, null, 0, null, null, false, false, null, null, false, false, false, false, 1048543));
        }
        return z;
    }

    /* JADX INFO: renamed from: f */
    public final void m12441f(boolean z) {
        t07 t07Var;
        xf8 xf8Var = this.f41367p;
        if ((xf8Var == null || !xf8Var.mo892g()) && (t07Var = this.f41361j) != null) {
            long j = this.f41362k;
            mg8 mg8Var = this.f41359h;
            mg8Var.m7181m(null, z57.m12890a((z57) mg8Var.getValue(), true, false, null, null, null, false, null, null, null, 0, null, null, false, false, null, null, false, false, false, false, 1015806));
            this.f41367p = e65.m2776G(this.f41352a, null, null, new C0684se(this, j, t07Var, z, null), 3);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12442g() {
        if (m12439d()) {
            xf8 xf8Var = this.f41368q;
            if (xf8Var == null || !xf8Var.mo892g()) {
                long j = this.f41362k;
                t07 t07Var = this.f41361j;
                String str = this.f41365n;
                this.f41366o = true;
                mg8 mg8Var = this.f41359h;
                mg8Var.m7181m(null, z57.m12890a((z57) mg8Var.getValue(), false, false, null, null, null, false, null, null, null, 0, null, null, true, false, null, null, false, false, false, false, 1028095));
                this.f41368q = e65.m2776G(this.f41352a, null, null, new C0572pe(this, str, j, t07Var, (nn1) null, (byte) 18), 3);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m12443h(t07 t07Var) {
        this.f41362k++;
        xf8 xf8Var = this.f41367p;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = this.f41368q;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        xf8 xf8Var3 = this.f41369r;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
        this.f41361j = t07Var;
        this.f41363l = null;
        this.f41370s = null;
        this.f41366o = false;
        this.f41365n = null;
        this.f41364m = 0L;
        this.f41371t = false;
        this.f41372u = false;
        z57 z57Var = new z57(1048575, null);
        mg8 mg8Var = this.f41359h;
        mg8Var.getClass();
        mg8Var.m7181m(null, z57Var);
    }

    /* JADX INFO: renamed from: i */
    public final void m12444i() {
        c67 c67Var;
        vp0 vp0Var;
        if (m12439d()) {
            mg8 mg8Var = this.f41359h;
            if (((z57) mg8Var.getValue()).m12891b()) {
                if (!((z57) mg8Var.getValue()).f42950t) {
                    mg8Var.m7181m(null, z57.m12890a((z57) mg8Var.getValue(), false, false, null, null, null, false, null, null, null, 0, null, null, false, false, null, jd4.m5641b(mc4.f21742je, new Object[0]), false, false, false, false, 1015807));
                    return;
                }
                if (this.f41372u) {
                    mg8Var.m7181m(null, z57.m12890a((z57) mg8Var.getValue(), false, false, null, null, null, false, null, null, null, 0, null, null, false, false, null, jd4.m5641b(mc4.f21573Y9, new Object[0]), false, false, false, false, 1015807));
                    return;
                }
                z57 z57Var = (z57) mg8Var.getValue();
                e57 e57Var = this.f41363l;
                if (e57Var != null) {
                    if (!m12440e()) {
                        ch0 ch0Var = z57Var.f42937g;
                        if (ch0Var.f4273a != eh0.f7672m || ch0Var.equals(e57Var.f7154d)) {
                            List<wg0> list = z57Var.f42938h;
                            if (list == null || !list.isEmpty()) {
                                for (wg0 wg0Var : list) {
                                    List list2 = e57Var.f7155e;
                                    if (list2 == null || !list2.isEmpty()) {
                                        Iterator it = list2.iterator();
                                        do {
                                            if (it.hasNext()) {
                                            }
                                        } while (!z14.m12812k((wg0) it.next(), wg0Var));
                                    }
                                }
                            }
                        }
                        m12445j();
                        return;
                    }
                    c67 c67Var2 = this.f41370s;
                    if (c67Var2 == null) {
                        ch0 ch0Var2 = z57Var.f42937g;
                        List<wg0> list3 = z57Var.f42938h;
                        ArrayList arrayList = new ArrayList(yb1.m12566V(list3, 10));
                        for (wg0 wg0Var2 : list3) {
                            int i = wg0Var2.f38650a;
                            qg0 qg0Var = wg0Var2.f38651b;
                            yp0 yp0Var = wg0Var2.f38652c;
                            arrayList.add(new zg0(i, qg0Var, (yp0Var == null || (vp0Var = yp0Var.f42175a) == null) ? null : vp0Var.f37393a, wg0Var2.f38653d));
                        }
                        c67Var = new c67(ch0Var2, arrayList, e57Var.f7152b, f95.m3330B().toString());
                    } else {
                        c67Var = c67Var2;
                    }
                    this.f41370s = c67Var;
                    long j = this.f41362k;
                    t07 t07Var = this.f41361j;
                    mg8Var.m7181m(null, z57.m12890a(z57Var, false, true, null, null, null, false, null, null, null, 0, null, null, false, false, null, null, false, false, false, false, 1015805));
                    this.f41369r = e65.m2776G(this.f41352a, null, null, new C0572pe(this, c67Var, j, t07Var, (nn1) null, (byte) 19), 3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12445j() {
        mg8 mg8Var = this.f41359h;
        mg8Var.m7181m(null, z57.m12890a((z57) mg8Var.getValue(), false, false, null, null, null, false, null, null, null, 0, null, null, false, false, null, null, false, false, true, false, 786431));
    }
}
