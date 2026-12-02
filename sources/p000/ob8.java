package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ob8 {

    /* JADX INFO: renamed from: a */
    public static final vu2 f25152a;

    /* JADX INFO: renamed from: b */
    public static final vu2 f25153b;

    /* JADX INFO: renamed from: c */
    public static final vu2 f25154c;

    /* JADX INFO: renamed from: d */
    public static final dq9 f25155d;

    /* JADX INFO: renamed from: e */
    public static final dq9 f25156e;

    /* JADX INFO: renamed from: f */
    public static final dq9 f25157f;

    /* JADX INFO: renamed from: g */
    public static final dq9 f25158g;

    /* JADX INFO: renamed from: h */
    public static final dq9 f25159h;

    /* JADX INFO: renamed from: i */
    public static final dq9 f25160i;

    static {
        b92 b92Var = b92.f2309j;
        f25152a = new vu2(b92Var, 1.0f);
        b92 b92Var2 = b92.f2308i;
        f25153b = new vu2(b92Var2, 1.0f);
        b92 b92Var3 = b92.f2310k;
        f25154c = new vu2(b92Var3, 1.0f);
        kx0 kx0Var = fv7.f10118w;
        f25155d = new dq9(b92Var, false, new as8(kx0Var, (byte) 7), kx0Var);
        kx0 kx0Var2 = fv7.f10117v;
        f25156e = new dq9(b92Var, false, new as8(kx0Var2, (byte) 7), kx0Var2);
        lx0 lx0Var = fv7.f10115t;
        f25157f = new dq9(b92Var2, false, new as8(lx0Var, (byte) 8), lx0Var);
        lx0 lx0Var2 = fv7.f10114s;
        f25158g = new dq9(b92Var2, false, new as8(lx0Var2, (byte) 8), lx0Var2);
        mx0 mx0Var = fv7.f10109n;
        f25159h = new dq9(b92Var3, false, new as8(mx0Var, (byte) 9), mx0Var);
        mx0 mx0Var2 = fv7.f10105j;
        f25160i = new dq9(b92Var3, false, new as8(mx0Var2, (byte) 9), mx0Var2);
    }

    /* JADX INFO: renamed from: a */
    public static final ob5 m7957a(ob5 ob5Var, float f, float f2) {
        return ob5Var.mo6714D(new yc9(f, f2));
    }

    /* JADX INFO: renamed from: b */
    public static final ob5 m7958b(ob5 ob5Var, float f) {
        return ob5Var.mo6714D(f == 1.0f ? f25153b : new vu2(b92.f2308i, f));
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ ob5 m7959c(ob5 ob5Var) {
        return m7958b(ob5Var, 1.0f);
    }

    /* JADX INFO: renamed from: d */
    public static final ob5 m7960d(ob5 ob5Var, float f) {
        return ob5Var.mo6714D(f == 1.0f ? f25154c : new vu2(b92.f2310k, f));
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ ob5 m7961e(ob5 ob5Var) {
        return m7960d(ob5Var, 1.0f);
    }

    /* JADX INFO: renamed from: f */
    public static final ob5 m7962f(ob5 ob5Var, float f) {
        return ob5Var.mo6714D(f == 1.0f ? f25152a : new vu2(b92.f2309j, f));
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ ob5 m7963g(ob5 ob5Var) {
        return m7962f(ob5Var, 1.0f);
    }

    /* JADX INFO: renamed from: h */
    public static final ob5 m7964h(ob5 ob5Var, float f) {
        return ob5Var.mo6714D(new nb8(0.0f, f, 0.0f, f, true, 5));
    }

    /* JADX INFO: renamed from: i */
    public static final ob5 m7965i(ob5 ob5Var, float f, float f2) {
        return ob5Var.mo6714D(new nb8(0.0f, f, 0.0f, f2, true, 5));
    }

    /* JADX INFO: renamed from: j */
    public static ob5 m7966j(ob5 ob5Var, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Float.NaN;
        }
        if ((i & 2) != 0) {
            f2 = Float.NaN;
        }
        return m7965i(ob5Var, f, f2);
    }

    /* JADX INFO: renamed from: k */
    public static final ob5 m7967k(ob5 ob5Var, float f) {
        return ob5Var.mo6714D(new nb8(f, f, f, f, false));
    }

    /* JADX INFO: renamed from: l */
    public static final ob5 m7968l(ob5 ob5Var, float f, float f2) {
        return ob5Var.mo6714D(new nb8(f, f2, f, f2, false));
    }

    /* JADX INFO: renamed from: m */
    public static ob5 m7969m(ob5 ob5Var, float f, float f2, float f3, float f4, int i) {
        return ob5Var.mo6714D(new nb8(f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, false));
    }

    /* JADX INFO: renamed from: n */
    public static final ob5 m7970n(ob5 ob5Var, float f) {
        return ob5Var.mo6714D(new nb8(f, f, f, f, true));
    }

    /* JADX INFO: renamed from: o */
    public static final ob5 m7971o(ob5 ob5Var, float f, float f2) {
        return ob5Var.mo6714D(new nb8(f, f2, f, f2, true));
    }

    /* JADX INFO: renamed from: p */
    public static final ob5 m7972p(ob5 ob5Var, float f, float f2, float f3, float f4) {
        return ob5Var.mo6714D(new nb8(f, f2, f3, f4, true));
    }

    /* JADX INFO: renamed from: q */
    public static ob5 m7973q(ob5 ob5Var, float f, float f2, int i) {
        return m7972p(ob5Var, f, (i & 2) != 0 ? Float.NaN : 24.0f, f2, Float.NaN);
    }

    /* JADX INFO: renamed from: r */
    public static final ob5 m7974r(ob5 ob5Var, float f) {
        return ob5Var.mo6714D(new nb8(f, 0.0f, f, 0.0f, true, 10));
    }

    /* JADX INFO: renamed from: s */
    public static ob5 m7975s(ob5 ob5Var, float f, float f2, int i) {
        return ob5Var.mo6714D(new nb8((i & 1) != 0 ? Float.NaN : f, 0.0f, (i & 2) != 0 ? Float.NaN : f2, 0.0f, true, 10));
    }

    /* JADX INFO: renamed from: t */
    public static final ob5 m7976t(ob5 ob5Var, lx0 lx0Var, boolean z) {
        dq9 dq9Var;
        if (lx0Var.equals(fv7.f10115t) && !z) {
            dq9Var = f25157f;
        } else if (!lx0Var.equals(fv7.f10114s) || z) {
            dq9Var = new dq9(b92.f2308i, z, new as8(lx0Var, (byte) 8), lx0Var);
        } else {
            dq9Var = f25158g;
        }
        return ob5Var.mo6714D(dq9Var);
    }

    /* JADX INFO: renamed from: u */
    public static ob5 m7977u(ob5 ob5Var) {
        return m7976t(ob5Var, fv7.f10115t, false);
    }

    /* JADX INFO: renamed from: v */
    public static final ob5 m7978v(ob5 ob5Var, mx0 mx0Var, boolean z) {
        dq9 dq9Var;
        if (mx0Var.equals(fv7.f10109n) && !z) {
            dq9Var = f25159h;
        } else if (!mx0Var.equals(fv7.f10105j) || z) {
            dq9Var = new dq9(b92.f2310k, z, new as8(mx0Var, (byte) 9), mx0Var);
        } else {
            dq9Var = f25160i;
        }
        return ob5Var.mo6714D(dq9Var);
    }

    /* JADX INFO: renamed from: w */
    public static ob5 m7979w(ob5 ob5Var, int i) {
        return m7978v(ob5Var, fv7.f10109n, (i & 2) == 0);
    }

    /* JADX INFO: renamed from: x */
    public static final ob5 m7980x(ob5 ob5Var, kx0 kx0Var, boolean z) {
        dq9 dq9Var;
        if (kx0Var.equals(fv7.f10118w) && !z) {
            dq9Var = f25155d;
        } else if (!kx0Var.equals(fv7.f10117v) || z) {
            dq9Var = new dq9(b92.f2309j, z, new as8(kx0Var, (byte) 7), kx0Var);
        } else {
            dq9Var = f25156e;
        }
        return ob5Var.mo6714D(dq9Var);
    }
}
