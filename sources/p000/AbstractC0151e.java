package p000;

import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: renamed from: e */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0151e {

    /* JADX INFO: renamed from: a */
    public static final k41 f6958a;

    /* JADX INFO: renamed from: b */
    public static final k41 f6959b;

    /* JADX INFO: renamed from: c */
    public static final k41 f6960c;

    /* JADX INFO: renamed from: d */
    public static final k41 f6961d;

    /* JADX INFO: renamed from: e */
    public static final k41 f6962e;

    static {
        k41 k41Var = k41.f17258l;
        f6958a = C0769up.m10779s("/");
        f6959b = C0769up.m10779s("\\");
        f6960c = C0769up.m10779s("/\\");
        f6961d = C0769up.m10779s(".");
        f6962e = C0769up.m10779s("..");
    }

    /* JADX INFO: renamed from: a */
    public static final hz5 m2712a(hz5 hz5Var, hz5 hz5Var2, boolean z) {
        hz5Var2.getClass();
        if (m2714c(hz5Var2) != -1 || hz5Var2.m4805f() != null) {
            return hz5Var2;
        }
        k41 k41VarM2713b = m2713b(hz5Var);
        if (k41VarM2713b == null && (k41VarM2713b = m2713b(hz5Var2)) == null) {
            k41VarM2713b = m2717f(hz5.f13543j);
        }
        s01 s01Var = new s01();
        s01Var.m9464S(hz5Var.f13544i);
        if (s01Var.f31374j > 0) {
            s01Var.m9464S(k41VarM2713b);
        }
        s01Var.m9464S(hz5Var2.f13544i);
        return m2715d(s01Var, z);
    }

    /* JADX INFO: renamed from: b */
    public static final k41 m2713b(hz5 hz5Var) {
        k41 k41Var = hz5Var.f13544i;
        k41 k41Var2 = f6958a;
        if (k41.m6013g(k41Var, k41Var2) != -1) {
            return k41Var2;
        }
        k41 k41Var3 = hz5Var.f13544i;
        k41 k41Var4 = f6959b;
        if (k41.m6013g(k41Var3, k41Var4) != -1) {
            return k41Var4;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final int m2714c(hz5 hz5Var) {
        k41 k41Var = hz5Var.f13544i;
        if (k41Var.mo1486d() != 0) {
            if (k41Var.mo1490i(0) != 47) {
                if (k41Var.mo1490i(0) == 92) {
                    if (k41Var.mo1486d() > 2 && k41Var.mo1490i(1) == 92) {
                        k41 k41Var2 = f6959b;
                        k41Var2.getClass();
                        int iMo1488f = k41Var.mo1488f(2, k41Var2.f17259i);
                        return iMo1488f == -1 ? k41Var.mo1486d() : iMo1488f;
                    }
                } else if (k41Var.mo1486d() > 2 && k41Var.mo1490i(1) == 58 && k41Var.mo1490i(2) == 92) {
                    char cMo1490i = (char) k41Var.mo1490i(0);
                    if ('a' <= cMo1490i && cMo1490i < '{') {
                        return 3;
                    }
                    if ('A' <= cMo1490i && cMo1490i < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:77:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0113  */
    /* JADX WARN: Code duplicated, block: B:82:0x0128  */
    /* JADX WARN: Code duplicated, block: B:92:0x010a A[EDGE_INSN: B:92:0x010a->B:75:0x010a BREAK  A[LOOP:1: B:48:0x00a6->B:106:0x00a6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00f8 A[SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final hz5 m2715d(s01 s01Var, boolean z) throws EOFException {
        k41 k41Var;
        long j;
        char cM9475i;
        boolean z2;
        ArrayList arrayList;
        boolean zM9479r;
        k41 k41Var2;
        int size;
        int i;
        long jM9477l;
        k41 k41VarM9481u;
        k41 k41Var3;
        s01 s01Var2 = new s01();
        k41 k41VarM2716e = null;
        int i2 = 0;
        while (true) {
            if (!s01Var.mo5431k(0L, f6958a)) {
                k41Var = f6959b;
                if (!s01Var.mo5431k(0L, k41Var)) {
                    break;
                }
            }
            byte b = s01Var.readByte();
            if (k41VarM2716e == null) {
                k41VarM2716e = m2716e(b);
            }
            i2++;
        }
        boolean z3 = i2 >= 2 && z14.m12812k(k41VarM2716e, k41Var);
        k41 k41Var4 = f6960c;
        if (z3) {
            k41VarM2716e.getClass();
            s01Var2.m9464S(k41VarM2716e);
            s01Var2.m9464S(k41VarM2716e);
        } else {
            if (i2 <= 0) {
                long jM9477l2 = s01Var.m9477l(k41Var4);
                if (k41VarM2716e == null) {
                    k41VarM2716e = jM9477l2 == -1 ? m2717f(hz5.f13543j) : m2716e(s01Var.m9475i(jM9477l2));
                }
                if (z14.m12812k(k41VarM2716e, k41Var) && s01Var.f31374j >= 2) {
                    j = -1;
                    if (s01Var.m9475i(1L) == 58 && (('a' <= (cM9475i = (char) s01Var.m9475i(0L)) && cM9475i < '{') || ('A' <= cM9475i && cM9475i < '['))) {
                        if (jM9477l2 == 2) {
                            s01Var2.mo2418R(3L, s01Var);
                        } else {
                            s01Var2.mo2418R(2L, s01Var);
                        }
                    }
                }
                if (s01Var2.f31374j > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList = new ArrayList();
                while (true) {
                    zM9479r = s01Var.m9479r();
                    k41Var2 = f6961d;
                    if (!zM9479r) {
                        break;
                    }
                    jM9477l = s01Var.m9477l(k41Var4);
                    if (jM9477l == j) {
                        k41VarM9481u = s01Var.m9481u(s01Var.f31374j);
                    } else {
                        k41VarM9481u = s01Var.m9481u(jM9477l);
                        s01Var.readByte();
                    }
                    k41Var3 = f6962e;
                    if (z14.m12812k(k41VarM9481u, k41Var3)) {
                        if (z2 || !arrayList.isEmpty()) {
                            if (z || (!z2 && (arrayList.isEmpty() || z14.m12812k(xb1.m12067r0(arrayList), k41Var3)))) {
                                arrayList.add(k41VarM9481u);
                            } else if (!z3 || arrayList.size() != 1) {
                                xb1.m12025E0(arrayList);
                            }
                        }
                    } else if (z14.m12812k(k41VarM9481u, k41Var2) && !z14.m12812k(k41VarM9481u, k41.f17258l)) {
                        arrayList.add(k41VarM9481u);
                    }
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    if (i > 0) {
                        s01Var2.m9464S(k41VarM2716e);
                    }
                    s01Var2.m9464S((k41) arrayList.get(i));
                }
                if (s01Var2.f31374j == 0) {
                    s01Var2.m9464S(k41Var2);
                }
                return new hz5(s01Var2.m9481u(s01Var2.f31374j));
            }
            k41VarM2716e.getClass();
            s01Var2.m9464S(k41VarM2716e);
        }
        j = -1;
        if (s01Var2.f31374j > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        arrayList = new ArrayList();
        while (true) {
            zM9479r = s01Var.m9479r();
            k41Var2 = f6961d;
            if (!zM9479r) {
                break;
                break;
            }
            jM9477l = s01Var.m9477l(k41Var4);
            if (jM9477l == j) {
                k41VarM9481u = s01Var.m9481u(s01Var.f31374j);
            } else {
                k41VarM9481u = s01Var.m9481u(jM9477l);
                s01Var.readByte();
            }
            k41Var3 = f6962e;
            if (z14.m12812k(k41VarM9481u, k41Var3)) {
                if (z2) {
                }
                if (z) {
                }
                arrayList.add(k41VarM9481u);
            } else if (z14.m12812k(k41VarM9481u, k41Var2)) {
            }
        }
        size = arrayList.size();
        while (i < size) {
            if (i > 0) {
                s01Var2.m9464S(k41VarM2716e);
            }
            s01Var2.m9464S((k41) arrayList.get(i));
        }
        if (s01Var2.f31374j == 0) {
            s01Var2.m9464S(k41Var2);
        }
        return new hz5(s01Var2.m9481u(s01Var2.f31374j));
    }

    /* JADX INFO: renamed from: e */
    public static final k41 m2716e(byte b) {
        if (b == 47) {
            return f6958a;
        }
        if (b == 92) {
            return f6959b;
        }
        fr2.m3618q(ov6.m8185m(b, "not a directory separator: "));
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final k41 m2717f(String str) {
        if (z14.m12812k(str, "/")) {
            return f6958a;
        }
        if (z14.m12812k(str, "\\")) {
            return f6959b;
        }
        fr2.m3618q(wv8.m11686e("not a directory separator: ", str));
        return null;
    }
}
