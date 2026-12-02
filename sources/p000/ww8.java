package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ww8 {

    /* JADX INFO: renamed from: a */
    public final ky5 f39369a = i15.m4847q(null);

    /* JADX INFO: renamed from: b */
    public C0699st f39370b;

    /* JADX INFO: renamed from: c */
    public final de8 f39371c;

    public ww8(C0699st c0699st) {
        nw8 nw8Var = new nw8((byte) 1);
        c0699st.getClass();
        C0624qt c0624qt = new C0624qt(c0699st);
        ArrayList arrayList = c0624qt.f29310k;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            List list = (List) nw8Var.mo37c(((C0587pt) arrayList.get(i)).m8495a(Integer.MIN_VALUE));
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C0662rt c0662rt = (C0662rt) list.get(i2);
                arrayList3.add(new C0587pt(c0662rt.f31101b, c0662rt.f31102c, c0662rt.f31100a, c0662rt.f31103d));
            }
            xb1.m12045Y(arrayList2, arrayList3);
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        this.f39370b = c0624qt.m8933e();
        this.f39371c = new de8();
    }

    /* JADX INFO: renamed from: c */
    public static C0662rt m11698c(C0662rt c0662rt, sw8 sw8Var) {
        fd5 fd5Var = sw8Var.f32983b;
        int iM3455c = fd5Var.m3455c(fd5Var.f9236f - 1, false);
        if (c0662rt.f31101b < iM3455c) {
            return C0662rt.m9417a(c0662rt, null, 0, Math.min(c0662rt.f31102c, iM3455c), 11);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m11699a(int i, k93 k93Var) {
        byte b;
        boolean z;
        k93Var.m6067d0(1154651354);
        byte b2 = 2;
        int i2 = (k93Var.m6074h(this) ? 4 : 2) | i;
        boolean z2 = false;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            sd9 sd9Var = (sd9) k93Var.m6078j(oj1.f25536s);
            C0699st c0699st = this.f39370b;
            List listM9920a = c0699st.m9920a(c0699st.f32825j.length());
            int size = listM9920a.size();
            int i3 = 0;
            while (i3 < size) {
                C0662rt c0662rt = (C0662rt) listM9920a.get(i3);
                int i4 = c0662rt.f31101b;
                Object obj = c0662rt.f31100a;
                if (i4 != c0662rt.f31102c) {
                    k93Var.m6065c0(725478935);
                    Object objM6051Q = k93Var.m6051Q();
                    Object obj2 = ti1.f33974a;
                    if (objM6051Q == obj2) {
                        objM6051Q = new ee5();
                        k93Var.m6083l0(objM6051Q);
                    }
                    ee5 ee5Var = (ee5) objM6051Q;
                    ob5 ob5VarM12788B = z14.m12788B(lb5.f19503i, new xw7(this, c0662rt, (byte) 12));
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (objM6051Q2 == obj2) {
                        objM6051Q2 = new nw8(b2);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    ob5 ob5VarM63q = a25.m63q(e38.m2744b(ob5VarM12788B, z2, (y73) objM6051Q2).mo6714D(new ex8(new rg1(this, c0662rt, (byte) 21))), ee5Var);
                    kt6.f18576a.getClass();
                    ob5 ob5VarM4255x = gp4.m4255x(ob5VarM63q, kf2.f17768t);
                    boolean zM6074h = k93Var.m6074h(this) | k93Var.m6070f(c0662rt) | k93Var.m6074h(sd9Var);
                    Object objM6051Q3 = k93Var.m6051Q();
                    if (zM6074h || objM6051Q3 == obj2) {
                        objM6051Q3 = new my6(this, c0662rt, sd9Var);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    qz0.m9034a(ds7.m2499r(ob5VarM4255x, ee5Var, null, null, null, null, null, (w73) objM6051Q3, 508), k93Var, 0);
                    uo4 uo4Var = (uo4) obj;
                    xw8 xw8VarMo9909a = uo4Var.mo9909a();
                    if (xw8VarMo9909a == null || (xw8VarMo9909a.f40996a == null && xw8VarMo9909a.f40997b == null && xw8VarMo9909a.f40998c == null && xw8VarMo9909a.f40999d == null)) {
                        z = false;
                        k93Var.m6065c0(728331710);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(726303039);
                        Object objM6051Q4 = k93Var.m6051Q();
                        if (objM6051Q4 == obj2) {
                            objM6051Q4 = new vo4(ee5Var);
                            k93Var.m6083l0(objM6051Q4);
                        }
                        vo4 vo4Var = (vo4) objM6051Q4;
                        Object objM6051Q5 = k93Var.m6051Q();
                        if (objM6051Q5 == obj2) {
                            objM6051Q5 = new w05(vo4Var, null, (byte) 29);
                            k93Var.m6083l0(objM6051Q5);
                        }
                        ni0.m7556k((m83) objM6051Q5, k93Var, dc9.f5870a);
                        hy5 hy5Var = vo4Var.f37360b;
                        hy5 hy5Var2 = vo4Var.f37360b;
                        Boolean boolValueOf = Boolean.valueOf((hy5Var.m4727h() & 2) != 0);
                        Boolean boolValueOf2 = Boolean.valueOf((hy5Var2.m4727h() & 1) != 0);
                        Boolean boolValueOf3 = Boolean.valueOf((hy5Var2.m4727h() & 4) != 0);
                        xw8 xw8VarMo9909a2 = uo4Var.mo9909a();
                        ff8 ff8Var = xw8VarMo9909a2 != null ? xw8VarMo9909a2.f40996a : null;
                        xw8 xw8VarMo9909a3 = uo4Var.mo9909a();
                        ff8 ff8Var2 = xw8VarMo9909a3 != null ? xw8VarMo9909a3.f40997b : null;
                        xw8 xw8VarMo9909a4 = uo4Var.mo9909a();
                        ff8 ff8Var3 = xw8VarMo9909a4 != null ? xw8VarMo9909a4.f40998c : null;
                        xw8 xw8VarMo9909a5 = uo4Var.mo9909a();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, ff8Var, ff8Var2, ff8Var3, xw8VarMo9909a5 != null ? xw8VarMo9909a5.f40999d : null};
                        boolean zM6074h2 = k93Var.m6074h(this) | k93Var.m6070f(c0662rt);
                        Object objM6051Q6 = k93Var.m6051Q();
                        if (zM6074h2 || objM6051Q6 == obj2) {
                            objM6051Q6 = new xw7(this, c0662rt, vo4Var);
                            k93Var.m6083l0(objM6051Q6);
                        }
                        m11700b(objArr, (y73) objM6051Q6, k93Var, (i2 << 6) & 896);
                        z = false;
                        k93Var.m6090p(false);
                    }
                    k93Var.m6090p(z);
                } else {
                    z = z2;
                    k93Var.m6065c0(728345598);
                    k93Var.m6090p(z);
                }
                i3++;
                z2 = z;
                b2 = b2;
            }
            b = 1;
        } else {
            b = 1;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new as8(this, i, b);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11700b(Object[] objArr, y73 y73Var, k93 k93Var, int i) {
        k93Var.m6067d0(-2083052099);
        int i2 = (k93Var.m6074h(y73Var) ? 32 : 16) | i | (k93Var.m6074h(this) ? 256 : 128);
        k93Var.m6061a0(-358306546, Integer.valueOf(objArr.length));
        int i3 = i2 | (k93Var.m6066d(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i3 |= k93Var.m6074h(obj) ? 4 : 0;
        }
        k93Var.m6090p(false);
        if ((i3 & 14) == 0) {
            i3 |= 2;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            rf8 rf8Var = new rf8(2);
            ArrayList arrayList = rf8Var.f30415a;
            arrayList.add(y73Var);
            rf8Var.m9268a(objArr);
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean zM6074h = k93Var.m6074h(this) | ((i3 & 112) == 32);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                objM6051Q = new jw0(this, y73Var, (byte) 1);
                k93Var.m6083l0(objM6051Q);
            }
            ni0.m7552i(array, (y73) objM6051Q, k93Var);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new rw6((byte) 9, i, this, objArr, y73Var);
        }
    }
}
