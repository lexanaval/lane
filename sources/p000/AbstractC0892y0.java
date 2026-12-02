package p000;

import java.util.ArrayList;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: y0 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0892y0 implements s44, rz1, yi1 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f41091a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public boolean f41092b;

    /* JADX INFO: renamed from: c */
    public final e44 f41093c;

    /* JADX INFO: renamed from: d */
    public final String f41094d;

    /* JADX INFO: renamed from: e */
    public final m44 f41095e;

    public AbstractC0892y0(e44 e44Var, String str) {
        this.f41093c = e44Var;
        this.f41094d = str;
        this.f41095e = e44Var.f7101a;
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: A */
    public final double mo2654A(g48 g48Var, int i) {
        g48Var.getClass();
        return m12360K(m12367S(g48Var, i));
    }

    @Override // p000.rz1
    /* JADX INFO: renamed from: B */
    public final short mo2655B() {
        return m12365P(m12368U());
    }

    @Override // p000.rz1
    /* JADX INFO: renamed from: C */
    public final float mo2656C() {
        return m12361L(m12368U());
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: D */
    public final long mo2657D(g48 g48Var, int i) {
        g48Var.getClass();
        return m12364O(m12367S(g48Var, i));
    }

    @Override // p000.rz1
    /* JADX INFO: renamed from: E */
    public final double mo2658E() {
        return m12360K(m12368U());
    }

    /* JADX INFO: renamed from: F */
    public abstract b54 mo3313F(String str);

    /* JADX INFO: renamed from: G */
    public final b54 m12356G() {
        b54 b54VarMo3313F;
        String str = (String) xb1.m12068s0(this.f41091a);
        return (str == null || (b54VarMo3313F = mo3313F(str)) == null) ? mo3315T() : b54VarMo3313F;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m12357H(Object obj) {
        String str = (String) obj;
        str.getClass();
        b54 b54VarMo3313F = mo3313F(str);
        if (!(b54VarMo3313F instanceof y54)) {
            throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(y54.class).m8338d() + ", but had " + fk7.m3566a(b54VarMo3313F.getClass()).m8338d() + " as the serialized body of boolean", m12370W(str), null, this.f41093c.f7101a.f20842k ? z14.m12795I(b54VarMo3313F.toString(), -1).toString() : null));
        }
        y54 y54Var = (y54) b54VarMo3313F;
        try {
            Boolean boolM1589e = c54.m1589e(y54Var);
            if (boolM1589e != null) {
                return boolM1589e.booleanValue();
            }
            m12371X(y54Var, "boolean", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            m12371X(y54Var, "boolean", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: I */
    public final byte m12358I(Object obj) {
        String str = (String) obj;
        str.getClass();
        b54 b54VarMo3313F = mo3313F(str);
        if (!(b54VarMo3313F instanceof y54)) {
            throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(y54.class).m8338d() + ", but had " + fk7.m3566a(b54VarMo3313F.getClass()).m8338d() + " as the serialized body of byte", m12370W(str), null, this.f41093c.f7101a.f20842k ? z14.m12795I(b54VarMo3313F.toString(), -1).toString() : null));
        }
        y54 y54Var = (y54) b54VarMo3313F;
        try {
            long jM1593i = c54.m1593i(y54Var);
            Byte bValueOf = (-128 > jM1593i || jM1593i > 127) ? null : Byte.valueOf((byte) jM1593i);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            m12371X(y54Var, "byte", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            m12371X(y54Var, "byte", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: J */
    public final char m12359J(Object obj) {
        String str = (String) obj;
        str.getClass();
        b54 b54VarMo3313F = mo3313F(str);
        if (!(b54VarMo3313F instanceof y54)) {
            throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(y54.class).m8338d() + ", but had " + fk7.m3566a(b54VarMo3313F.getClass()).m8338d() + " as the serialized body of char", m12370W(str), null, this.f41093c.f7101a.f20842k ? z14.m12795I(b54VarMo3313F.toString(), -1).toString() : null));
        }
        y54 y54Var = (y54) b54VarMo3313F;
        try {
            String strMo7799a = y54Var.mo7799a();
            strMo7799a.getClass();
            int length = strMo7799a.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return strMo7799a.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            m12371X(y54Var, "char", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: K */
    public final double m12360K(Object obj) {
        String str = (String) obj;
        str.getClass();
        b54 b54VarMo3313F = mo3313F(str);
        boolean z = b54VarMo3313F instanceof y54;
        e44 e44Var = this.f41093c;
        if (!z) {
            throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(y54.class).m8338d() + ", but had " + fk7.m3566a(b54VarMo3313F.getClass()).m8338d() + " as the serialized body of double", m12370W(str), null, e44Var.f7101a.f20842k ? z14.m12795I(b54VarMo3313F.toString(), -1).toString() : null));
        }
        y54 y54Var = (y54) b54VarMo3313F;
        try {
            oy3 oy3Var = c54.f3730a;
            double d = Double.parseDouble(y54Var.mo7799a());
            if (e44Var.f7101a.f20839h || Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            throw new u44(z14.m12823w(-1, z14.m12796J(Double.valueOf(d), str), null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", e44Var.f7101a.f20842k ? z14.m12795I(m12356G().toString(), -1).toString() : null));
        } catch (IllegalArgumentException unused) {
            m12371X(y54Var, "double", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: L */
    public final float m12361L(Object obj) {
        String str = (String) obj;
        str.getClass();
        b54 b54VarMo3313F = mo3313F(str);
        boolean z = b54VarMo3313F instanceof y54;
        e44 e44Var = this.f41093c;
        if (!z) {
            throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(y54.class).m8338d() + ", but had " + fk7.m3566a(b54VarMo3313F.getClass()).m8338d() + " as the serialized body of float", m12370W(str), null, e44Var.f7101a.f20842k ? z14.m12795I(b54VarMo3313F.toString(), -1).toString() : null));
        }
        y54 y54Var = (y54) b54VarMo3313F;
        try {
            oy3 oy3Var = c54.f3730a;
            float f = Float.parseFloat(y54Var.mo7799a());
            if (e44Var.f7101a.f20839h || Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            throw new u44(z14.m12823w(-1, z14.m12796J(Float.valueOf(f), str), null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", e44Var.f7101a.f20842k ? z14.m12795I(m12356G().toString(), -1).toString() : null));
        } catch (IllegalArgumentException unused) {
            m12371X(y54Var, "float", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: M */
    public final rz1 m12362M(Object obj, g48 g48Var) {
        String str = (String) obj;
        str.getClass();
        g48Var.getClass();
        if (!wi8.m11533a(g48Var)) {
            this.f41091a.add(str);
            return this;
        }
        b54 b54VarMo3313F = mo3313F(str);
        String strMo3220a = g48Var.mo3220a();
        boolean z = b54VarMo3313F instanceof y54;
        e44 e44Var = this.f41093c;
        if (z) {
            return new t44(bz4.m1390d(e44Var, ((y54) b54VarMo3313F).mo7799a()), e44Var);
        }
        throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(y54.class).m8338d() + ", but had " + fk7.m3566a(b54VarMo3313F.getClass()).m8338d() + " as the serialized body of " + strMo3220a, m12370W(str), null, e44Var.f7101a.f20842k ? z14.m12795I(b54VarMo3313F.toString(), -1).toString() : null));
    }

    /* JADX INFO: renamed from: N */
    public final int m12363N(Object obj) {
        String str = (String) obj;
        str.getClass();
        b54 b54VarMo3313F = mo3313F(str);
        if (!(b54VarMo3313F instanceof y54)) {
            throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(y54.class).m8338d() + ", but had " + fk7.m3566a(b54VarMo3313F.getClass()).m8338d() + " as the serialized body of int", m12370W(str), null, this.f41093c.f7101a.f20842k ? z14.m12795I(b54VarMo3313F.toString(), -1).toString() : null));
        }
        y54 y54Var = (y54) b54VarMo3313F;
        try {
            long jM1593i = c54.m1593i(y54Var);
            Integer numValueOf = (-2147483648L > jM1593i || jM1593i > 2147483647L) ? null : Integer.valueOf((int) jM1593i);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            m12371X(y54Var, "int", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            m12371X(y54Var, "int", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: O */
    public final long m12364O(Object obj) {
        String str = (String) obj;
        str.getClass();
        b54 b54VarMo3313F = mo3313F(str);
        if (b54VarMo3313F instanceof y54) {
            y54 y54Var = (y54) b54VarMo3313F;
            try {
                return c54.m1593i(y54Var);
            } catch (IllegalArgumentException unused) {
                m12371X(y54Var, "long", str);
                throw null;
            }
        }
        throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(y54.class).m8338d() + ", but had " + fk7.m3566a(b54VarMo3313F.getClass()).m8338d() + " as the serialized body of long", m12370W(str), null, this.f41093c.f7101a.f20842k ? z14.m12795I(b54VarMo3313F.toString(), -1).toString() : null));
    }

    /* JADX INFO: renamed from: P */
    public final short m12365P(Object obj) {
        String str = (String) obj;
        str.getClass();
        b54 b54VarMo3313F = mo3313F(str);
        if (!(b54VarMo3313F instanceof y54)) {
            throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(y54.class).m8338d() + ", but had " + fk7.m3566a(b54VarMo3313F.getClass()).m8338d() + " as the serialized body of short", m12370W(str), null, this.f41093c.f7101a.f20842k ? z14.m12795I(b54VarMo3313F.toString(), -1).toString() : null));
        }
        y54 y54Var = (y54) b54VarMo3313F;
        try {
            long jM1593i = c54.m1593i(y54Var);
            Short shValueOf = (-32768 > jM1593i || jM1593i > 32767) ? null : Short.valueOf((short) jM1593i);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            m12371X(y54Var, "short", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            m12371X(y54Var, "short", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: Q */
    public final String m12366Q(Object obj) {
        String str = (String) obj;
        str.getClass();
        b54 b54VarMo3313F = mo3313F(str);
        boolean z = b54VarMo3313F instanceof y54;
        e44 e44Var = this.f41093c;
        if (!z) {
            throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(y54.class).m8338d() + ", but had " + fk7.m3566a(b54VarMo3313F.getClass()).m8338d() + " as the serialized body of string", m12370W(str), null, e44Var.f7101a.f20842k ? z14.m12795I(b54VarMo3313F.toString(), -1).toString() : null));
        }
        y54 y54Var = (y54) b54VarMo3313F;
        if (!(y54Var instanceof o54)) {
            throw new u44(z14.m12823w(-1, ml1.m7224l("Expected string value for a non-null key '", str, "', got null literal instead"), m12370W(str), "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.", e44Var.f7101a.f20842k ? z14.m12795I(m12356G().toString(), -1).toString() : null));
        }
        o54 o54Var = (o54) y54Var;
        if (o54Var.f24846i || e44Var.f7101a.f20834c) {
            return o54Var.f24848k;
        }
        throw new u44(z14.m12823w(-1, ml1.m7224l("String literal for value of key '", str, "' should be quoted"), m12370W(str), "Use 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", e44Var.f7101a.f20842k ? z14.m12795I(m12356G().toString(), -1).toString() : null));
    }

    /* JADX INFO: renamed from: R */
    public String mo3314R(g48 g48Var, int i) {
        g48Var.getClass();
        return g48Var.mo3928g(i);
    }

    /* JADX INFO: renamed from: S */
    public final String m12367S(g48 g48Var, int i) {
        g48Var.getClass();
        String strMo3314R = mo3314R(g48Var, i);
        strMo3314R.getClass();
        return strMo3314R;
    }

    /* JADX INFO: renamed from: T */
    public abstract b54 mo3315T();

    /* JADX INFO: renamed from: U */
    public final Object m12368U() {
        ArrayList arrayList = this.f41091a;
        Object objRemove = arrayList.remove(arrayList.size() - 1);
        this.f41092b = true;
        return objRemove;
    }

    /* JADX INFO: renamed from: V */
    public final String m12369V() {
        ArrayList arrayList = this.f41091a;
        return arrayList.isEmpty() ? "$" : xb1.m12066q0(arrayList, ".", "$.", null, null, 60);
    }

    /* JADX INFO: renamed from: W */
    public final String m12370W(String str) {
        str.getClass();
        return m12369V() + '.' + str;
    }

    /* JADX INFO: renamed from: X */
    public final void m12371X(y54 y54Var, String str, String str2) {
        throw new u44(z14.m12823w(-1, "Failed to parse literal '" + y54Var + "' as " + (ul8.m10761Y(str, "i", false) ? "an " : "a ").concat(str) + " value", m12370W(str2), null, this.f41093c.f7101a.f20842k ? z14.m12795I(m12356G().toString(), -1).toString() : null));
    }

    /* JADX INFO: renamed from: a */
    public void mo2660a(g48 g48Var) {
        g48Var.getClass();
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: b */
    public final de7 mo10068b() {
        return this.f41093c.f7102b;
    }

    @Override // p000.rz1
    /* JADX INFO: renamed from: c */
    public yi1 mo2661c(g48 g48Var) {
        g48Var.getClass();
        b54 b54VarM12356G = m12356G();
        yy4 yy4VarMo536e = g48Var.mo536e();
        boolean zM12812k = z14.m12812k(yy4VarMo536e, wl8.f38940e);
        e44 e44Var = this.f41093c;
        if (zM12812k || (yy4VarMo536e instanceof xt6)) {
            String strMo3220a = g48Var.mo3220a();
            if (b54VarM12356G instanceof g44) {
                return new g64(e44Var, (g44) b54VarM12356G);
            }
            throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(g44.class).m8338d() + ", but had " + fk7.m3566a(b54VarM12356G.getClass()).m8338d() + " as the serialized body of " + strMo3220a, m12369V(), null, e44Var.f7101a.f20842k ? z14.m12795I(b54VarM12356G.toString(), -1).toString() : null));
        }
        if (!z14.m12812k(yy4VarMo536e, wl8.f38941f)) {
            String strMo3220a2 = g48Var.mo3220a();
            if (b54VarM12356G instanceof u54) {
                return new f64(e44Var, (u54) b54VarM12356G, this.f41094d, 8);
            }
            throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(u54.class).m8338d() + ", but had " + fk7.m3566a(b54VarM12356G.getClass()).m8338d() + " as the serialized body of " + strMo3220a2, m12369V(), null, e44Var.f7101a.f20842k ? z14.m12795I(b54VarM12356G.toString(), -1).toString() : null));
        }
        g48 g48VarM12543u = y95.m12543u(g48Var.mo537j(0), e44Var.f7102b);
        yy4 yy4VarMo536e2 = g48VarM12543u.mo536e();
        if ((yy4VarMo536e2 instanceof p37) || z14.m12812k(yy4VarMo536e2, k48.f17304d)) {
            String strMo3220a3 = g48Var.mo3220a();
            if (b54VarM12356G instanceof u54) {
                return new h64(e44Var, (u54) b54VarM12356G);
            }
            throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(u54.class).m8338d() + ", but had " + fk7.m3566a(b54VarM12356G.getClass()).m8338d() + " as the serialized body of " + strMo3220a3, m12369V(), null, e44Var.f7101a.f20842k ? z14.m12795I(b54VarM12356G.toString(), -1).toString() : null));
        }
        if (!e44Var.f7101a.f20835d) {
            throw z14.m12809g(g48VarM12543u);
        }
        String strMo3220a4 = g48Var.mo3220a();
        if (b54VarM12356G instanceof g44) {
            return new g64(e44Var, (g44) b54VarM12356G);
        }
        throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(g44.class).m8338d() + ", but had " + fk7.m3566a(b54VarM12356G.getClass()).m8338d() + " as the serialized body of " + strMo3220a4, m12369V(), null, e44Var.f7101a.f20842k ? z14.m12795I(b54VarM12356G.toString(), -1).toString() : null));
    }

    @Override // p000.s44
    /* JADX INFO: renamed from: d */
    public final e44 mo9581d() {
        return this.f41093c;
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: e */
    public final rz1 mo2662e(n37 n37Var, int i) {
        return m12362M(m12367S(n37Var, i), n37Var.mo537j(i));
    }

    @Override // p000.rz1
    /* JADX INFO: renamed from: f */
    public final boolean mo2663f() {
        return m12357H(m12368U());
    }

    @Override // p000.rz1
    /* JADX INFO: renamed from: g */
    public final char mo2664g() {
        return m12359J(m12368U());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0093  */
    @Override // p000.rz1
    /* JADX INFO: renamed from: h */
    public final Object mo9454h(a74 a74Var) {
        String strMo7799a;
        a74Var.getClass();
        if (!(a74Var instanceof AbstractC0411l1)) {
            return a74Var.mo22c(this);
        }
        AbstractC0411l1 abstractC0411l1 = (AbstractC0411l1) a74Var;
        g48 g48VarMo24e = abstractC0411l1.mo24e();
        e44 e44Var = this.f41093c;
        String strM9390h = rq4.m9390h(e44Var, g48VarMo24e);
        b54 b54VarM12356G = m12356G();
        String strMo3220a = abstractC0411l1.mo24e().mo3220a();
        if (!(b54VarM12356G instanceof u54)) {
            throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(u54.class).m8338d() + ", but had " + fk7.m3566a(b54VarM12356G.getClass()).m8338d() + " as the serialized body of " + strMo3220a, m12369V(), null, e44Var.f7101a.f20842k ? z14.m12795I(b54VarM12356G.toString(), -1).toString() : null));
        }
        u54 u54Var = (u54) b54VarM12356G;
        b54 b54Var = (b54) u54Var.get(strM9390h);
        if (b54Var != null) {
            y54 y54VarM1592h = c54.m1592h(b54Var);
            if (y54VarM1592h instanceof r54) {
                strMo7799a = null;
            } else {
                strMo7799a = y54VarM1592h.mo7799a();
            }
        } else {
            strMo7799a = null;
        }
        try {
            return s05.m9490E(e44Var, strM9390h, u54Var, cr4.m2074j((AbstractC0411l1) a74Var, this, strMo7799a));
        } catch (m48 e) {
            String message = e.getMessage();
            message.getClass();
            throw new u44(z14.m12823w(-1, message, null, null, e44Var.f7101a.f20842k ? z14.m12795I(u54Var.toString(), -1).toString() : null));
        }
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: i */
    public final float mo2665i(g48 g48Var, int i) {
        g48Var.getClass();
        return m12361L(m12367S(g48Var, i));
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: k */
    public final char mo2666k(n37 n37Var, int i) {
        return m12359J(m12367S(n37Var, i));
    }

    @Override // p000.s44
    /* JADX INFO: renamed from: l */
    public final b54 mo9582l() {
        return m12356G();
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: m */
    public final byte mo2667m(n37 n37Var, int i) {
        return m12358I(m12367S(n37Var, i));
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: n */
    public final String mo2668n(g48 g48Var, int i) {
        g48Var.getClass();
        return m12366Q(m12367S(g48Var, i));
    }

    @Override // p000.rz1
    /* JADX INFO: renamed from: o */
    public final int mo2669o() {
        return m12363N(m12368U());
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: p */
    public final short mo2670p(n37 n37Var, int i) {
        return m12365P(m12367S(n37Var, i));
    }

    @Override // p000.rz1
    /* JADX INFO: renamed from: q */
    public final rz1 mo2671q(g48 g48Var) {
        g48Var.getClass();
        if (xb1.m12068s0(this.f41091a) != null) {
            return m12362M(m12368U(), g48Var);
        }
        return new z54(this.f41093c, mo3315T(), this.f41094d).mo2671q(g48Var);
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: r */
    public final Object mo2672r(g48 g48Var, int i, a74 a74Var, Object obj) {
        g48Var.getClass();
        a74Var.getClass();
        this.f41091a.add(m12367S(g48Var, i));
        a74Var.getClass();
        Object objMo9454h = mo9454h(a74Var);
        if (!this.f41092b) {
            m12368U();
        }
        this.f41092b = false;
        return objMo9454h;
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: s */
    public final int mo2673s(g48 g48Var, int i) {
        g48Var.getClass();
        return m12363N(m12367S(g48Var, i));
    }

    @Override // p000.rz1
    /* JADX INFO: renamed from: t */
    public final String mo2674t() {
        return m12366Q(m12368U());
    }

    @Override // p000.rz1
    /* JADX INFO: renamed from: u */
    public final int mo2675u(g48 g48Var) {
        g48Var.getClass();
        String str = (String) m12368U();
        str.getClass();
        b54 b54VarMo3313F = mo3313F(str);
        String strMo3220a = g48Var.mo3220a();
        boolean z = b54VarMo3313F instanceof y54;
        e44 e44Var = this.f41093c;
        if (z) {
            return ld0.m6736C(g48Var, e44Var, ((y54) b54VarMo3313F).mo7799a(), "");
        }
        throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(y54.class).m8338d() + ", but had " + fk7.m3566a(b54VarMo3313F.getClass()).m8338d() + " as the serialized body of " + strMo3220a, m12370W(str), null, e44Var.f7101a.f20842k ? z14.m12795I(b54VarMo3313F.toString(), -1).toString() : null));
    }

    @Override // p000.rz1
    /* JADX INFO: renamed from: v */
    public final long mo2676v() {
        return m12364O(m12368U());
    }

    @Override // p000.rz1
    /* JADX INFO: renamed from: w */
    public boolean mo2677w() {
        return !(m12356G() instanceof r54);
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: x */
    public final Object mo2678x(g48 g48Var, int i, a74 a74Var, Object obj) {
        g48Var.getClass();
        a74Var.getClass();
        this.f41091a.add(m12367S(g48Var, i));
        Object objMo9454h = (a74Var.mo24e().mo3925c() || mo2677w()) ? mo9454h(a74Var) : null;
        if (!this.f41092b) {
            m12368U();
        }
        this.f41092b = false;
        return objMo9454h;
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: y */
    public final boolean mo2679y(g48 g48Var, int i) {
        g48Var.getClass();
        return m12357H(m12367S(g48Var, i));
    }

    @Override // p000.rz1
    /* JADX INFO: renamed from: z */
    public final byte mo2680z() {
        return m12358I(m12368U());
    }
}
