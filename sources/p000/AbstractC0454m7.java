package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: m7 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0454m7 {

    /* JADX INFO: renamed from: a */
    public static final l54 f20948a = yb4.m12578h(new C0856x1((byte) 11));

    /* JADX INFO: renamed from: b */
    public static final xk7 f20949b = new xk7("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}");

    /* JADX INFO: renamed from: a */
    public static final String m7106a(String str) {
        str.getClass();
        long j = -3750763034362895579L;
        for (byte b : ul8.m10753Q(str)) {
            j = (j ^ (((long) b) & 255)) * 1099511628211L;
        }
        vv6.m11125k(16);
        return jt4.m5874v(16, j);
    }

    /* JADX INFO: renamed from: b */
    public static final Object m7107b(C0565p7 c0565p7, pn1 pn1Var) {
        return e65.m2782O(p92.f26968a, new C0048b7(c0565p7, null, (byte) 1), pn1Var);
    }

    /* JADX INFO: renamed from: c */
    public static final gb6 m7108c(q56 q56Var, o86 o86Var, long j) {
        o86Var.getClass();
        String str = q56Var.f28383b;
        String str2 = q56Var.f28385d;
        long j2 = q56Var.f28387f;
        long jM7754m = nv4.m7754m(j, j2, j2 + 86400000);
        String str3 = q56Var.f28386e;
        String str4 = q56Var.f28384c;
        long j3 = q56Var.f28387f;
        long j4 = q56Var.f28388g;
        long j5 = j - j3;
        if (j5 < 0) {
            j5 = 0;
        }
        long jM7754m2 = nv4.m7754m(j4, 0L, Math.min(86400000L, j5 + 5000));
        ra6 ra6Var = q56Var.f28390i;
        String str5 = q56Var.f28391j;
        C0563p5 c0563p5 = q56Var.f28392k;
        if (c0563p5 == null) {
            c0563p5 = new C0563p5(EnumC0309i9.f14085q);
        }
        return new gb6(str, str2, jM7754m, str3, str4, j3, jM7754m2, o86Var, ra6Var, str5, c0563p5, q56Var.f28393l);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m7109d(C0563p5 c0563p5, String str) {
        boolean zM7112g;
        if (str == null || m7112g(str)) {
            EnumC0309i9 enumC0309i9 = c0563p5.f26819a;
            String str2 = c0563p5.f26820b;
            int iOrdinal = enumC0309i9.ordinal();
            if (iOrdinal == 2) {
                zM7112g = m7112g(str);
            } else if (iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
                zM7112g = m7111f(str2);
            } else {
                zM7112g = str2 == null || m7111f(str2);
            }
            if (zM7112g) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m7110e(t06 t06Var, long j) {
        String str;
        t06Var.getClass();
        String strMo7032b = t06Var.mo7032b();
        xk7 xk7Var = f20949b;
        if (xk7Var.m12222d(strMo7032b) && t06Var.mo7031a() >= j - 604800000 && t06Var.mo7031a() <= j + 300000) {
            boolean z = t06Var instanceof p06;
            l54 l54Var = f20948a;
            if (z) {
                iz7 iz7Var = ((p06) t06Var).f26555a;
                String str2 = iz7Var.f15440f;
                if (str2 != null && !nl8.m7654p0(str2) && iz7Var.f15440f.length() <= 128 && m7111f(iz7Var.f15436b) && r00.m9108q0(new String[]{"track", "artist", "album", "playlist"}).contains(iz7Var.f15437c) && m7112g(iz7Var.f15438d)) {
                    l54Var.getClass();
                    if (ul8.m10753Q(l54Var.m2764d(iz7.Companion.serializer(), iz7Var)).length <= 262144) {
                        return true;
                    }
                }
            } else if (t06Var instanceof s06) {
                s06 s06Var = (s06) t06Var;
                String str3 = s06Var.f31385b;
                if (!nl8.m7654p0(str3) && str3.length() <= 128 && m7111f(s06Var.f31387d) && m7112g(s06Var.f31388e)) {
                    return true;
                }
            } else if (t06Var instanceof m06) {
                fe9 fe9Var = ((m06) t06Var).f20643a;
                if (!nl8.m7654p0(fe9Var.mo3487c()) && fe9Var.mo3487c().length() <= 128 && ul8.m10753Q(l54Var.m2764d(fe9.Companion.serializer(), fe9Var)).length + 13 <= 262144) {
                    if (fe9Var instanceof xp2) {
                        xp2 xp2Var = (xp2) fe9Var;
                        if (m7111f(xp2Var.f40723e) && m7109d(xp2Var.f40724f, xp2Var.f40725g) && ((str = xp2Var.f40726h) == null || m7112g(str))) {
                            return true;
                        }
                    } else if (fe9Var instanceof qh7) {
                        qh7 qh7Var = (qh7) fe9Var;
                        long j2 = qh7Var.f28835e;
                        if (1000 <= j2 && j2 < 86400001 && m7112g(qh7Var.f28834d)) {
                            return true;
                        }
                    } else {
                        if (!(fe9Var instanceof gb6)) {
                            fr2.m3615n();
                            return false;
                        }
                        gb6 gb6Var = (gb6) fe9Var;
                        if (m7111f(gb6Var.f10821d) && xk7Var.m12222d(gb6Var.f10822e) && m7112g(gb6Var.f10827j) && m7109d(gb6Var.f10828k, gb6Var.f10829l)) {
                            long j3 = gb6Var.f10823f;
                            long j4 = gb6Var.f10820c;
                            if (j3 <= j4) {
                                long j5 = j4 - j3;
                                if (j5 <= 86400000) {
                                    long jMin = Math.min(86400000L, j5 + 5000);
                                    long j6 = gb6Var.f10824g;
                                    if (0 <= j6 && j6 <= jMin) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                fr2.m3615n();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m7111f(String str) {
        if (str != null && !nl8.m7654p0(str) && str.length() <= 512 && str.equals(nl8.m7639L0(str).toString())) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt >= ' ' && cCharAt != 127) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m7112g(String str) {
        return (str == null || nl8.m7654p0(str) || str.length() > 8192) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public static final C0565p7 m7113h(C0565p7 c0565p7, ArrayList arrayList) {
        Object next;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long j = ((q56) next).f28387f;
                do {
                    Object next2 = it.next();
                    long j2 = ((q56) next2).f28387f;
                    if (j < j2) {
                        next = next2;
                        j = j2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        q56 q56Var = (q56) next;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!z14.m12812k(((q56) obj).f28384c, q56Var != null ? q56Var.f28384c : null)) {
                arrayList2.add(obj);
            }
        }
        return C0565p7.m8317a(c0565p7, null, q56Var, null, arrayList2, 5);
    }
}
