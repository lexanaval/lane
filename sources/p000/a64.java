package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class a64 implements h54, eo2, zi1 {

    /* JADX INFO: renamed from: i */
    public final ArrayList f244i;

    /* JADX INFO: renamed from: j */
    public final e44 f245j;

    /* JADX INFO: renamed from: k */
    public final y73 f246k;

    /* JADX INFO: renamed from: l */
    public final m44 f247l;

    /* JADX INFO: renamed from: m */
    public String f248m;

    /* JADX INFO: renamed from: n */
    public String f249n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ byte f250o;

    /* JADX INFO: renamed from: p */
    public Object f251p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a64(e44 e44Var, y73 y73Var, byte b) {
        this(e44Var, y73Var, 0);
        this.f250o = b;
        e44Var.getClass();
        switch (b) {
            case 1:
                this(e44Var, y73Var, 0);
                this.f251p = new LinkedHashMap();
                break;
            case 2:
                this(e44Var, y73Var, 0);
                this.f251p = new ArrayList();
                break;
            default:
                this.f244i.add("primitive");
                break;
        }
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: A */
    public final void mo133A(int i) {
        String str = (String) m144L();
        str.getClass();
        mo145M(c54.m1586b(Integer.valueOf(i)), str);
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: B */
    public final void mo134B(g48 g48Var, int i, a74 a74Var, Object obj) {
        switch (this.f250o) {
            case 1:
                g48Var.getClass();
                a74Var.getClass();
                if (obj != null || this.f247l.f20836e) {
                    m160o(g48Var, i, a74Var, obj);
                }
                break;
            default:
                m160o(g48Var, i, a74Var, obj);
                break;
        }
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: C */
    public final void mo135C(long j) {
        String str = (String) m144L();
        str.getClass();
        mo145M(c54.m1586b(Long.valueOf(j)), str);
    }

    @Override // p000.h54
    /* JADX INFO: renamed from: D */
    public final void mo136D(b54 b54Var) {
        if (this.f248m == null || (b54Var instanceof u54)) {
            mo152g(f54.f8843a, b54Var);
        } else {
            rq4.m9406x(b54Var, this.f249n);
            throw null;
        }
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: E */
    public final eo2 mo137E(n37 n37Var, int i) {
        return m141I(m143K(n37Var, i), n37Var.mo537j(i));
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: F */
    public final void mo138F(String str) {
        str.getClass();
        String str2 = (String) m144L();
        str2.getClass();
        mo145M(c54.m1587c(str), str2);
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: G */
    public final void mo139G(g48 g48Var, int i, float f) {
        g48Var.getClass();
        m140H(f, m143K(g48Var, i));
    }

    /* JADX INFO: renamed from: H */
    public final void m140H(float f, Object obj) {
        String str = (String) obj;
        str.getClass();
        mo145M(c54.m1586b(Float.valueOf(f)), str);
        if (!this.f247l.f20839h && Math.abs(f) > Float.MAX_VALUE) {
            throw z14.m12808f(Float.valueOf(f), str);
        }
    }

    /* JADX INFO: renamed from: I */
    public final eo2 m141I(Object obj, g48 g48Var) {
        String str = (String) obj;
        str.getClass();
        g48Var.getClass();
        if (wi8.m11533a(g48Var)) {
            return new C0929z0(this, str);
        }
        if (g48Var.mo3929h() && g48Var.equals(c54.f3730a)) {
            return new C0929z0(this, str, g48Var);
        }
        this.f244i.add(str);
        return this;
    }

    /* JADX INFO: renamed from: J */
    public b54 mo142J() {
        switch (this.f250o) {
            case 0:
                b54 b54Var = (b54) this.f251p;
                if (b54Var != null) {
                    return b54Var;
                }
                fr2.m3618q("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
                return null;
            case 1:
                return new u54((LinkedHashMap) this.f251p);
            default:
                return new g44((ArrayList) this.f251p);
        }
    }

    /* JADX INFO: renamed from: K */
    public final String m143K(g48 g48Var, int i) {
        String strValueOf;
        g48Var.getClass();
        byte b = this.f250o;
        g48Var.getClass();
        switch (b) {
            case 2:
                strValueOf = String.valueOf(i);
                break;
            default:
                e44 e44Var = this.f245j;
                e44Var.getClass();
                ld0.m6739G(e44Var, g48Var);
                strValueOf = g48Var.mo3928g(i);
                break;
        }
        strValueOf.getClass();
        return strValueOf;
    }

    /* JADX INFO: renamed from: L */
    public final Object m144L() {
        ArrayList arrayList = this.f244i;
        if (!arrayList.isEmpty()) {
            return arrayList.remove(arrayList.size() - 1);
        }
        px7.m8574k("No tag in stack for requested element");
        return null;
    }

    /* JADX INFO: renamed from: M */
    public void mo145M(b54 b54Var, String str) {
        byte b = this.f250o;
        str.getClass();
        b54Var.getClass();
        switch (b) {
            case 0:
                if (str != "primitive") {
                    fr2.m3618q("This output can only consume primitives with 'primitive' tag");
                } else if (((b54) this.f251p) != null) {
                    fr2.m3618q("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
                } else {
                    this.f251p = b54Var;
                    this.f246k.mo37c(b54Var);
                }
                break;
            case 1:
                ((LinkedHashMap) this.f251p).put(str, b54Var);
                break;
            default:
                ((ArrayList) this.f251p).add(Integer.parseInt(str), b54Var);
                break;
        }
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: a */
    public final void mo146a(g48 g48Var) {
        g48Var.getClass();
        if (!this.f244i.isEmpty()) {
            m144L();
        }
        this.f246k.mo37c(mo142J());
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: b */
    public final de7 mo147b() {
        return this.f245j.f7102b;
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: c */
    public final zi1 mo148c(g48 g48Var) {
        a64 a64Var;
        g48Var.getClass();
        y73 m41Var = xb1.m12068s0(this.f244i) == null ? this.f246k : new m41(this, (byte) 2);
        yy4 yy4VarMo536e = g48Var.mo536e();
        boolean zM12812k = z14.m12812k(yy4VarMo536e, wl8.f38940e);
        e44 e44Var = this.f245j;
        if (zM12812k || (yy4VarMo536e instanceof xt6)) {
            a64Var = new a64(e44Var, m41Var, (byte) 2);
        } else if (z14.m12812k(yy4VarMo536e, wl8.f38941f)) {
            g48 g48VarM12543u = y95.m12543u(g48Var.mo537j(0), e44Var.f7102b);
            yy4 yy4VarMo536e2 = g48VarM12543u.mo536e();
            if ((yy4VarMo536e2 instanceof p37) || z14.m12812k(yy4VarMo536e2, k48.f17304d)) {
                i64 i64Var = new i64(e44Var, m41Var, (byte) 1);
                i64Var.f13830r = true;
                a64Var = i64Var;
            } else {
                if (!e44Var.f7101a.f20835d) {
                    throw z14.m12809g(g48VarM12543u);
                }
                a64Var = new a64(e44Var, m41Var, (byte) 2);
            }
        } else {
            a64Var = new a64(e44Var, m41Var, (byte) 1);
        }
        String str = this.f248m;
        if (str != null) {
            if (a64Var instanceof i64) {
                i64 i64Var2 = (i64) a64Var;
                i64Var2.mo145M(c54.m1587c(str), "key");
                String strMo3220a = this.f249n;
                if (strMo3220a == null) {
                    strMo3220a = g48Var.mo3220a();
                }
                i64Var2.mo145M(c54.m1587c(strMo3220a), "value");
            } else {
                String strMo3220a2 = this.f249n;
                if (strMo3220a2 == null) {
                    strMo3220a2 = g48Var.mo3220a();
                }
                a64Var.mo145M(c54.m1587c(strMo3220a2), str);
            }
            this.f248m = null;
            this.f249n = null;
        }
        return a64Var;
    }

    @Override // p000.h54
    /* JADX INFO: renamed from: d */
    public final e44 mo149d() {
        return this.f245j;
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: e */
    public final void mo150e() {
        String str = (String) xb1.m12068s0(this.f244i);
        if (str == null) {
            this.f246k.mo37c(r54.INSTANCE);
        } else {
            mo145M(r54.INSTANCE, str);
        }
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: f */
    public final boolean mo151f(g48 g48Var) {
        g48Var.getClass();
        return this.f247l.f20832a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    @Override // p000.eo2
    /* JADX INFO: renamed from: g */
    public final void mo152g(a74 a74Var, Object obj) {
        String strM9390h;
        a74 a74VarM2075k;
        a74Var.getClass();
        Object objM12068s0 = xb1.m12068s0(this.f244i);
        e44 e44Var = this.f245j;
        if (objM12068s0 == null) {
            g48 g48VarM12543u = y95.m12543u(a74Var.mo24e(), e44Var.f7102b);
            if ((g48VarM12543u.mo536e() instanceof p37) || g48VarM12543u.mo536e() == k48.f17304d) {
                new a64(e44Var, this.f246k, (byte) 0).mo152g(a74Var, obj);
                return;
            }
        }
        boolean z = a74Var instanceof AbstractC0411l1;
        o91 o91Var = e44Var.f7101a.f20841j;
        if (!z) {
            int iOrdinal = o91Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    yy4 yy4VarMo536e = a74Var.mo24e().mo536e();
                    strM9390h = (z14.m12812k(yy4VarMo536e, wl8.f38939d) || z14.m12812k(yy4VarMo536e, wl8.f38942g)) ? rq4.m9390h(e44Var, a74Var.mo24e()) : null;
                } else if (iOrdinal != 2) {
                    fr2.m3615n();
                    return;
                }
            }
        } else if (o91Var != o91.f25014i) {
        }
        if (z) {
            AbstractC0411l1 abstractC0411l1 = (AbstractC0411l1) a74Var;
            if (obj == null) {
                b85.m950t(abstractC0411l1.mo24e(), " should always be non-null. Please report issue to the kotlinx.serialization tracker.", "Value for serializer ");
                return;
            }
            a74VarM2075k = cr4.m2075k(abstractC0411l1, this, obj);
        } else {
            a74VarM2075k = a74Var;
        }
        if (strM9390h != null) {
            rq4.m9388f(e44Var, a74Var, a74VarM2075k, strM9390h);
            rq4.m9389g(a74VarM2075k.mo24e().mo536e());
            String strMo3220a = a74VarM2075k.mo24e().mo3220a();
            this.f248m = strM9390h;
            this.f249n = strMo3220a;
        }
        a74VarM2075k.mo23d(this, obj);
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: h */
    public final void mo153h(double d) {
        m167v(m144L(), d);
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: i */
    public final void mo154i(short s) {
        String str = (String) m144L();
        str.getClass();
        mo145M(c54.m1586b(Short.valueOf(s)), str);
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: j */
    public final void mo155j(g48 g48Var, int i, long j) {
        g48Var.getClass();
        mo145M(c54.m1586b(Long.valueOf(j)), m143K(g48Var, i));
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: k */
    public final void mo156k(byte b) {
        String str = (String) m144L();
        str.getClass();
        mo145M(c54.m1586b(Byte.valueOf(b)), str);
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: l */
    public final void mo157l(boolean z) {
        String str = (String) m144L();
        str.getClass();
        mo145M(c54.m1585a(Boolean.valueOf(z)), str);
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: m */
    public final eo2 mo158m(g48 g48Var) {
        g48Var.getClass();
        if (xb1.m12068s0(this.f244i) == null) {
            return new a64(this.f245j, this.f246k, (byte) 0).mo158m(g48Var);
        }
        if (this.f248m != null) {
            this.f249n = g48Var.mo3220a();
        }
        return m141I(m144L(), g48Var);
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: n */
    public final void mo159n(g48 g48Var, int i, boolean z) {
        g48Var.getClass();
        mo145M(c54.m1585a(Boolean.valueOf(z)), m143K(g48Var, i));
    }

    /* JADX INFO: renamed from: o */
    public final void m160o(g48 g48Var, int i, a74 a74Var, Object obj) {
        g48Var.getClass();
        a74Var.getClass();
        this.f244i.add(m143K(g48Var, i));
        if (a74Var.mo24e().mo3925c()) {
            mo152g(a74Var, obj);
        } else if (obj == null) {
            mo150e();
        } else {
            mo152g(a74Var, obj);
        }
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: p */
    public final void mo161p(g48 g48Var, int i, a74 a74Var, Object obj) {
        g48Var.getClass();
        a74Var.getClass();
        this.f244i.add(m143K(g48Var, i));
        mo152g(a74Var, obj);
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: q */
    public final void mo162q(float f) {
        m140H(f, m144L());
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: r */
    public final void mo163r(g48 g48Var, int i, double d) {
        g48Var.getClass();
        m167v(m143K(g48Var, i), d);
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: s */
    public final void mo164s(n37 n37Var, int i, byte b) {
        mo145M(c54.m1586b(Byte.valueOf(b)), m143K(n37Var, i));
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: t */
    public final void mo165t(char c) {
        String str = (String) m144L();
        str.getClass();
        mo145M(c54.m1587c(String.valueOf(c)), str);
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: u */
    public final void mo166u(g48 g48Var, int i) {
        g48Var.getClass();
        String str = (String) m144L();
        str.getClass();
        mo145M(c54.m1587c(g48Var.mo3928g(i)), str);
    }

    /* JADX INFO: renamed from: v */
    public final void m167v(Object obj, double d) {
        String str = (String) obj;
        str.getClass();
        mo145M(c54.m1586b(Double.valueOf(d)), str);
        if (!this.f247l.f20839h && Math.abs(d) > Double.MAX_VALUE) {
            throw z14.m12808f(Double.valueOf(d), str);
        }
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: w */
    public final void mo168w(n37 n37Var, int i, short s) {
        mo145M(c54.m1586b(Short.valueOf(s)), m143K(n37Var, i));
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: x */
    public final void mo169x(int i, int i2, g48 g48Var) {
        g48Var.getClass();
        mo145M(c54.m1586b(Integer.valueOf(i2)), m143K(g48Var, i));
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: y */
    public final void mo170y(g48 g48Var, int i, String str) {
        g48Var.getClass();
        str.getClass();
        mo145M(c54.m1587c(str), m143K(g48Var, i));
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: z */
    public final void mo171z(n37 n37Var, int i, char c) {
        mo145M(c54.m1587c(String.valueOf(c)), m143K(n37Var, i));
    }

    public a64(e44 e44Var, y73 y73Var, int i) {
        this.f244i = new ArrayList();
        this.f245j = e44Var;
        this.f246k = y73Var;
        this.f247l = e44Var.f7101a;
    }
}
