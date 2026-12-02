package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p79 {

    /* JADX INFO: renamed from: a */
    public final vv8 f26926a;

    /* JADX INFO: renamed from: b */
    public xu2 f26927b;

    /* JADX INFO: renamed from: c */
    public final hf3 f26928c;

    /* JADX INFO: renamed from: d */
    public final q42 f26929d;

    /* JADX INFO: renamed from: e */
    public final ky5 f26930e;

    public p79(vv8 vv8Var, xu2 xu2Var, hf3 hf3Var) {
        this.f26926a = vv8Var;
        this.f26927b = xu2Var;
        this.f26928c = hf3Var;
        this.f26929d = hf3Var != null ? ae8.m271b(new e29(this, hf3Var, (byte) 2)) : null;
        xl9 xl9Var = xl9.f40581i;
        this.f26930e = i15.m4847q(new a38(xl9Var, xl9Var));
    }

    /* JADX INFO: renamed from: h */
    public static void m8322h(p79 p79Var, CharSequence charSequence, boolean z, boolean z2, int i) {
        boolean z3 = (i & 2) == 0;
        rt8 rt8Var = (i & 4) != 0 ? rt8.f31130i : rt8.f31131j;
        boolean z4 = (i & 8) != 0 ? true : z;
        boolean z5 = (i & 16) != 0 ? false : z2;
        vv8 vv8Var = p79Var.f26926a;
        xu2 xu2Var = p79Var.f26927b;
        vv8Var.f37686b.m10795a().m3129v();
        us8 us8Var = vv8Var.f37686b;
        if (z3) {
            us8Var.m10799f(null);
        }
        long j = us8Var.f36095o;
        us8.m10793d(us8Var, dx8.m2614g(j), dx8.m2613f(j), charSequence, 0, z5, 24);
        int length = charSequence.length() + dx8.m2614g(j);
        sd5.m9726L(us8Var, length, length);
        p79Var.m8333l(us8Var);
        vv8Var.m11141a(xu2Var, z4, rt8Var);
        vv8Var.m11145e(true);
        vv8Var.m11144d(vv8Var.f37686b.f36093m);
    }

    /* JADX INFO: renamed from: i */
    public static void m8323i(p79 p79Var, String str, long j, boolean z, boolean z2, int i) {
        if ((i & 8) != 0) {
            z = true;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        boolean z3 = z2;
        vv8 vv8Var = p79Var.f26926a;
        xu2 xu2Var = p79Var.f26927b;
        vv8Var.f37686b.m10795a().m3129v();
        us8 us8Var = vv8Var.f37686b;
        long jM8328e = p79Var.m8328e(j);
        us8.m10793d(us8Var, dx8.m2614g(jM8328e), dx8.m2613f(jM8328e), str, 0, z3, 24);
        int length = str.length() + dx8.m2614g(jM8328e);
        sd5.m9726L(us8Var, length, length);
        p79Var.m8333l(us8Var);
        vv8Var.m11141a(xu2Var, z, rt8.f31130i);
        vv8Var.m11145e(true);
        vv8Var.m11144d(vv8Var.f37686b.f36093m);
    }

    /* JADX INFO: renamed from: a */
    public final void m8324a() {
        xu2 xu2Var = this.f26927b;
        vv8 vv8Var = this.f26926a;
        vv8Var.f37686b.m10795a().m3129v();
        us8 us8Var = vv8Var.f37686b;
        int iM2613f = dx8.m2613f(us8Var.f36095o);
        sd5.m9726L(us8Var, iM2613f, iM2613f);
        vv8Var.m11141a(xu2Var, true, rt8.f31130i);
        vv8Var.m11145e(true);
        vv8Var.m11144d(vv8Var.f37686b.f36093m);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final void m8325b(C0399kq c0399kq, pn1 pn1Var) {
        o79 o79Var;
        if (pn1Var instanceof o79) {
            o79Var = (o79) pn1Var;
            int i = o79Var.f24960n;
            if ((i & Integer.MIN_VALUE) != 0) {
                o79Var.f24960n = i - Integer.MIN_VALUE;
            } else {
                o79Var = new o79(this, pn1Var);
            }
        } else {
            o79Var = new o79(this, pn1Var);
        }
        Object obj = o79Var.f24958l;
        int i2 = o79Var.f24960n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            o79Var.f24960n = 1;
            t61 t61Var = new t61(1, iz1.m5335C(o79Var));
            t61Var.m10088v();
            this.f26926a.f37691g.m6248b(c0399kq);
            t61Var.m10090x(new m67(this, c0399kq, (byte) 15));
            if (t61Var.m10086t() == ap1.f1423i) {
                return;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            yy4.m12769w(obj);
        }
        fr2.m3617p();
    }

    /* JADX INFO: renamed from: c */
    public final void m8326c(boolean z) {
        xu2 xu2Var = this.f26927b;
        vv8 vv8Var = this.f26926a;
        vv8Var.f37686b.m10795a().m3129v();
        us8 us8Var = vv8Var.f37686b;
        us8.m10793d(us8Var, dx8.m2614g(us8Var.f36095o), dx8.m2613f(us8Var.f36095o), "", 0, z, 24);
        int iM2614g = dx8.m2614g(us8Var.f36095o);
        sd5.m9726L(us8Var, iM2614g, iM2614g);
        m8333l(us8Var);
        vv8Var.m11141a(xu2Var, true, rt8.f31131j);
        vv8Var.m11145e(true);
        vv8Var.m11144d(vv8Var.f37686b.f36093m);
    }

    /* JADX INFO: renamed from: d */
    public final vs8 m8327d() {
        n79 n79Var;
        q42 q42Var = this.f26929d;
        return (q42Var == null || (n79Var = (n79) q42Var.getValue()) == null) ? this.f26926a.m11142b() : n79Var.f23404a;
    }

    /* JADX INFO: renamed from: e */
    public final long m8328e(long j) {
        n79 n79Var;
        q42 q42Var = this.f26929d;
        y04 y04Var = (q42Var == null || (n79Var = (n79) q42Var.getValue()) == null) ? null : n79Var.f23405b;
        if (y04Var == null) {
            return j;
        }
        int i = dx8.f6869c;
        long jM12373a = y04Var.m12373a((int) (j >> 32), false);
        long jM12373a2 = dx8.m2611d(j) ? jM12373a : y04Var.m12373a((int) (4294967295L & j), false);
        int iMin = Math.min(dx8.m2614g(jM12373a), dx8.m2614g(jM12373a2));
        int iMax = Math.max(dx8.m2613f(jM12373a), dx8.m2613f(jM12373a2));
        return dx8.m2615h(j) ? qr4.m8900c(iMax, iMin) : qr4.m8900c(iMin, iMax);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p79)) {
            return false;
        }
        p79 p79Var = (p79) obj;
        return z14.m12812k(this.f26926a, p79Var.f26926a) && z14.m12812k(this.f26928c, p79Var.f26928c);
    }

    /* JADX INFO: renamed from: f */
    public final long m8329f(long j) {
        n79 n79Var;
        q42 q42Var = this.f26929d;
        y04 y04Var = (q42Var == null || (n79Var = (n79) q42Var.getValue()) == null) ? null : n79Var.f23405b;
        return y04Var != null ? bz4.m1400n(j, y04Var, (a38) this.f26930e.getValue()) : j;
    }

    /* JADX INFO: renamed from: g */
    public final void m8330g(CharSequence charSequence) {
        xu2 xu2Var = this.f26927b;
        vv8 vv8Var = this.f26926a;
        vv8Var.f37686b.m10795a().m3129v();
        us8 us8Var = vv8Var.f37686b;
        us8Var.m10797c(0, "", us8Var.f36091k.length());
        us8Var.append(charSequence.toString());
        m8333l(us8Var);
        vv8Var.m11141a(xu2Var, true, rt8.f31130i);
        vv8Var.m11145e(true);
        vv8Var.m11144d(vv8Var.f37686b.f36093m);
    }

    public final int hashCode() {
        int iHashCode = this.f26926a.hashCode() * 31;
        hf3 hf3Var = this.f26928c;
        return (iHashCode + (hf3Var != null ? hf3Var.hashCode() : 0)) * 31;
    }

    /* JADX INFO: renamed from: j */
    public final void m8331j(long j) {
        m8332k(m8328e(j));
    }

    /* JADX INFO: renamed from: k */
    public final void m8332k(long j) {
        xu2 xu2Var = this.f26927b;
        vv8 vv8Var = this.f26926a;
        vv8Var.f37686b.m10795a().m3129v();
        us8 us8Var = vv8Var.f37686b;
        int i = dx8.f6869c;
        sd5.m9726L(us8Var, (int) (j >> 32), (int) (j & 4294967295L));
        vv8Var.m11141a(xu2Var, true, rt8.f31130i);
        vv8Var.m11145e(true);
        vv8Var.m11144d(vv8Var.f37686b.f36093m);
    }

    /* JADX INFO: renamed from: l */
    public final void m8333l(us8 us8Var) {
        if (((kf5) us8Var.m10795a().f8166j).f17778k <= 0 || !dx8.m2611d(us8Var.f36095o)) {
            return;
        }
        xl9 xl9Var = xl9.f40581i;
        this.f26930e.setValue(new a38(xl9Var, xl9Var));
    }

    public final String toString() {
        vv8 vv8Var = this.f26926a;
        return "TransformedTextFieldState(textFieldState=" + vv8Var + ", outputTransformation=null, outputTransformedText=null, codepointTransformation=" + this.f26928c + ", codepointTransformedText=" + this.f26929d + ", outputText=\"" + ((Object) vv8Var.m11142b()) + "\", visualText=\"" + ((Object) m8327d()) + "\")";
    }
}
