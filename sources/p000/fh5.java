package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fh5 {

    /* JADX INFO: renamed from: a */
    public static final l54 f9446a = yb4.m12578h(new yx4(13));

    /* JADX INFO: renamed from: a */
    public static final Integer m3519a(g44 g44Var, int i) {
        Long lM3520b = m3520b(g44Var, i);
        if (lM3520b != null) {
            long jLongValue = lM3520b.longValue();
            if (jLongValue >= -2147483648L && jLongValue <= 2147483647L) {
                return Integer.valueOf((int) jLongValue);
            }
            px7.m8572i();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Long m3520b(g44 g44Var, int i) {
        Long lValueOf;
        b54 b54Var = (b54) g44Var.f10486i.get(i);
        if (z14.m12812k(b54Var, r54.INSTANCE)) {
            return null;
        }
        y54 y54Var = b54Var instanceof y54 ? (y54) b54Var : null;
        if (y54Var == null) {
            px7.m8572i();
            return null;
        }
        if (y54Var.mo7800c()) {
            px7.m8572i();
            return null;
        }
        try {
            lValueOf = Long.valueOf(c54.m1593i(y54Var));
        } catch (u44 unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return lValueOf;
        }
        px7.m8572i();
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final String m3521c(g44 g44Var, int i) {
        b54 b54Var = (b54) g44Var.f10486i.get(i);
        if (!z14.m12812k(b54Var, r54.INSTANCE)) {
            y54 y54Var = b54Var instanceof y54 ? (y54) b54Var : null;
            if (y54Var == null) {
                px7.m8572i();
                return null;
            }
            if (!y54Var.mo7800c()) {
                px7.m8572i();
                return null;
            }
            String strMo7799a = y54Var.mo7799a();
            if (strMo7799a.length() > 0) {
                return strMo7799a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static b72 m3522d(b54 b54Var) {
        g44 g44Var = b54Var instanceof g44 ? (g44) b54Var : null;
        if (g44Var != null && g44Var.f10486i.size() == 11) {
            try {
                Integer numM3523e = m3523e(g44Var, 0);
                if (numM3523e != null && numM3523e.intValue() == 1) {
                    return new b72(m3523e(g44Var, 1), m3524f(g44Var, 2), m3523e(g44Var, 3), m3523e(g44Var, 4), m3524f(g44Var, 5), m3524f(g44Var, 6), m3523e(g44Var, 7), m3523e(g44Var, 8), m3523e(g44Var, 9), m3523e(g44Var, 10));
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final Integer m3523e(g44 g44Var, int i) {
        Long lM3524f = m3524f(g44Var, i);
        if (lM3524f != null) {
            long jLongValue = lM3524f.longValue();
            if (-2147483648L <= jLongValue && jLongValue < 2147483648L) {
                return Integer.valueOf((int) jLongValue);
            }
            px7.m8572i();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final Long m3524f(g44 g44Var, int i) {
        Long lValueOf;
        b54 b54Var = (b54) g44Var.f10486i.get(i);
        if (z14.m12812k(b54Var, r54.INSTANCE)) {
            return null;
        }
        y54 y54Var = b54Var instanceof y54 ? (y54) b54Var : null;
        if (y54Var == null) {
            px7.m8572i();
            return null;
        }
        if (y54Var.mo7800c()) {
            px7.m8572i();
            return null;
        }
        try {
            lValueOf = Long.valueOf(c54.m1593i(y54Var));
        } catch (u44 unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return lValueOf;
        }
        px7.m8572i();
        return null;
    }
}
