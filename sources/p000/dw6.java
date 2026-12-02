package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dw6 {

    /* JADX INFO: renamed from: u */
    public static final long[] f6785u = {1000, 2000, 4000, 8000, 12000, 16000};

    /* JADX INFO: renamed from: a */
    public final zo1 f6786a;

    /* JADX INFO: renamed from: b */
    public final se7 f6787b;

    /* JADX INFO: renamed from: c */
    public final w52 f6788c;

    /* JADX INFO: renamed from: d */
    public final w52 f6789d;

    /* JADX INFO: renamed from: e */
    public final jx1 f6790e;

    /* JADX INFO: renamed from: f */
    public final v44 f6791f;

    /* JADX INFO: renamed from: g */
    public final mg8 f6792g;

    /* JADX INFO: renamed from: h */
    public final se7 f6793h;

    /* JADX INFO: renamed from: i */
    public t07 f6794i;

    /* JADX INFO: renamed from: j */
    public boolean f6795j;

    /* JADX INFO: renamed from: k */
    public boolean f6796k;

    /* JADX INFO: renamed from: l */
    public boolean f6797l;

    /* JADX INFO: renamed from: m */
    public boolean f6798m;

    /* JADX INFO: renamed from: n */
    public long f6799n;

    /* JADX INFO: renamed from: o */
    public xf8 f6800o;

    /* JADX INFO: renamed from: p */
    public final f11 f6801p;

    /* JADX INFO: renamed from: q */
    public xf8 f6802q;

    /* JADX INFO: renamed from: r */
    public final xf5 f6803r;

    /* JADX INFO: renamed from: s */
    public final LinkedHashMap f6804s;

    /* JADX INFO: renamed from: t */
    public final LinkedHashMap f6805t;

    public dw6(zo1 zo1Var, se7 se7Var, w52 w52Var, w52 w52Var2, jx1 jx1Var, v44 v44Var) {
        this.f6786a = zo1Var;
        this.f6787b = se7Var;
        this.f6788c = w52Var;
        this.f6789d = w52Var2;
        this.f6790e = jx1Var;
        this.f6791f = v44Var;
        mg8 mg8VarM51e = a25.m51e(new wv6());
        this.f6792g = mg8VarM51e;
        this.f6793h = ni0.m7572t(mg8VarM51e);
        this.f6794i = (t07) se7Var.f32186i.getValue();
        this.f6801p = fy5.m3814c(-1, 6, null);
        this.f6803r = new xf5();
        this.f6804s = new LinkedHashMap();
        this.f6805t = new LinkedHashMap();
        e65.m2776G(zo1Var, null, null, new yv6(this, null, (byte) 0), 3);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m2581f(dw6 dw6Var, long j, t07 t07Var) {
        return dw6Var.f6795j && dw6Var.f6799n == j && z14.m12812k(dw6Var.f6787b.f32186i.getValue(), t07Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m2582a() {
        t07 t07Var;
        uw6 uw6Var = ((wv6) this.f6792g.getValue()).f39344a;
        if (uw6Var == null || (t07Var = (t07) this.f6787b.f32186i.getValue()) == null) {
            return;
        }
        nn1 nn1Var = null;
        t07 t07Var2 = z14.m12812k(t07Var.f33186c, uw6Var.f36224a) ? t07Var : null;
        if (t07Var2 != null) {
            String str = t07Var2.f33186c;
            LinkedHashMap linkedHashMap = this.f6805t;
            Long l = (Long) linkedHashMap.get(str);
            long jLongValue = l != null ? l.longValue() : 0L;
            long j = uw6Var.f36225b;
            if (jLongValue < j) {
                linkedHashMap.put(str, Long.valueOf(j));
                this.f6802q = e65.m2776G(this.f6786a, null, null, new cd0((Object) this, (Object) t07Var2, (Object) uw6Var, nn1Var, (byte) 4), 3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2583b() {
        this.f6796k = false;
        mg8 mg8Var = this.f6792g;
        mg8Var.m7181m(null, wv6.m11681a((wv6) mg8Var.getValue(), null, pz6.f28157i, false, null, 29));
    }

    /* JADX INFO: renamed from: c */
    public final void m2584c() {
        if (this.f6787b.f32186i.getValue() == null) {
            return;
        }
        this.f6796k = true;
        if (this.f6795j) {
            mg8 mg8Var = this.f6792g;
            mg8Var.m7181m(null, wv6.m11681a((wv6) mg8Var.getValue(), null, pz6.f28158j, false, null, 29));
        }
        m2586e();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m2585d(String str, pn1 pn1Var) {
        aw6 aw6Var;
        String str2;
        LinkedHashMap linkedHashMap;
        if (pn1Var instanceof aw6) {
            aw6Var = (aw6) pn1Var;
            int i = aw6Var.f1779q;
            if ((i & Integer.MIN_VALUE) != 0) {
                aw6Var.f1779q = i - Integer.MIN_VALUE;
            } else {
                aw6Var = new aw6(this, pn1Var);
            }
        } else {
            aw6Var = new aw6(this, pn1Var);
        }
        Object objM5890a = aw6Var.f1777o;
        int i2 = aw6Var.f1779q;
        LinkedHashMap linkedHashMap2 = this.f6804s;
        if (i2 == 0) {
            yy4.m12769w(objM5890a);
            if (!linkedHashMap2.containsKey(str)) {
                aw6Var.f1774l = str;
                aw6Var.f1775m = linkedHashMap2;
                aw6Var.f1776n = str;
                aw6Var.f1779q = 1;
                objM5890a = this.f6790e.m5890a(str, aw6Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM5890a == ap1Var) {
                    return ap1Var;
                }
                str2 = str;
                linkedHashMap = linkedHashMap2;
            }
            return linkedHashMap2.get(str);
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = aw6Var.f1776n;
        linkedHashMap = aw6Var.f1775m;
        str2 = aw6Var.f1774l;
        yy4.m12769w(objM5890a);
        linkedHashMap.put(str, objM5890a);
        str = str2;
        return linkedHashMap2.get(str);
    }

    /* JADX INFO: renamed from: e */
    public final void m2586e() {
        t07 t07Var = (t07) this.f6787b.f32186i.getValue();
        if (t07Var != null) {
            t07 t07Var2 = !nl8.m7654p0(t07Var.f33184a) ? t07Var : null;
            if (t07Var2 == null || !this.f6795j) {
                return;
            }
            xf8 xf8Var = this.f6800o;
            if (xf8Var == null || !xf8Var.mo892g()) {
                while (!(this.f6801p.mo3264o() instanceof f81)) {
                }
                long j = 1 + this.f6799n;
                this.f6799n = j;
                xf8 xf8VarM2776G = e65.m2776G(this.f6786a, null, cp1.f4895j, new cw6(this, t07Var2, j, null), 1);
                this.f6800o = xf8VarM2776G;
                xf8VarM2776G.start();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m2587g(boolean z) {
        if (this.f6795j == z) {
            return;
        }
        this.f6795j = z;
        if (z) {
            m2586e();
            return;
        }
        this.f6799n++;
        xf8 xf8Var = this.f6800o;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f6800o = null;
        this.f6798m = false;
        mg8 mg8Var = this.f6792g;
        mg8Var.m7181m(null, wv6.m11681a((wv6) mg8Var.getValue(), null, null, false, null, 27));
    }
}
