package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xh8 {

    /* JADX INFO: renamed from: a */
    public final db1 f40318a;

    /* JADX INFO: renamed from: b */
    public final tz6 f40319b;

    /* JADX INFO: renamed from: c */
    public final tz6 f40320c;

    /* JADX INFO: renamed from: d */
    public final b18 f40321d;

    /* JADX INFO: renamed from: e */
    public final C0934z5 f40322e;

    /* JADX INFO: renamed from: f */
    public final zh8 f40323f;

    /* JADX INFO: renamed from: g */
    public final zh8 f40324g;

    /* JADX INFO: renamed from: h */
    public final mg8 f40325h;

    /* JADX INFO: renamed from: i */
    public final se7 f40326i;

    /* JADX INFO: renamed from: j */
    public uh8 f40327j;

    /* JADX INFO: renamed from: k */
    public long f40328k;

    /* JADX INFO: renamed from: l */
    public long f40329l;

    /* JADX INFO: renamed from: m */
    public xf8 f40330m;

    /* JADX INFO: renamed from: n */
    public xf8 f40331n;

    /* JADX INFO: renamed from: o */
    public xf8 f40332o;

    /* JADX INFO: renamed from: p */
    public xf8 f40333p;

    /* JADX INFO: renamed from: q */
    public uh8 f40334q;

    /* JADX INFO: renamed from: r */
    public eb0 f40335r;

    /* JADX INFO: renamed from: s */
    public boolean f40336s;

    /* JADX INFO: renamed from: t */
    public boolean f40337t;

    /* JADX INFO: renamed from: u */
    public boolean f40338u;

    public xh8(db1 db1Var, tz6 tz6Var, tz6 tz6Var2, b18 b18Var, C0934z5 c0934z5, zh8 zh8Var, zh8 zh8Var2) {
        this.f40318a = db1Var;
        this.f40319b = tz6Var;
        this.f40320c = tz6Var2;
        this.f40321d = b18Var;
        this.f40322e = c0934z5;
        this.f40323f = zh8Var;
        this.f40324g = zh8Var2;
        mg8 mg8VarM51e = a25.m51e(new yh8(127, null));
        this.f40325h = mg8VarM51e;
        this.f40326i = ni0.m7572t(mg8VarM51e);
    }

    /* JADX INFO: renamed from: b */
    public static void m12165b(xh8 xh8Var, qq7 qq7Var, boolean z, boolean z2, int i) {
        Object value;
        yh8 yh8Var;
        String strM5641b;
        Object value2;
        yh8 yh8Var2;
        n90 n90Var;
        Object next;
        ih8 ih8Var;
        boolean z3 = (i & 2) != 0 ? false : z;
        boolean z4 = (i & 4) != 0 ? false : z2;
        mg8 mg8Var = xh8Var.f40325h;
        if (!(qq7Var instanceof pq7)) {
            if (!(qq7Var instanceof nq7)) {
                fr2.m3615n();
                return;
            }
            if (!z3 || ((yh8) mg8Var.getValue()).f41890c == null) {
                eb0 eb0Var = (eb0) ((nq7) qq7Var).f24238a;
                xh8Var.f40335r = eb0Var;
                do {
                    value = mg8Var.getValue();
                    yh8Var = (yh8) value;
                    int iOrdinal = eb0Var.ordinal();
                    if (iOrdinal == 0) {
                        strM5641b = jd4.m5641b(mc4.f21746k3, new Object[0]);
                    } else if (iOrdinal == 1) {
                        strM5641b = jd4.m5641b(mc4.f21235C1, new Object[0]);
                    } else {
                        if (iOrdinal != 2) {
                            fr2.m3615n();
                            return;
                        }
                        strM5641b = jd4.m5641b(mc4.f21327I3, new Object[0]);
                    }
                } while (!mg8Var.m7179k(value, yh8.m12639a(yh8Var, false, false, null, null, false, strM5641b, null, 78)));
                return;
            }
            return;
        }
        if (z4 && ((nb0) ((pq7) qq7Var).f27693a).f23492a.f23444b > 0) {
            xh8Var.f40336s = true;
        }
        nb0 nb0Var = (nb0) ((pq7) qq7Var).f27693a;
        if (nb0Var.f23492a.f23444b == 0) {
            xh8Var.f40336s = false;
        }
        boolean z5 = z3 && xh8Var.f40335r != eb0.f7406i;
        if (!z5) {
            xh8Var.f40335r = null;
        }
        do {
            value2 = mg8Var.getValue();
            yh8Var2 = (yh8) value2;
            n90Var = nb0Var.f23492a;
            Iterator it = ih8.f14599l.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!z14.m12812k(((ih8) next).m5105a(), nb0Var.f23493b));
            ih8Var = (ih8) next;
            if (ih8Var == null) {
                ih8Var = ih8.GB15;
            }
        } while (!mg8Var.m7179k(value2, yh8.m12639a(yh8Var2, false, false, n90Var, ih8Var, false, z5 ? yh8Var2.f41893f : null, xh8Var.f40336s ? jd4.m5641b(mc4.f21785ma, new Object[0]) : null, 2)));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12166a(uh8 uh8Var, long j) {
        if (this.f40338u || !z14.m12812k(this.f40327j, uh8Var) || this.f40328k != j) {
            return false;
        }
        if (z14.m12812k(m12172h(), uh8Var)) {
            return true;
        }
        m12168d();
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m12167c() {
        this.f40329l++;
        xf8 xf8Var = this.f40330m;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f40330m = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m12168d() {
        m12171g();
        this.f40327j = null;
        this.f40325h.m7181m(null, new yh8(94, jd4.m5641b(mc4.f21425Ob, new Object[0])));
    }

    /* JADX INFO: renamed from: e */
    public final void m12169e() {
        xh8 xh8Var;
        if (this.f40338u) {
            return;
        }
        uh8 uh8VarM12172h = m12172h();
        if (uh8VarM12172h == null) {
            m12168d();
            return;
        }
        boolean zM12812k = z14.m12812k(this.f40327j, uh8VarM12172h);
        mg8 mg8Var = this.f40325h;
        if (!zM12812k) {
            m12171g();
            this.f40327j = uh8VarM12172h;
            mg8Var.m7181m(null, new yh8(127, null));
        }
        if (((yh8) mg8Var.getValue()).f41892e) {
            m12173i();
            return;
        }
        if (z14.m12812k(this.f40334q, uh8VarM12172h)) {
            xh8Var = this;
        } else {
            this.f40334q = uh8VarM12172h;
            xh8Var = this;
            xf8 xf8VarM2776G = e65.m2776G(xh8Var.f40318a, null, cp1.f4895j, new vh8(xh8Var, uh8VarM12172h, this.f40328k, null, (byte) 0), 1);
            xh8Var.f40332o = xf8VarM2776G;
            xf8VarM2776G.start();
        }
        xh8Var.m12174j(uh8VarM12172h, false);
        xh8Var.m12173i();
    }

    /* JADX INFO: renamed from: f */
    public final void m12170f(y73 y73Var, boolean z) {
        Object value;
        uh8 uh8Var = this.f40327j;
        if (uh8Var != null) {
            long j = this.f40328k;
            if (m12166a(uh8Var, j)) {
                mg8 mg8Var = this.f40325h;
                if (((yh8) mg8Var.getValue()).f41892e) {
                    return;
                }
                m12167c();
                this.f40335r = null;
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, yh8.m12639a((yh8) value, false, false, null, null, true, null, null, 79)));
                xf8 xf8VarM2776G = e65.m2776G(this.f40318a, null, cp1.f4895j, new C0792vb(this, uh8Var, j, y73Var, z, (nn1) null), 1);
                this.f40331n = xf8VarM2776G;
                xf8VarM2776G.start();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12171g() {
        this.f40328k++;
        m12167c();
        int i = 0;
        ArrayList arrayListM9055G = r00.m9055G(new p34[]{this.f40331n, this.f40332o, this.f40333p});
        this.f40331n = null;
        this.f40332o = null;
        this.f40333p = null;
        this.f40334q = null;
        this.f40335r = null;
        this.f40336s = false;
        int size = arrayListM9055G.size();
        while (i < size) {
            Object obj = arrayListM9055G.get(i);
            i++;
            ((p34) obj).mo895i(null);
        }
    }

    /* JADX INFO: renamed from: h */
    public final uh8 m12172h() {
        String str = (String) this.f40323f.mo240b();
        if (str != null) {
            return new uh8(((Number) this.f40324g.mo240b()).longValue(), str);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final void m12173i() {
        uh8 uh8Var;
        if (!this.f40337t || this.f40338u) {
            return;
        }
        xf8 xf8Var = this.f40333p;
        if ((xf8Var == null || !xf8Var.mo892g()) && (uh8Var = this.f40327j) != null) {
            xf8 xf8VarM2776G = e65.m2776G(this.f40318a, null, cp1.f4895j, new vh8(this, uh8Var, this.f40328k, null, (byte) 1), 1);
            this.f40333p = xf8VarM2776G;
            xf8VarM2776G.start();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12174j(uh8 uh8Var, boolean z) {
        Object value;
        yh8 yh8Var;
        mg8 mg8Var = this.f40325h;
        if (((yh8) mg8Var.getValue()).f41892e) {
            return;
        }
        m12167c();
        long j = this.f40328k;
        long j2 = this.f40329l;
        if (!z) {
            this.f40335r = null;
            do {
                value = mg8Var.getValue();
                yh8Var = (yh8) value;
            } while (!mg8Var.m7179k(value, yh8.m12639a(yh8Var, yh8Var.f41890c == null, false, null, null, false, null, null, 94)));
        }
        xf8 xf8VarM2776G = e65.m2776G(this.f40318a, null, cp1.f4895j, new wh8(this, uh8Var, j, j2, z, null), 1);
        this.f40330m = xf8VarM2776G;
        xf8VarM2776G.start();
    }
}
