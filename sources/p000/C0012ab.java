package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ab */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0012ab implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f444i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f445j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f446k;

    public /* synthetic */ C0012ab(long j, Object obj, byte b) {
        this.f444i = b;
        this.f445j = j;
        this.f446k = obj;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        String strM2880a;
        byte b = this.f444i;
        dc4 dc4Var = te4.f33812a0;
        C0769up c0769up = ti1.f33974a;
        long j = this.f445j;
        lb5 lb5Var = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f446k;
        switch (b) {
            case 0:
                C0421lb c0421lb = (C0421lb) obj4;
                wz0 wz0Var = (wz0) obj;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                wz0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= k93Var.m6070f(wz0Var) ? 4 : 2;
                }
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                    k93Var.m6056W();
                } else {
                    yb4.m12577g(c0421lb.f19475a, ds7.m2477S(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), wz0Var.m11729d() * 0.24f), "album-release-year"), cp4.m1996C(k93Var), p13.f26601m, 1.6f, 0.0f, null, 0.0f, bc1.f2451e, this.f445j, false, false, false, 0, ec4.m2880a((dl8) kk8.f18163S0.getValue(), new Object[]{c0421lb.f19475a}, k93Var), null, k93Var, 100690944, 97504);
                }
                break;
            case 1:
                y73 y73Var = (y73) obj4;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    if (j > 0) {
                        k93Var2.m6065c0(-1203060069);
                        strM2880a = ec4.m2880a((dl8) gk8.f11379V.getValue(), new Object[]{Long.valueOf(j)}, k93Var2);
                    } else {
                        k93Var2.m6065c0(-1203058221);
                        strM2880a = ec4.m2880a((dl8) ok8.f25745M0.getValue(), new Object[0], k93Var2);
                    }
                    k93Var2.m6090p(false);
                    String str = strM2880a;
                    boolean zM6070f = k93Var2.m6070f(y73Var);
                    Object objM6051Q = k93Var2.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new C0313id(y73Var, (byte) 12);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    q43.m8646d(str, (w73) objM6051Q, ni0.m7533T(lb5.f19503i, 28.0f, 8.0f, 0.0f, 0.0f, 12), 6.0f, k93Var2, 3456, 0);
                }
                break;
            case 2:
                List list = ((pv3) obj4).f27926h;
                k93 k93Var3 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (!k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    k93Var3.m6056W();
                } else {
                    lx0 lx0Var = fv7.f10115t;
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarM7533T = ni0.m7533T(lb5Var2, 0.0f, 12.0f, 0.0f, 20.0f, 5);
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, lx0Var, k93Var3, 48);
                    int iHashCode = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l = k93Var3.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM7533T);
                    ni1.f23866d.getClass();
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var3, cu7VarM628a);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var3, numValueOf);
                    tt4.m10369D(k93Var3);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P);
                    kg3.m6287j(list, j, k93Var3, 0);
                    ob5 ob5VarMo6714D = ni0.m7533T(lb5Var2, 12.0f, 0.0f, 0.0f, 0.0f, 14).mo6714D(new if4(1.0f, true));
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, 0);
                    int iHashCode2 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l2 = k93Var3.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarMo6714D);
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a);
                    tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var3, qh1Var3, k93Var3);
                    tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P2);
                    pw8.m8565b(ec4.m2880a((dl8) bk8.f2833O.getValue(), new Object[0], k93Var3), null, bc1.f2451e, qu4.m8959o(17), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 24960, 0, 261994);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String str2 = ((h46) it.next()).f12167d;
                        if (str2 == null || nl8.m7654p0(str2)) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            arrayList.add(str2);
                        }
                    }
                    String strM12066q0 = xb1.m12066q0(xb1.m12033M0(xb1.m12040T0(xb1.m12044X0(arrayList)), 5), ", ", null, null, null, 62);
                    if (strM12066q0.length() > 0) {
                        k93Var3.m6065c0(-385805950);
                        pw8.m8565b(strM12066q0, ni0.m7533T(lb5Var2, 0.0f, 5.0f, 0.0f, 0.0f, 13), nv3.f24433a, qu4.m8959o(11), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var3, 24624, 24960, 241512);
                        k93Var3.m6090p(false);
                    } else {
                        k93Var3.m6065c0(-385614711);
                        k93Var3.m6090p(false);
                    }
                    k93Var3.m6090p(true);
                    k93Var3.m6090p(true);
                    fy5.m3815d(null, 0.0f, bc1.m1005c(0.08f, bc1.f2451e), k93Var3, 384, 3);
                    xo4.m12268c(k93Var3, ob8.m7964h(lb5Var2, 16.0f));
                }
                break;
            case 3:
                bh1 bh1Var = (bh1) obj4;
                k93 k93Var4 = (k93) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    k93Var4.m6056W();
                } else {
                    ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 32.0f);
                    mt7 mt7Var = ot7.f26218a;
                    ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob5VarM7970n, mt7Var), j, e65.f7205r), 0.5f, bc1.m1005c(0.12f, bc1.f2451e), mt7Var);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode3 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l3 = k93Var4.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var4, ob5VarM6292o);
                    ni1.f23866d.getClass();
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var4, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var4, n16VarM6082l3);
                    tt4.m10372G(fv7.f10076G, k93Var4, Integer.valueOf(iHashCode3));
                    tt4.m10369D(k93Var4);
                    tt4.m10372G(fv7.f10073D, k93Var4, ob5VarM11941P3);
                    bh1Var.mo25g(uz0.f36301a, k93Var4, 6);
                    k93Var4.m6090p(true);
                }
                break;
            default:
                final hc7 hc7Var = (hc7) obj4;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                k93 k93Var5 = (k93) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= k93Var5.m6072g(zBooleanValue) ? 4 : 2;
                }
                if (!k93Var5.m6053T(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    k93Var5.m6056W();
                } else {
                    long j2 = this.f445j;
                    if (!zBooleanValue) {
                        k93Var5.m6065c0(-499540745);
                        boolean zM6070f2 = k93Var5.m6070f(hc7Var);
                        Object objM6051Q2 = k93Var5.m6051Q();
                        if (zM6070f2 || objM6051Q2 == c0769up) {
                            objM6051Q2 = new yw2() { // from class: vb7
                                @Override // p000.yw2
                                /* JADX INFO: renamed from: b */
                                public final float mo10983b() {
                                    return ((Number) hc7Var.f12539a.m8478e()).floatValue();
                                }
                            };
                            k93Var5.m6083l0(objM6051Q2);
                        }
                        ac7.m232a((yw2) objM6051Q2, j2, k93Var5, 0);
                        k93Var5.m6090p(false);
                    } else {
                        k93Var5.m6065c0(-499763759);
                        int i = ac7.f527a;
                        la7.m6675a(ob8.m7970n(lb5Var, 16.0f), j2, 2.5f, 0L, 0, 0.0f, k93Var5, 390, 56);
                        k93Var5.m6090p(false);
                    }
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0012ab(Object obj, long j, byte b) {
        this.f444i = b;
        this.f446k = obj;
        this.f445j = j;
    }
}
