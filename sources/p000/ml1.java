package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class ml1 {
    /* JADX INFO: renamed from: a */
    public static int m7213a(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    /* JADX INFO: renamed from: b */
    public static int m7214b(int i, int i2, int i3, int i4) {
        return pb1.m8348h(i) + i2 + i3 + i4;
    }

    /* JADX INFO: renamed from: c */
    public static sf1 m7215c(String str) {
        vy3.m11158b(str);
        return new sf1();
    }

    /* JADX INFO: renamed from: d */
    public static vk1 m7216d(float f, float f2) {
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(f, f2);
        return vk1Var;
    }

    /* JADX INFO: renamed from: e */
    public static ck7 m7217e(Object obj) {
        yy4.m12769w(obj);
        return new ck7();
    }

    /* JADX INFO: renamed from: f */
    public static Object m7218f(k93 k93Var, int i, boolean z, iv0 iv0Var) {
        k93Var.m6065c0(i);
        k93Var.m6090p(z);
        return iv0Var.mo5295h1();
    }

    /* JADX INFO: renamed from: g */
    public static Object m7219g(qx7 qx7Var, by5 by5Var, Class cls, cl8 cl8Var, by5 by5Var2) {
        qx7Var.getClass();
        by5Var.getClass();
        return qx7Var.m9028e(fk7.m3566a(cls), by5Var2, cl8Var);
    }

    /* JADX INFO: renamed from: h */
    public static Object m7220h(Class cls, qx7 qx7Var, cl8 cl8Var, k93 k93Var) {
        Object objM9028e = qx7Var.m9028e(fk7.m3566a(cls), null, cl8Var);
        k93Var.m6083l0(objM9028e);
        return objM9028e;
    }

    /* JADX INFO: renamed from: i */
    public static String m7221i(long j, String str) {
        return str + j;
    }

    /* JADX INFO: renamed from: j */
    public static String m7222j(long j, String str, String str2) {
        return str + j + str2;
    }

    /* JADX INFO: renamed from: k */
    public static String m7223k(long j, String str, StringBuilder sb) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: l */
    public static String m7224l(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* JADX INFO: renamed from: m */
    public static String m7225m(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    /* JADX INFO: renamed from: n */
    public static StringBuilder m7226n(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    /* JADX INFO: renamed from: o */
    public static StringBuilder m7227o(String str, float f, String str2, float f2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(f);
        sb.append(str2);
        sb.append(f2);
        sb.append(str3);
        return sb;
    }

    /* JADX INFO: renamed from: p */
    public static StringBuilder m7228p(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    /* JADX INFO: renamed from: q */
    public static void m7229q(int i, int i2, int i3, int i4, int i5) {
        mr9.m7295c(i);
        mr9.m7295c(i2);
        mr9.m7295c(i3);
        mr9.m7295c(i4);
        mr9.m7295c(i5);
    }

    /* JADX INFO: renamed from: r */
    public static void m7230r(int i, bh1 bh1Var, k93 k93Var, boolean z) {
        bh1Var.mo5o(k93Var, Integer.valueOf(i));
        k93Var.m6090p(z);
    }

    /* JADX INFO: renamed from: s */
    public static void m7231s(int i, m83 m83Var, k93 k93Var, boolean z) {
        m83Var.mo5o(k93Var, Integer.valueOf(i));
        k93Var.m6090p(z);
    }

    /* JADX INFO: renamed from: t */
    public static void m7232t(int i, k93 k93Var, qh1 qh1Var, k93 k93Var2) {
        tt4.m10372G(qh1Var, k93Var, Integer.valueOf(i));
        tt4.m10369D(k93Var2);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m7233u(Object obj) {
        if (obj == null) {
            return;
        }
        px7.m8567c();
    }

    /* JADX INFO: renamed from: v */
    public static void m7234v(StringBuilder sb, float f, String str, float f2, String str2) {
        sb.append(f);
        sb.append(str);
        sb.append(f2);
        sb.append(str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m7235w(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }
}
