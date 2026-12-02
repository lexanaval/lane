package p000;

import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ah7 {

    /* JADX INFO: renamed from: a */
    public final db1 f794a;

    /* JADX INFO: renamed from: b */
    public final w73 f795b;

    /* JADX INFO: renamed from: c */
    public final o83 f796c;

    /* JADX INFO: renamed from: d */
    public final n83 f797d;

    /* JADX INFO: renamed from: e */
    public final w73 f798e;

    /* JADX INFO: renamed from: f */
    public final w73 f799f;

    /* JADX INFO: renamed from: g */
    public final y73 f800g;

    /* JADX INFO: renamed from: h */
    public final w73 f801h;

    /* JADX INFO: renamed from: i */
    public final mg8 f802i;

    /* JADX INFO: renamed from: j */
    public final se7 f803j;

    /* JADX INFO: renamed from: k */
    public wg7 f804k;

    /* JADX INFO: renamed from: l */
    public long f805l;

    /* JADX INFO: renamed from: m */
    public xf8 f806m;

    /* JADX INFO: renamed from: n */
    public xf8 f807n;

    /* JADX INFO: renamed from: o */
    public vg7 f808o;

    /* JADX INFO: renamed from: p */
    public zg7 f809p;

    /* JADX INFO: renamed from: q */
    public long f810q;

    /* JADX INFO: renamed from: r */
    public final LinkedHashMap f811r;

    /* JADX INFO: renamed from: s */
    public boolean f812s;

    /* JADX INFO: renamed from: t */
    public boolean f813t;

    public ah7(db1 db1Var, w73 w73Var, o83 o83Var, n83 n83Var, w73 w73Var2, w73 w73Var3, y73 y73Var, w73 w73Var4) {
        this.f794a = db1Var;
        this.f795b = w73Var;
        this.f796c = o83Var;
        this.f797d = n83Var;
        this.f798e = w73Var2;
        this.f799f = w73Var3;
        this.f800g = y73Var;
        this.f801h = w73Var4;
        mg8 mg8VarM51e = a25.m51e(new lh7(null, null, false, 63));
        this.f802i = mg8VarM51e;
        this.f803j = ni0.m7572t(mg8VarM51e);
        this.f810q = Long.MIN_VALUE;
        this.f811r = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final void m297a(xg7 xg7Var, nh7 nh7Var) {
        LinkedHashMap linkedHashMap = this.f811r;
        linkedHashMap.remove(xg7Var);
        linkedHashMap.put(xg7Var, new yg7(nh7Var));
        while (linkedHashMap.size() > 128) {
            Set setKeySet = linkedHashMap.keySet();
            setKeySet.getClass();
            linkedHashMap.remove(xb1.m12057h0(setKeySet));
            this.f813t = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m298b() {
        m304h();
        this.f805l++;
        xf8 xf8Var = this.f807n;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f807n = null;
        xf8 xf8Var2 = this.f806m;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        this.f806m = null;
        this.f808o = null;
        this.f804k = null;
        this.f802i.m7181m(null, new lh7(null, null, false, 63));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m299c(wg7 wg7Var) {
        return z14.m12812k(this.f798e.mo240b(), wg7Var.f38716a) && ((Number) this.f799f.mo240b()).longValue() == wg7Var.f38717b && sd5.m9725K(wg7Var.f38718c, (kh7) this.f795b.mo240b());
    }

    /* JADX INFO: renamed from: d */
    public final yg7 m300d(kh7 kh7Var) {
        xg7 xg7Var = new xg7(kh7Var.f17906a, kh7Var.f17907b);
        LinkedHashMap linkedHashMap = this.f811r;
        yg7 yg7Var = (yg7) linkedHashMap.remove(xg7Var);
        if (yg7Var != null) {
            linkedHashMap.put(xg7Var, yg7Var);
            return yg7Var;
        }
        if (this.f813t) {
            return new yg7(null);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m301e() {
        m304h();
        wg7 wg7Var = this.f804k;
        if (wg7Var == null || m299c(wg7Var)) {
            return;
        }
        m298b();
    }

    /* JADX INFO: renamed from: f */
    public final void m302f(kh7 kh7Var) {
        m298b();
        String str = (String) this.f798e.mo240b();
        if (str == null || nl8.m7654p0(kh7Var.f17907b) || !sd5.m9725K(kh7Var, (kh7) this.f795b.mo240b())) {
            return;
        }
        wg7 wg7Var = new wg7(str, ((Number) this.f799f.mo240b()).longValue(), kh7Var);
        this.f804k = wg7Var;
        yg7 yg7VarM300d = m300d(kh7Var);
        this.f802i.m7181m(null, new lh7(kh7Var, yg7VarM300d != null ? yg7VarM300d.f41862a : null, yg7VarM300d == null || yg7VarM300d.f41862a != null, 28));
        if (yg7VarM300d != null || this.f812s) {
            return;
        }
        this.f807n = e65.m2776G(this.f794a, null, null, new C0758ue(this.f800g, this.f805l, this, wg7Var, ((Number) this.f801h.mo240b()).longValue(), (nn1) null), 3);
    }

    /* JADX INFO: renamed from: g */
    public final void m303g(vg7 vg7Var) {
        wg7 wg7Var = this.f804k;
        if (wg7Var == null) {
            return;
        }
        if (!m299c(wg7Var)) {
            m298b();
            return;
        }
        mg8 mg8Var = this.f802i;
        if (((lh7) mg8Var.getValue()).f19771c) {
            return;
        }
        xf8 xf8Var = this.f807n;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f807n = null;
        kh7 kh7Var = wg7Var.f38718c;
        this.f811r.remove(new xg7(kh7Var.f17906a, kh7Var.f17907b));
        this.f813t = false;
        vg7 vg7Var2 = vg7Var;
        this.f808o = vg7Var2;
        long j = this.f805l + 1;
        this.f805l = j;
        while (true) {
            Object value = mg8Var.getValue();
            if (mg8Var.m7179k(value, lh7.m6822a((lh7) value, null, true, null, false, true, 3))) {
                this.f806m = e65.m2776G(this.f794a, null, null, new C0631r(vg7Var2, this, wg7Var, j, (nn1) null, (byte) 9), 3);
                return;
            }
            vg7Var2 = vg7Var;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m304h() {
        String str = (String) this.f798e.mo240b();
        zg7 zg7Var = str != null ? new zg7(((Number) this.f799f.mo240b()).longValue(), str) : null;
        long jLongValue = ((Number) this.f801h.mo240b()).longValue();
        if (z14.m12812k(this.f809p, zg7Var) && this.f810q == jLongValue) {
            return;
        }
        this.f809p = zg7Var;
        this.f810q = jLongValue;
        this.f811r.clear();
        this.f812s = false;
        this.f813t = false;
    }
}
