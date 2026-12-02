package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class tc5 {
    /* JADX INFO: renamed from: A */
    public static void m10156A(StringBuilder sb, boolean z, String str, String str2, String str3) {
        sb.append(z);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    /* JADX INFO: renamed from: B */
    public static void m10157B(StringBuilder sb, boolean z, String str, boolean z2, String str2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        sb.append(str2);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ byte m10158a(int i) {
        if (i == 1) {
            return (byte) 0;
        }
        if (i == 2) {
            return (byte) 1;
        }
        if (i == 3) {
            return (byte) 2;
        }
        if (i == 4) {
            return (byte) 3;
        }
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static float m10159b(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    /* JADX INFO: renamed from: c */
    public static int m10160c(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    /* JADX INFO: renamed from: d */
    public static int m10161d(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    /* JADX INFO: renamed from: e */
    public static int m10162e(Map map, int i, int i2) {
        return (map.hashCode() + i) * i2;
    }

    /* JADX INFO: renamed from: f */
    public static sf1 m10163f(int i, k93 k93Var, boolean z) {
        k93Var.m6065c0(i);
        k93Var.m6090p(z);
        return new sf1();
    }

    /* JADX INFO: renamed from: g */
    public static if4 m10164g(k93 k93Var, ob5 ob5Var, qh1 qh1Var, float f, boolean z) {
        tt4.m10372G(qh1Var, k93Var, ob5Var);
        return new if4(f, z);
    }

    /* JADX INFO: renamed from: h */
    public static if4 m10165h(lb5 lb5Var, float f, k93 k93Var, float f2, boolean z) {
        xo4.m12268c(k93Var, ob8.m7974r(lb5Var, f));
        return new if4(f2, z);
    }

    /* JADX INFO: renamed from: i */
    public static String m10166i(char c, String str, String str2) {
        return str + str2 + c;
    }

    /* JADX INFO: renamed from: j */
    public static String m10167j(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    /* JADX INFO: renamed from: k */
    public static String m10168k(int i, String str, String str2) {
        return str + i + str2;
    }

    /* JADX INFO: renamed from: l */
    public static String m10169l(String str, int i, String str2, int i2, String str3) {
        return str + i + str2 + i2 + str3;
    }

    /* JADX INFO: renamed from: m */
    public static String m10170m(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    /* JADX INFO: renamed from: n */
    public static String m10171n(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: o */
    public static String m10172o(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    /* JADX INFO: renamed from: p */
    public static String m10173p(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    /* JADX INFO: renamed from: q */
    public static String m10174q(StringBuilder sb, boolean z, String str) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: r */
    public static StringBuilder m10175r(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    /* JADX INFO: renamed from: s */
    public static StringBuilder m10176s(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    /* JADX INFO: renamed from: t */
    public static StringBuilder m10177t(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(j);
        return sb;
    }

    /* JADX INFO: renamed from: u */
    public static StringBuilder m10178u(String str, int i, String str2, int i2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    /* JADX INFO: renamed from: v */
    public static void m10179v(k93 k93Var, int i, lb5 lb5Var, float f, k93 k93Var2) {
        k93Var.m6065c0(i);
        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, f));
    }

    /* JADX INFO: renamed from: w */
    public static void m10180w(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX INFO: renamed from: x */
    public static void m10181x(StringBuilder sb, long j, String str, String str2) {
        sb.append(j);
        sb.append(str);
        sb.append(str2);
    }

    /* JADX INFO: renamed from: y */
    public static void m10182y(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    /* JADX INFO: renamed from: z */
    public static void m10183z(StringBuilder sb, String str, String str2, boolean z, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(z);
        sb.append(str3);
    }
}
