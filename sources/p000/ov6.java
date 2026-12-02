package p000;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class ov6 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f26357a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109};

    /* JADX INFO: renamed from: A */
    public static void m8170A(k93 k93Var, boolean z, lb5 lb5Var, float f, k93 k93Var2) {
        k93Var.m6090p(z);
        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, f));
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ int m8171B(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ int[] m8172C(int i) {
        int[] iArr = new int[i];
        System.arraycopy(f26357a, 0, iArr, 0, i);
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m8173a(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static float m8174b(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    /* JADX INFO: renamed from: c */
    public static int m8175c(Set set, int i, int i2) {
        return (set.hashCode() + i) * i2;
    }

    /* JADX INFO: renamed from: d */
    public static sf1 m8176d(Object obj) {
        yy4.m12769w(obj);
        return new sf1();
    }

    /* JADX INFO: renamed from: e */
    public static sf1 m8177e(String str) {
        sy3.m9966c(str);
        return new sf1();
    }

    /* JADX INFO: renamed from: f */
    public static ew2 m8178f(int i, k93 k93Var, boolean z) {
        k93Var.m6065c0(i);
        ew2 ew2Var = new ew2();
        k93Var.m6090p(z);
        return ew2Var;
    }

    /* JADX INFO: renamed from: g */
    public static ob5 m8179g(k93 k93Var, boolean z, boolean z2, lb5 lb5Var, float f) {
        k93Var.m6090p(z);
        k93Var.m6090p(z2);
        return ob8.m7964h(lb5Var, f);
    }

    /* JADX INFO: renamed from: h */
    public static ob5 m8180h(lb5 lb5Var, float f, k93 k93Var, lb5 lb5Var2, float f2) {
        xo4.m12268c(k93Var, ob8.m7964h(lb5Var, f));
        return ob8.m7962f(lb5Var2, f2);
    }

    /* JADX INFO: renamed from: i */
    public static ClassCastException m8181i(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    /* JADX INFO: renamed from: j */
    public static Long m8182j(za1 za1Var) {
        return Long.valueOf(za1Var.mo6876m().m12c());
    }

    /* JADX INFO: renamed from: k */
    public static Object m8183k(Class cls, qx7 qx7Var, cl8 cl8Var, by5 by5Var, k93 k93Var) {
        Object objM9028e = qx7Var.m9028e(fk7.m3566a(cls), by5Var, cl8Var);
        k93Var.m6083l0(objM9028e);
        return objM9028e;
    }

    /* JADX INFO: renamed from: l */
    public static String m8184l(float f, String str, String str2) {
        return str + f + str2;
    }

    /* JADX INFO: renamed from: m */
    public static String m8185m(int i, String str) {
        return str + i;
    }

    /* JADX INFO: renamed from: n */
    public static String m8186n(Object obj, String str) {
        return (str + obj).toString();
    }

    /* JADX INFO: renamed from: o */
    public static String m8187o(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: p */
    public static StringBuilder m8188p(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    /* JADX INFO: renamed from: q */
    public static HashMap m8189q(Class cls, t80 t80Var) {
        HashMap map = new HashMap();
        map.put(cls, t80Var);
        return map;
    }

    /* JADX INFO: renamed from: r */
    public static Iterator m8190r(k93 k93Var, ob5 ob5Var, qh1 qh1Var, int i, List list) {
        tt4.m10372G(qh1Var, k93Var, ob5Var);
        k93Var.m6065c0(i);
        return list.iterator();
    }

    /* JADX INFO: renamed from: s */
    public static Map m8191s(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    /* JADX INFO: renamed from: t */
    public static Set m8192t(String str) {
        return i15.m4855y(new rd4(str));
    }

    /* JADX INFO: renamed from: u */
    public static void m8193u(long j, String str, StringBuilder sb) {
        sb.append((Object) bc1.m1011i(j));
        sb.append(str);
    }

    /* JADX INFO: renamed from: v */
    public static void m8194v(oa1 oa1Var, long j) {
        oa1Var.m7923v().mo9349q();
        oa1Var.m7907Y(j);
    }

    /* JADX INFO: renamed from: w */
    public static void m8195w(k93 k93Var, boolean z, lb5 lb5Var, float f, k93 k93Var2) {
        k93Var.m6090p(z);
        xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, f));
    }

    /* JADX INFO: renamed from: x */
    public static void m8196x(k93 k93Var, boolean z, boolean z2, boolean z3) {
        k93Var.m6090p(z);
        k93Var.m6090p(z2);
        k93Var.m6090p(z3);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m8197y(String str, String str2, Bundle bundle) {
        bundle.getClass();
        str.getClass();
        return bundle.containsKey(str2);
    }

    /* JADX INFO: renamed from: z */
    public static float m8198z(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }
}
