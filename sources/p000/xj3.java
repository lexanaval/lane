package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xj3 {

    /* JADX INFO: renamed from: a */
    public static final wj3 f40401a = new wj3(1, (byte) 0);

    /* JADX INFO: renamed from: a */
    public static final float m12206a(long j, long j2) {
        float fM1010h = bc1.m1010h(j) - bc1.m1010h(j2);
        float fM1009g = bc1.m1009g(j) - bc1.m1009g(j2);
        float fM1007e = bc1.m1007e(j) - bc1.m1007e(j2);
        return (fM1007e * fM1007e) + (fM1009g * fM1009g) + (fM1010h * fM1010h);
    }

    /* JADX INFO: renamed from: b */
    public static final tj3 m12207b(bl9 bl9Var, ArrayList arrayList, List list) {
        ArrayList arrayListM12056g0 = xb1.m12056g0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayListM12056g0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListM12056g0.get(i2);
            i2++;
            bc1 bc1Var = ((cl9) obj).f4633b;
            if (bc1Var != null) {
                arrayList2.add(bc1Var);
            }
        }
        if (!arrayList2.isEmpty()) {
            long j = ((bc1) xb1.m12058i0(arrayList2)).f2457a;
            Iterator it = arrayList2.iterator();
            if (!it.hasNext()) {
                bf2.m1136e();
                return null;
            }
            Object next = it.next();
            if (it.hasNext()) {
                float fM12206a = m12206a(j, ((bc1) next).f2457a);
                do {
                    Object next2 = it.next();
                    float fM12206a2 = m12206a(j, ((bc1) next2).f2457a);
                    if (Float.compare(fM12206a, fM12206a2) < 0) {
                        next = next2;
                        fM12206a = fM12206a2;
                    }
                } while (it.hasNext());
            }
            list = zl5.m13005E(new bc1(m12208c(j)), new bc1(m12208c(((bc1) next).f2457a)));
        }
        ArrayList arrayList3 = new ArrayList(yb1.m12566V(arrayListM12056g0, 10));
        int size2 = arrayListM12056g0.size();
        while (i < size2) {
            Object obj2 = arrayListM12056g0.get(i);
            i++;
            arrayList3.add(((cl9) obj2).f4632a);
        }
        return new tj3(arrayList3, list, bl9Var.f2922g);
    }

    /* JADX INFO: renamed from: c */
    public static final long m12208c(long j) {
        if (jo7.m5780C(j) >= 0.45f) {
            return j;
        }
        float f = 0.0f;
        float f2 = 1.0f;
        for (int i = 0; i < 10; i++) {
            float f3 = (f + f2) / 2.0f;
            int i2 = bc1.f2456j;
            if (jo7.m5780C(jo7.m5779B(j, bc1.f2451e, f3)) < 0.45f) {
                f = f3;
            } else {
                f2 = f3;
            }
        }
        int i3 = bc1.f2456j;
        return jo7.m5779B(j, bc1.f2451e, f2);
    }

    /* JADX INFO: renamed from: d */
    public static final tj3 m12209d(qh3 qh3Var, k93 k93Var) {
        tj3 tj3Var;
        k93Var.m6065c0(-1235538929);
        Context context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
        ff7 ff7VarM217a = ab8.m217a(context);
        e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
        ce4 ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
        boolean zM6070f = k93Var.m6070f(qh3Var != null ? qh3Var.f28816i : null);
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (zM6070f || objM6051Q == obj) {
            List list = yh3.f41879a;
            List list2 = qh3Var != null ? qh3Var.f28816i : null;
            if (list2 == null) {
                list2 = wn2.f38991i;
            }
            List listM12033M0 = xb1.m12033M0(list2, yh3.f41879a.size());
            ArrayList arrayList = new ArrayList(yb1.m12566V(listM12033M0, 10));
            Iterator it = listM12033M0.iterator();
            while (it.hasNext()) {
                arrayList.add(((qj3) it.next()).f28893c);
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                if (!nl8.m7654p0((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            objM6051Q = xb1.m12040T0(xb1.m12044X0(arrayList2));
            k93Var.m6083l0(objM6051Q);
        }
        List list3 = (List) objM6051Q;
        if (list3.isEmpty()) {
            tj3Var = tj3.f34045d;
        } else {
            boolean zM6070f2 = k93Var.m6070f(ff7VarM217a);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == obj) {
                Object objM3681c = f40401a.m3681c(ff7VarM217a);
                if (objM3681c == null) {
                    fr2.m3619r("Required value was null.");
                    return null;
                }
                objM6051Q2 = (bl9) objM3681c;
                k93Var.m6083l0(objM6051Q2);
            }
            bl9 bl9Var = (bl9) objM6051Q2;
            boolean zM6070f3 = k93Var.m6070f(list3) | k93Var.m6070f(bl9Var);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q3 == obj) {
                ArrayList arrayList3 = new ArrayList(yb1.m12566V(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList3.add((cl9) bl9Var.m3681c((String) it2.next()));
                }
                objM6051Q3 = m12207b(bl9Var, arrayList3, tj3.f34045d.f34047b);
                k93Var.m6083l0(objM6051Q3);
            }
            tj3 tj3Var2 = (tj3) objM6051Q3;
            Object[] objArr = {list3, bl9Var, e42Var, ce4Var};
            boolean zM6074h = k93Var.m6074h(list3) | k93Var.m6074h(bl9Var) | k93Var.m6074h(context) | k93Var.m6074h(ff7VarM217a) | k93Var.m6070f(e42Var) | k93Var.m6066d(ce4Var.ordinal());
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h || objM6051Q4 == obj) {
                Object h60Var = new h60(list3, bl9Var, context, ff7VarM217a, e42Var, ce4Var, null);
                k93Var.m6083l0(h60Var);
                objM6051Q4 = h60Var;
            }
            tj3Var = (tj3) vz4.m11210x(tj3Var2, objArr, (m83) objM6051Q4, k93Var).getValue();
        }
        k93Var.m6090p(false);
        return tj3Var;
    }
}
