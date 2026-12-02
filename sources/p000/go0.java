package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class go0 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11559i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f11560j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f11561k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f11562l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f11563m;

    public /* synthetic */ go0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f11559i = b;
        this.f11560j = obj;
        this.f11561k = obj2;
        this.f11562l = obj3;
        this.f11563m = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x01b4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v6 */
    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        String strM2880a;
        String str;
        byte b = this.f11559i;
        C0769up c0769up = ti1.f33974a;
        dc9 dc9Var = dc9.f5870a;
        Object obj5 = this.f11563m;
        Object obj6 = this.f11561k;
        Object obj7 = this.f11560j;
        Object obj8 = this.f11562l;
        switch (b) {
            case 0:
                ob5 ob5Var = (ob5) obj;
                long j = ((bc1) obj2).f2457a;
                k93 k93Var = (k93) obj3;
                int iIntValue = ((Number) obj4).intValue();
                ob5Var.getClass();
                int i2 = (iIntValue & 6) == 0 ? (k93Var.m6070f(ob5Var) ? 4 : 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i2 |= k93Var.m6068e(j) ? 32 : 16;
                }
                if (!k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    k93Var.m6056W();
                } else {
                    ho0.m4631d((yp0) obj7, (String) obj6, j, (String) obj8, (w73) obj5, ob5Var, k93Var, ((i2 << 3) & 896) | ((i2 << 15) & 458752));
                }
                break;
            case 1:
                pg4 pg4Var = (pg4) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                k93 k93Var2 = (k93) obj3;
                int iIntValue3 = ((Number) obj4).intValue();
                y73 y73Var = (y73) obj5;
                pv3 pv3Var = (pv3) obj6;
                int i3 = (iIntValue3 & 6) == 0 ? (k93Var2.m6070f(pg4Var) ? 4 : 2) | iIntValue3 : iIntValue3;
                if ((iIntValue3 & 48) == 0) {
                    i3 |= k93Var2.m6066d(iIntValue2) ? 32 : 16;
                }
                if (!k93Var2.m6053T(i3 & 1, (i3 & 147) != 146)) {
                    k93Var2.m6056W();
                } else {
                    jk4 jk4Var = (jk4) ((List) obj7).get(iIntValue2);
                    k93Var2.m6065c0(696135060);
                    boolean z = jk4Var.f16365o == lk4.f19990k;
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                    boolean z2 = (pv3Var.f27938t || ((bz0) obj8).m1382b() || ((str = pv3Var.f27939u) != null && !str.equals(jk4Var.f16351a))) ? false : true;
                    tr7 tr7Var = new tr7(0);
                    boolean zM6074h = k93Var2.m6074h(jk4Var) | k93Var2.m6070f(y73Var);
                    Object objM6051Q = k93Var2.m6051Q();
                    if (zM6074h || objM6051Q == c0769up) {
                        objM6051Q = new C0199fa(jk4Var, y73Var, false, (byte) 7);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM7531R = ni0.m7531R(ds7.m2498q(ob5VarM7962f, z2, null, tr7Var, (w73) objM6051Q, 10), 0.0f, 10.0f, 1);
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    boolean z3 = k93Var2.f17469S;
                    dc4 dc4Var = te4.f33812a0;
                    if (z3) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                    tt4.m10369D(k93Var2);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                    ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 44.0f), ot7.m8136b(10.0f)), jo7.m5801h(4280558628L), e65.f7205r);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l2 = k93Var2.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM11969p);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                    lq3.m6935a(z ? yb4.m12590t() : yy4.m12763q(), null, null, z ? bc1.f2451e : nv3.f24433a, k93Var2, 48, 4);
                    if (z || nl8.m7654p0(jk4Var.f16352b)) {
                        i = 0;
                        k93Var2.m6065c0(-73625894);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(-73788303);
                        l14.m6457d(jk4Var.f16352b, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, 12583344, 0, 8056);
                        i = 0;
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(true);
                    if (z) {
                        k93Var2.m6065c0(172869401);
                        strM2880a = ec4.m2880a((dl8) bk8.f2822I0.getValue(), new Object[i], k93Var2);
                    } else {
                        k93Var2.m6065c0(1064054817);
                        strM2880a = jk4Var.f16353c;
                        if (nl8.m7654p0(strM2880a)) {
                            strM2880a = ec4.m2880a((dl8) kk8.f18187g0.getValue(), new Object[i], k93Var2);
                        }
                    }
                    k93Var2.m6090p(i);
                    pw8.m8565b(strM2880a, ni0.m7533T(lb5Var, 12.0f, 0.0f, 0.0f, 0.0f, 14), bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var2, 432, 24960, 241528);
                    k93Var2.m6090p(true);
                    k93Var2.m6090p(false);
                }
                break;
            case 2:
                pg4 pg4Var2 = (pg4) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                k93 k93Var3 = (k93) obj3;
                int iIntValue5 = ((Number) obj4).intValue();
                int i4 = (iIntValue5 & 6) == 0 ? (k93Var3.m6070f(pg4Var2) ? 4 : 2) | iIntValue5 : iIntValue5;
                if ((iIntValue5 & 48) == 0) {
                    i4 |= k93Var3.m6066d(iIntValue4) ? 32 : 16;
                }
                if (!k93Var3.m6053T(i4 & 1, (i4 & 147) != 146)) {
                    k93Var3.m6056W();
                } else {
                    re9 re9Var = (re9) ((ArrayList) obj7).get(iIntValue4);
                    k93Var3.m6065c0(-2115026002);
                    kg3.m6290m(re9Var, (z24) obj6, (y73) obj8, (y73) obj5, k93Var3, re9.f30381p);
                    k93Var3.m6090p(false);
                }
                break;
            case 3:
                pg4 pg4Var3 = (pg4) obj;
                int iIntValue6 = ((Number) obj2).intValue();
                k93 k93Var4 = (k93) obj3;
                int iIntValue7 = ((Number) obj4).intValue();
                m83 m83Var = (m83) obj5;
                y73 y73Var2 = (y73) obj8;
                int i5 = (iIntValue7 & 6) == 0 ? iIntValue7 | (k93Var4.m6070f(pg4Var3) ? 4 : 2) : iIntValue7;
                if ((iIntValue7 & 48) == 0) {
                    i5 |= k93Var4.m6066d(iIntValue6) ? 32 : 16;
                }
                if (!k93Var4.m6053T(i5 & 1, (i5 & 147) != 146)) {
                    k93Var4.m6056W();
                } else {
                    um4 um4Var = (um4) ((List) obj7).get(iIntValue6);
                    k93Var4.m6065c0(-108203878);
                    um4 um4Var2 = (um4) obj6;
                    ob5 ob5VarM12788B = lb5.f19503i;
                    if (um4Var2 != null) {
                        um4Var.getClass();
                        if (um4Var2.f35875a == um4Var.f35875a && z14.m12812k(um4Var2.f35879e, um4Var.f35879e) && z14.m12812k(um4Var2.f35876b, um4Var.f35876b)) {
                            k93Var4.m6065c0(-107885385);
                            Object objM6051Q2 = k93Var4.m6051Q();
                            if (objM6051Q2 == c0769up) {
                                objM6051Q2 = C0767un.f35902q;
                                k93Var4.m6083l0(objM6051Q2);
                            }
                            ob5VarM12788B = z14.m12788B(ob5VarM12788B, (y73) objM6051Q2);
                            k93Var4.m6090p(false);
                        } else {
                            k93Var4.m6065c0(827807646);
                            k93Var4.m6090p(false);
                        }
                    } else {
                        k93Var4.m6065c0(827807646);
                        k93Var4.m6090p(false);
                    }
                    ob5 ob5Var2 = ob5VarM12788B;
                    boolean zM6070f = k93Var4.m6070f(y73Var2) | k93Var4.m6074h(um4Var);
                    Object objM6051Q3 = k93Var4.m6051Q();
                    if (zM6070f || objM6051Q3 == c0769up) {
                        objM6051Q3 = new C0199fa(y73Var2, um4Var, (byte) 9);
                        k93Var4.m6083l0(objM6051Q3);
                    }
                    w73 w73Var = (w73) objM6051Q3;
                    boolean zM6070f2 = k93Var4.m6070f(m83Var) | k93Var4.m6074h(um4Var);
                    Object objM6051Q4 = k93Var4.m6051Q();
                    if (zM6070f2 || objM6051Q4 == c0769up) {
                        objM6051Q4 = new ov3(m83Var, um4Var, (byte) 5);
                        k93Var4.m6083l0(objM6051Q4);
                    }
                    qm4.m8775f(um4Var, w73Var, ob5Var2, (y73) objM6051Q4, false, null, k93Var4, 0, 48);
                    k93Var4.m6090p(false);
                }
                break;
            case 4:
                pg4 pg4Var4 = (pg4) obj;
                int iIntValue8 = ((Number) obj2).intValue();
                k93 k93Var5 = (k93) obj3;
                int iIntValue9 = ((Number) obj4).intValue();
                int i6 = (iIntValue9 & 6) == 0 ? (k93Var5.m6070f(pg4Var4) ? 4 : 2) | iIntValue9 : iIntValue9;
                if ((iIntValue9 & 48) == 0) {
                    i6 |= k93Var5.m6066d(iIntValue8) ? 32 : 16;
                }
                if (!k93Var5.m6053T(i6 & 1, (i6 & 147) != 146)) {
                    k93Var5.m6056W();
                } else {
                    in5 in5Var = (in5) ((List) obj7).get(iIntValue8);
                    k93Var5.m6065c0(-14181088);
                    zn5.m13068c(in5Var, (y73) obj6, (y73) obj8, (y73) obj5, k93Var5, 8);
                    k93Var5.m6090p(false);
                }
                break;
            default:
                pg4 pg4Var5 = (pg4) obj;
                int iIntValue10 = ((Number) obj2).intValue();
                k93 k93Var6 = (k93) obj3;
                int iIntValue11 = ((Number) obj4).intValue();
                yi4 yi4Var = (yi4) obj8;
                int i7 = (iIntValue11 & 6) == 0 ? iIntValue11 | (k93Var6.m6070f(pg4Var5) ? 4 : 2) : iIntValue11;
                if ((iIntValue11 & 48) == 0) {
                    i7 |= k93Var6.m6066d(iIntValue10) ? 32 : 16;
                }
                if (!k93Var6.m6053T(i7 & 1, (i7 & 147) != 146)) {
                    k93Var6.m6056W();
                } else {
                    ox5 ox5Var = (ox5) ((List) obj7).get(iIntValue10);
                    k93Var6.m6065c0(-1813186069);
                    String str2 = (String) ox5Var.f26456i;
                    String str3 = (String) ox5Var.f26457j;
                    boolean zM12812k = z14.m12812k((String) obj6, str2);
                    boolean zM6070f3 = k93Var6.m6070f(yi4Var) | k93Var6.m6070f(str2);
                    Object objM6051Q5 = k93Var6.m6051Q();
                    if (zM6070f3 || objM6051Q5 == c0769up) {
                        objM6051Q5 = new C0754ua(str2, yi4Var, (ef5) obj5, (byte) 9);
                        k93Var6.m6083l0(objM6051Q5);
                    }
                    o67.m7805c(str3, zM12812k, (w73) objM6051Q5, k93Var6, 0);
                    k93Var6.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }
}
