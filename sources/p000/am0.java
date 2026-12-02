package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class am0 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f1050i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f1051j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f1052k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f1053l;

    public /* synthetic */ am0(Object obj, Object obj2, Object obj3, byte b) {
        this.f1050i = b;
        this.f1051j = obj;
        this.f1052k = obj2;
        this.f1053l = obj3;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        String str;
        byte b = this.f1050i;
        dc4 dc4Var = te4.f33812a0;
        lb5 lb5Var = lb5.f19503i;
        C0769up c0769up = ti1.f33974a;
        dc9 dc9Var = dc9.f5870a;
        Object obj5 = this.f1052k;
        Object obj6 = this.f1053l;
        Object obj7 = this.f1051j;
        switch (b) {
            case 0:
                ob5 ob5Var = (ob5) obj;
                long j = ((bc1) obj2).f2457a;
                k93 k93Var = (k93) obj3;
                int iIntValue = ((Number) obj4).intValue();
                ob5Var.getClass();
                int i = (iIntValue & 6) == 0 ? (k93Var.m6070f(ob5Var) ? 4 : 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i |= k93Var.m6068e(j) ? 32 : 16;
                }
                if (!k93Var.m6053T(i & 1, (i & 147) != 146)) {
                    k93Var.m6056W();
                } else {
                    bm0.m1216b((cm0) obj7, j, (w73) obj5, (w73) obj6, ob5Var, k93Var, cm0.f4635i | (i & 112) | ((i << 12) & 57344));
                }
                break;
            case 1:
                pg4 pg4Var = (pg4) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                k93 k93Var2 = (k93) obj3;
                int iIntValue3 = ((Number) obj4).intValue();
                ug2 ug2Var = (ug2) obj6;
                int i2 = (iIntValue3 & 6) == 0 ? (k93Var2.m6070f(pg4Var) ? 4 : 2) | iIntValue3 : iIntValue3;
                if ((iIntValue3 & 48) == 0) {
                    i2 |= k93Var2.m6066d(iIntValue2) ? 32 : 16;
                }
                if (!k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    k93Var2.m6056W();
                } else {
                    wj2 wj2Var = (wj2) ((List) obj7).get(iIntValue2);
                    k93Var2.m6065c0(1435717168);
                    String str2 = wj2Var.f38837b;
                    String str3 = wj2Var.f38838c;
                    C0765ul c0765ul = (C0765ul) ((Map) obj5).get(wj2Var.f38841f);
                    Long l = wj2Var.f38840e;
                    String strM3707b = l != null ? fw8.m3707b(l.longValue()) : null;
                    if (strM3707b == null) {
                        strM3707b = "";
                    }
                    lk2.m6868f(str2, str3, c0765ul, strM3707b, Integer.valueOf(wj2Var.f38839d), false, k93Var2, 0, 32);
                    if (ug2Var == null || !z14.m12812k(ug2Var.f35636a, wj2Var.f38836a)) {
                        z = false;
                        k93Var2.m6065c0(1435954534);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(1435877654);
                        lk2.m6866d(ug2Var.f35637b, true, k93Var2, 48);
                        z = false;
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(z);
                }
                break;
            case 2:
                pg4 pg4Var2 = (pg4) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                k93 k93Var3 = (k93) obj3;
                int iIntValue5 = ((Number) obj4).intValue();
                jj2 jj2Var = (jj2) obj5;
                int i3 = (iIntValue5 & 6) == 0 ? (k93Var3.m6070f(pg4Var2) ? 4 : 2) | iIntValue5 : iIntValue5;
                if ((iIntValue5 & 48) == 0) {
                    i3 |= k93Var3.m6066d(iIntValue4) ? 32 : 16;
                }
                if (!k93Var3.m6053T(i3 & 1, (i3 & 147) != 146)) {
                    k93Var3.m6056W();
                } else {
                    xf2 xf2Var = (xf2) ((ArrayList) obj7).get(iIntValue4);
                    k93Var3.m6065c0(-1918286334);
                    if2 if2Var = (if2) s05.m9516o(xf2Var.f40225a, jj2Var.f16297f);
                    boolean z2 = jj2Var.f16306o.contains(mf2.f22139l) && jj2Var.f16292a.f32283m.contains(if2Var.f14471a);
                    String str4 = if2Var.f14472b;
                    C0765ul c0765ul2 = (C0765ul) ((Map) obj6).get(if2Var.f14471a);
                    String str5 = "";
                    if (!z2) {
                        Long l2 = if2Var.f14474d;
                        String strM3707b2 = l2 != null ? fw8.m3707b(l2.longValue()) : null;
                        if (strM3707b2 != null) {
                            str5 = strM3707b2;
                        }
                    }
                    lk2.m6868f(str4, "", c0765ul2, str5, null, true, k93Var3, 196656, 16);
                    k93Var3.m6090p(false);
                }
                break;
            case 3:
                pg4 pg4Var3 = (pg4) obj;
                int iIntValue6 = ((Number) obj2).intValue();
                k93 k93Var4 = (k93) obj3;
                int iIntValue7 = ((Number) obj4).intValue();
                y73 y73Var = (y73) obj6;
                int i4 = (iIntValue7 & 6) == 0 ? (k93Var4.m6070f(pg4Var3) ? 4 : 2) | iIntValue7 : iIntValue7;
                if ((iIntValue7 & 48) == 0) {
                    i4 |= k93Var4.m6066d(iIntValue6) ? 32 : 16;
                }
                if (!k93Var4.m6053T(i4 & 1, (i4 & 147) != 146)) {
                    k93Var4.m6056W();
                } else {
                    c43 c43Var = (c43) ((List) obj7).get(iIntValue6);
                    k93Var4.m6065c0(1839817422);
                    v27 v27Var = (v27) ((Map) obj5).get(c43Var.f3686a);
                    boolean zM6070f = k93Var4.m6070f(y73Var) | k93Var4.m6074h(c43Var);
                    Object objM6051Q = k93Var4.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new o43(y73Var, c43Var, (byte) 1);
                        k93Var4.m6083l0(objM6051Q);
                    }
                    ni0.m7540a(c43Var, v27Var, (w73) objM6051Q, k93Var4, 0);
                    k93Var4.m6090p(false);
                }
                break;
            case 4:
                pg4 pg4Var4 = (pg4) obj;
                int iIntValue8 = ((Number) obj2).intValue();
                k93 k93Var5 = (k93) obj3;
                int iIntValue9 = ((Number) obj4).intValue();
                y73 y73Var2 = (y73) obj6;
                int i5 = (iIntValue9 & 6) == 0 ? (k93Var5.m6070f(pg4Var4) ? 4 : 2) | iIntValue9 : iIntValue9;
                if ((iIntValue9 & 48) == 0) {
                    i5 |= k93Var5.m6066d(iIntValue8) ? 32 : 16;
                }
                if (!k93Var5.m6053T(i5 & 1, (i5 & 147) != 146)) {
                    k93Var5.m6056W();
                } else {
                    tk4 tk4Var = (tk4) ((cq2) obj7).get(iIntValue8);
                    k93Var5.m6065c0(1866119549);
                    boolean z3 = ((tk4) obj5) == tk4Var;
                    ob5 ob5VarM7964h = ob8.m7964h(lb5Var, 48.0f);
                    tr7 tr7Var = new tr7(4);
                    boolean zM6070f2 = k93Var5.m6070f(y73Var2) | k93Var5.m6066d(tk4Var.ordinal());
                    Object objM6051Q2 = k93Var5.m6051Q();
                    if (zM6070f2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0199fa(y73Var2, tk4Var, (byte) 8);
                        k93Var5.m6083l0(objM6051Q2);
                    }
                    ob5 ob5VarM4742C0 = hz0.m4742C0(ob5VarM7964h, z3, false, tr7Var, (w73) objM6051Q2, 10);
                    mx0 mx0Var = fv7.f10109n;
                    s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                    int iHashCode = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l = k93Var5.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var5, ob5VarM4742C0);
                    ni1.f23866d.getClass();
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(dc4Var);
                    } else {
                        k93Var5.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var5, s15VarM9036c);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var5, numValueOf);
                    tt4.m10369D(k93Var5);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P);
                    ob5 ob5VarM7531R = ni0.m7531R(kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob8.m7964h(lb5Var, 36.0f), ot7.m8136b(18.0f)), z3 ? bc1.f2451e : jo7.m5801h(4279374354L), e65.f7205r), 1.0f, z3 ? bc1.f2451e : qm4.f28992b, ot7.m8136b(18.0f)), 18.0f, 0.0f, 2);
                    s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                    int iHashCode2 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l2 = k93Var5.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var5, ob5VarM7531R);
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(dc4Var);
                    } else {
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var5, s15VarM9036c2);
                    tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var5, qh1Var3, k93Var5);
                    tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P2);
                    pw8.m8565b(ec4.m2880a(tk4Var.f34218i, new Object[0], k93Var5), null, z3 ? bc1.f2448b : qm4.f28991a, qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var5, 1597440, 0, 261930);
                    ov6.m8196x(k93Var5, true, true, false);
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                pg4 pg4Var5 = (pg4) obj;
                int iIntValue10 = ((Number) obj2).intValue();
                k93 k93Var6 = (k93) obj3;
                int iIntValue11 = ((Number) obj4).intValue();
                y73 y73Var3 = (y73) obj6;
                int i6 = (iIntValue11 & 6) == 0 ? (k93Var6.m6070f(pg4Var5) ? 4 : 2) | iIntValue11 : iIntValue11;
                if ((iIntValue11 & 48) == 0) {
                    i6 |= k93Var6.m6066d(iIntValue10) ? 32 : 16;
                }
                if (!k93Var6.m6053T(i6 & 1, (i6 & 147) != 146)) {
                    k93Var6.m6056W();
                } else {
                    lp5 lp5Var = (lp5) ((cq2) obj7).get(iIntValue10);
                    k93Var6.m6065c0(-1455383627);
                    boolean z4 = ((iq5) obj5).f15031f == lp5Var;
                    ob5 ob5VarM7964h2 = ob8.m7964h(lb5Var, 48.0f);
                    tr7 tr7Var2 = new tr7(4);
                    boolean zM6070f3 = k93Var6.m6070f(y73Var3) | k93Var6.m6066d(lp5Var.ordinal());
                    Object objM6051Q3 = k93Var6.m6051Q();
                    if (zM6070f3 || objM6051Q3 == c0769up) {
                        objM6051Q3 = new C0199fa(y73Var3, lp5Var, (byte) 10);
                        k93Var6.m6083l0(objM6051Q3);
                    }
                    ob5 ob5VarM8834C = qp4.m8834C(ob5VarM7964h2, 0.0f, false, null, tr7Var2, (w73) objM6051Q3, 7);
                    boolean zM6072g = k93Var6.m6072g(z4);
                    Object objM6051Q4 = k93Var6.m6051Q();
                    if (zM6072g || objM6051Q4 == c0769up) {
                        objM6051Q4 = new zp5(z4);
                        k93Var6.m6083l0(objM6051Q4);
                    }
                    ob5 ob5VarM2744b = e38.m2744b(ob5VarM8834C, false, (y73) objM6051Q4);
                    mx0 mx0Var2 = fv7.f10109n;
                    s15 s15VarM9036c3 = qz0.m9036c(mx0Var2, false);
                    int iHashCode3 = Long.hashCode(k93Var6.f17470T);
                    n16 n16VarM6082l3 = k93Var6.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var6, ob5VarM2744b);
                    ni1.f23866d.getClass();
                    k93Var6.m6071f0();
                    if (k93Var6.f17469S) {
                        k93Var6.m6080k(dc4Var);
                    } else {
                        k93Var6.m6089o0();
                    }
                    qh1 qh1Var5 = fv7.f10075F;
                    tt4.m10372G(qh1Var5, k93Var6, s15VarM9036c3);
                    qh1 qh1Var6 = fv7.f10074E;
                    tt4.m10372G(qh1Var6, k93Var6, n16VarM6082l3);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    qh1 qh1Var7 = fv7.f10076G;
                    tt4.m10372G(qh1Var7, k93Var6, numValueOf2);
                    tt4.m10369D(k93Var6);
                    qh1 qh1Var8 = fv7.f10073D;
                    tt4.m10372G(qh1Var8, k93Var6, ob5VarM11941P3);
                    ob5 ob5VarM7531R2 = ni0.m7531R(kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob8.m7964h(lb5Var, 38.0f), ot7.m8136b(20.0f)), z4 ? bc1.f2451e : cq5.f4950b, e65.f7205r), 1.0f, z4 ? bc1.f2451e : cq5.f4952d, ot7.m8136b(20.0f)), 18.0f, 0.0f, 2);
                    s15 s15VarM9036c4 = qz0.m9036c(mx0Var2, false);
                    int iHashCode4 = Long.hashCode(k93Var6.f17470T);
                    n16 n16VarM6082l4 = k93Var6.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var6, ob5VarM7531R2);
                    k93Var6.m6071f0();
                    if (k93Var6.f17469S) {
                        k93Var6.m6080k(dc4Var);
                    } else {
                        k93Var6.m6089o0();
                    }
                    tt4.m10372G(qh1Var5, k93Var6, s15VarM9036c4);
                    tt4.m10372G(qh1Var6, k93Var6, n16VarM6082l4);
                    ml1.m7232t(iHashCode4, k93Var6, qh1Var7, k93Var6);
                    tt4.m10372G(qh1Var8, k93Var6, ob5VarM11941P4);
                    pw8.m8565b(ec4.m2880a(lp5Var.f20181i, new Object[0], k93Var6), null, z4 ? bc1.f2448b : cq5.f4951c, qu4.m8959o(14), null, null, cp4.m1997D(k93Var6), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var6, 24576, 0, 261994);
                    ov6.m8196x(k93Var6, true, true, false);
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                vf4 vf4Var = (vf4) obj;
                int iIntValue12 = ((Number) obj2).intValue();
                k93 k93Var7 = (k93) obj3;
                int iIntValue13 = ((Number) obj4).intValue();
                y73 y73Var4 = (y73) obj6;
                int i7 = (iIntValue13 & 6) == 0 ? (k93Var7.m6070f(vf4Var) ? 4 : 2) | iIntValue13 : iIntValue13;
                if ((iIntValue13 & 48) == 0) {
                    i7 |= k93Var7.m6066d(iIntValue12) ? 32 : 16;
                }
                if (!k93Var7.m6053T(i7 & 1, (i7 & 147) != 146)) {
                    k93Var7.m6056W();
                } else {
                    ls5 ls5Var = (ls5) ((List) obj7).get(iIntValue12);
                    k93Var7.m6065c0(-2040072185);
                    boolean zContains = ((Set) obj5).contains(ls5Var.f20328a);
                    boolean zM6070f4 = k93Var7.m6070f(y73Var4) | k93Var7.m6074h(ls5Var);
                    Object objM6051Q5 = k93Var7.m6051Q();
                    if (zM6070f4 || objM6051Q5 == c0769up) {
                        objM6051Q5 = new C0199fa(y73Var4, ls5Var, (byte) 13);
                        k93Var7.m6083l0(objM6051Q5);
                    }
                    y95.m12523a(ls5Var, zContains, (w73) objM6051Q5, k93Var7, 0);
                    k93Var7.m6090p(false);
                }
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                pg4 pg4Var6 = (pg4) obj;
                int iIntValue14 = ((Number) obj2).intValue();
                k93 k93Var8 = (k93) obj3;
                int iIntValue15 = ((Number) obj4).intValue();
                z57 z57Var = (z57) obj6;
                n57 n57Var = (n57) obj5;
                int i8 = (iIntValue15 & 6) == 0 ? (k93Var8.m6070f(pg4Var6) ? 4 : 2) | iIntValue15 : iIntValue15;
                if ((iIntValue15 & 48) == 0) {
                    i8 |= k93Var8.m6066d(iIntValue14) ? 32 : 16;
                }
                if (!k93Var8.m6053T(i8 & 1, (i8 & 147) != 146)) {
                    k93Var8.m6056W();
                } else {
                    yp0 yp0Var = (yp0) ((List) obj7).get(iIntValue14);
                    k93Var8.m6065c0(994248034);
                    oo0 oo0Var = yp0Var.f42176b;
                    cj0 cj0Var = oo0Var.f25986n;
                    if (cj0Var == null || (str = cj0Var.f4382e) == null) {
                        str = oo0Var.f25983k.f4382e;
                    }
                    String str6 = str;
                    ob5 ob5VarM7964h3 = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 126.0f);
                    boolean zM6074h = k93Var8.m6074h(yp0Var);
                    Object objM6051Q6 = k93Var8.m6051Q();
                    if (zM6074h || objM6051Q6 == c0769up) {
                        objM6051Q6 = new C0804vn(yp0Var, (byte) 4);
                        k93Var8.m6083l0(objM6051Q6);
                    }
                    ob5 ob5VarM2744b2 = e38.m2744b(ob5VarM7964h3, false, (y73) objM6051Q6);
                    tr7 tr7Var3 = new tr7(0);
                    boolean zM6074h2 = k93Var8.m6074h(n57Var) | k93Var8.m6074h(z57Var) | k93Var8.m6074h(yp0Var);
                    Object objM6051Q7 = k93Var8.m6051Q();
                    if (zM6074h2 || objM6051Q7 == c0769up) {
                        objM6051Q7 = new C0754ua(n57Var, z57Var, yp0Var, (byte) 7);
                        k93Var8.m6083l0(objM6051Q7);
                    }
                    x57.m11896r(0.0f, 0, 4, k93Var8, qp4.m8834C(ob5VarM2744b2, 0.0f, false, null, tr7Var3, (w73) objM6051Q7, 7), str6);
                    k93Var8.m6090p(false);
                }
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                pg4 pg4Var7 = (pg4) obj;
                int iIntValue16 = ((Number) obj2).intValue();
                k93 k93Var9 = (k93) obj3;
                int iIntValue17 = ((Number) obj4).intValue();
                y73 y73Var5 = (y73) obj6;
                int i9 = (iIntValue17 & 6) == 0 ? iIntValue17 | (k93Var9.m6070f(pg4Var7) ? 4 : 2) : iIntValue17;
                if ((iIntValue17 & 48) == 0) {
                    i9 |= k93Var9.m6066d(iIntValue16) ? 32 : 16;
                }
                int i10 = i9;
                if (!k93Var9.m6053T(i10 & 1, (i10 & 147) != 146)) {
                    k93Var9.m6056W();
                } else {
                    jz7 jz7Var = (jz7) ((cq2) obj7).get(iIntValue16);
                    k93Var9.m6065c0(-1484418426);
                    boolean z5 = jz7Var == ((jz7) obj5);
                    jg8 jg8VarM12565a = ya8.m12565a(z5 ? bc1.f2451e : bc1.f2454h, null, "Search filter background", k93Var9, 384, 10);
                    jg8 jg8VarM12565a2 = ya8.m12565a(z5 ? jo7.m5801h(4279571733L) : c18.f3536b, null, "Search filter text", k93Var9, 384, 10);
                    ob5 ob5VarM7964h4 = ob8.m7964h(lb5Var, 48.0f);
                    tr7 tr7Var4 = new tr7(0);
                    boolean zM6070f5 = k93Var9.m6070f(y73Var5) | k93Var9.m6066d(jz7Var.ordinal());
                    Object objM6051Q8 = k93Var9.m6051Q();
                    if (zM6070f5 || objM6051Q8 == c0769up) {
                        objM6051Q8 = new C0199fa(y73Var5, jz7Var, (byte) 20);
                        k93Var9.m6083l0(objM6051Q8);
                    }
                    boolean z6 = z5;
                    ob5 ob5VarM4742C1 = hz0.m4742C0(ob5VarM7964h4, z6, false, tr7Var4, (w73) objM6051Q8, 10);
                    mx0 mx0Var3 = fv7.f10109n;
                    s15 s15VarM9036c5 = qz0.m9036c(mx0Var3, false);
                    int iHashCode5 = Long.hashCode(k93Var9.f17470T);
                    n16 n16VarM6082l5 = k93Var9.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var9, ob5VarM4742C1);
                    ni1.f23866d.getClass();
                    k93Var9.m6071f0();
                    if (k93Var9.f17469S) {
                        k93Var9.m6080k(dc4Var);
                    } else {
                        k93Var9.m6089o0();
                    }
                    qh1 qh1Var9 = fv7.f10075F;
                    tt4.m10372G(qh1Var9, k93Var9, s15VarM9036c5);
                    qh1 qh1Var10 = fv7.f10074E;
                    tt4.m10372G(qh1Var10, k93Var9, n16VarM6082l5);
                    Integer numValueOf3 = Integer.valueOf(iHashCode5);
                    qh1 qh1Var11 = fv7.f10076G;
                    tt4.m10372G(qh1Var11, k93Var9, numValueOf3);
                    tt4.m10369D(k93Var9);
                    qh1 qh1Var12 = fv7.f10073D;
                    tt4.m10372G(qh1Var12, k93Var9, ob5VarM11941P5);
                    ob5 ob5VarM7531R3 = ni0.m7531R(kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob8.m7964h(lb5Var, 36.0f), ot7.m8136b(20.0f)), ((bc1) jg8VarM12565a.getValue()).f2457a, e65.f7205r), 1.0f, z6 ? bc1.f2454h : c18.f3537c, ot7.m8136b(20.0f)), 18.0f, 0.0f, 2);
                    s15 s15VarM9036c6 = qz0.m9036c(mx0Var3, false);
                    int iHashCode6 = Long.hashCode(k93Var9.f17470T);
                    n16 n16VarM6082l6 = k93Var9.m6082l();
                    ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var9, ob5VarM7531R3);
                    k93Var9.m6071f0();
                    if (k93Var9.f17469S) {
                        k93Var9.m6080k(dc4Var);
                    } else {
                        k93Var9.m6089o0();
                    }
                    tt4.m10372G(qh1Var9, k93Var9, s15VarM9036c6);
                    tt4.m10372G(qh1Var10, k93Var9, n16VarM6082l6);
                    ml1.m7232t(iHashCode6, k93Var9, qh1Var11, k93Var9);
                    tt4.m10372G(qh1Var12, k93Var9, ob5VarM11941P6);
                    pw8.m8565b(ec4.m2880a(jz7Var.f17059i, new Object[0], k93Var9), null, ((bc1) jg8VarM12565a2.getValue()).f2457a, qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var9), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var9, 1597440, 24576, 245546);
                    ov6.m8196x(k93Var9, true, true, false);
                }
                break;
            default:
                pg4 pg4Var8 = (pg4) obj;
                int iIntValue18 = ((Number) obj2).intValue();
                k93 k93Var10 = (k93) obj3;
                int iIntValue19 = ((Number) obj4).intValue();
                int i11 = (iIntValue19 & 6) == 0 ? (k93Var10.m6070f(pg4Var8) ? 4 : 2) | iIntValue19 : iIntValue19;
                if ((iIntValue19 & 48) == 0) {
                    i11 |= k93Var10.m6066d(iIntValue18) ? 32 : 16;
                }
                if (!k93Var10.m6053T(i11 & 1, (i11 & 147) != 146)) {
                    k93Var10.m6056W();
                } else {
                    wo9 wo9Var = (wo9) ((List) obj7).get(iIntValue18);
                    k93Var10.m6065c0(2010689248);
                    jp9.m5826b(wo9Var, ((Number) ((ef5) obj6).getValue()).longValue(), (y73) obj5, k93Var10, wo9.f39083f);
                    k93Var10.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }
}
