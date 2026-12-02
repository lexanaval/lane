package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iv3 {

    /* JADX INFO: renamed from: a */
    public static final long f15262a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final ArrayList f15263b = xb1.m12073x0(zl5.m13004D(null), jv3.f16818p);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m5321a(jv3 jv3Var, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        float f;
        ArrayList arrayList;
        byte b;
        String strName;
        k93Var.m6067d0(-2117759576);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (k93Var.m6066d(jv3Var == null ? -1 : jv3Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        int i4 = i2;
        byte b2 = 0;
        if (k93Var.m6053T(i4 & 1, (i4 & 19) != 18)) {
            k93Var.m6065c0(647550315);
            ArrayList arrayList2 = f15263b;
            ArrayList arrayList3 = new ArrayList(yb1.m12566V(arrayList2, 10));
            int size = arrayList2.size();
            int i5 = 0;
            while (true) {
                f = 1.0f;
                if (i5 >= size) {
                    break;
                }
                int i6 = i5 + 1;
                jv3 jv3Var2 = (jv3) arrayList2.get(i5);
                f = jv3Var2 != jv3Var ? 0.0f : 1.0f;
                k99 k99VarM11780Q = x11.m11780Q(400, 0, cf2.f4164a, 2);
                if (jv3Var2 == null || (strName = jv3Var2.name()) == null) {
                    strName = "neutral";
                }
                arrayList3.add(AbstractC0622qr.m8873b(f, k99VarM11780Q, "import-glow-".concat(strName), k93Var, 0, 20));
                i5 = i6;
                arrayList2 = arrayList2;
            }
            ArrayList arrayList4 = arrayList2;
            k93Var.m6090p(false);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            k93Var.m6065c0(1980997863);
            int size2 = arrayList4.size();
            int i7 = 0;
            int i8 = 0;
            while (i7 < size2) {
                ArrayList arrayList5 = arrayList4;
                Object obj = arrayList5.get(i7);
                int i9 = i7 + 1;
                int i10 = i8 + 1;
                if (i8 < 0) {
                    zl5.m13018R();
                    throw null;
                }
                jv3 jv3Var3 = (jv3) obj;
                boolean zM6066d = k93Var.m6066d(jv3Var3 == null ? -1 : jv3Var3.ordinal());
                Object objM6051Q = k93Var.m6051Q();
                lb5 lb5Var = lb5.f19503i;
                Object obj2 = ti1.f33974a;
                if (zM6066d || objM6051Q == obj2) {
                    objM6051Q = k15.m5965v(lb5Var, f15262a, zl5.m13004D(new pe8(jv3Var3 != null ? jv3Var3.f16820j : jo7.m5801h(4281611316L), 4539628427573775565L, 1.2f, 0.65f, jv3Var3 == null ? 0.7f : 0.1f)), null, 12);
                    k93Var.m6083l0(objM6051Q);
                }
                ob5 ob5Var2 = (ob5) objM6051Q;
                ob5 ob5VarM7960d = ob8.m7960d(lb5Var, f);
                boolean zM6066d2 = k93Var.m6066d(jv3Var3 == null ? -1 : jv3Var3.ordinal()) | ((i4 & 14) == i3) | k93Var.m6074h(arrayList3) | k93Var.m6066d(i8);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6066d2 || objM6051Q2 == obj2) {
                    arrayList = arrayList3;
                    b = 0;
                    Object o42Var = new o42((byte) 2, i8, jv3Var3, jv3Var, arrayList);
                    k93Var.m6083l0(o42Var);
                    objM6051Q2 = o42Var;
                } else {
                    arrayList = arrayList3;
                    b = 0;
                }
                ob5 ob5VarM6766s = ld0.m6766s(ob5VarM7960d, (y73) objM6051Q2);
                boolean zM6066d3 = k93Var.m6066d(i8) | k93Var.m6074h(arrayList);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6066d3 || objM6051Q3 == obj2) {
                    objM6051Q3 = new hv3(i8, arrayList, b);
                    k93Var.m6083l0(objM6051Q3);
                }
                qz0.m9034a(z14.m12788B(ob5VarM6766s, (y73) objM6051Q3).mo6714D(ob5Var2), k93Var, b);
                arrayList3 = arrayList;
                i7 = i9;
                arrayList4 = arrayList5;
                b2 = b;
                i8 = i10;
                f = 1.0f;
                i3 = 4;
            }
            k93Var.m6090p(b2);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0773ut(jv3Var, ob5Var, i, (byte) 11);
        }
    }
}
