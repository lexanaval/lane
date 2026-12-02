package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class la0 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19437i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f19438j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f19439k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f19440l;

    public /* synthetic */ la0(Integer num, Long l, boolean z) {
        this.f19437i = (byte) 3;
        this.f19438j = num;
        this.f19440l = l;
        this.f19439k = z;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f19437i;
        boolean z = this.f19439k;
        byte b2 = 3;
        C0769up c0769up = ti1.f33974a;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f19440l;
        Object obj5 = this.f19438j;
        switch (b) {
            case 0:
                s90 s90Var = (s90) obj5;
                ef5 ef5Var = (ef5) obj4;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    String strM11440i = wa0.m11440i(s90Var.f31809e, k93Var);
                    boolean zM6070f = k93Var.m6070f(ef5Var);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new C0126da(ef5Var, (byte) 22);
                        k93Var.m6083l0(objM6051Q);
                    }
                    wa0.m11437f("Motion", strM11440i, this.f19439k, false, null, (w73) objM6051Q, k93Var, 6, 24);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 1:
                s90 s90Var2 = (s90) obj5;
                y73 y73Var = (y73) obj4;
                y73 y73Var2 = (y73) obj;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                y73Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= k93Var2.m6074h(y73Var2) ? 4 : 2;
                }
                int i = iIntValue2;
                if (k93Var2.m6053T(i & 1, (i & 19) != 18)) {
                    cq2 cq2Var = mc5.f21999m;
                    cq2Var.getClass();
                    C0002a1 c0002a1 = new C0002a1(cq2Var, (byte) 0);
                    while (c0002a1.hasNext()) {
                        mc5 mc5Var = (mc5) c0002a1.next();
                        String strM11440i2 = wa0.m11440i(mc5Var, k93Var2);
                        boolean z2 = mc5Var == s90Var2.f31809e;
                        boolean zM6066d = ((i & 14) == 4) | k93Var2.m6066d(mc5Var.ordinal()) | k93Var2.m6074h(s90Var2) | k93Var2.m6070f(y73Var);
                        Object objM6051Q2 = k93Var2.m6051Q();
                        if (zM6066d || objM6051Q2 == c0769up) {
                            C0533oc c0533oc = new C0533oc((Object) y73Var2, (Object) mc5Var, (Object) s90Var2, (Object) y73Var, (byte) 9);
                            k93Var2.m6083l0(c0533oc);
                            objM6051Q2 = c0533oc;
                        }
                        wa0.m11435d(strM11440i2, z2, this.f19439k, false, false, false, (w73) objM6051Q2, k93Var2, 0, 56);
                    }
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 2:
                rn0 rn0Var = (rn0) obj5;
                f98 f98Var = (f98) obj4;
                k93 k93Var3 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    kl0 kl0Var = rn0Var.f30779c;
                    List list = (List) rn0Var.f30791o.get(rn0Var.f30777a);
                    if (list == null) {
                        list = wn2.f38991i;
                    }
                    gn0.m4175k(kl0Var, list, this.f19439k, f98Var, k93Var3, 4096);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case 3:
                qh1 qh1Var = fv7.f10073D;
                qh1 qh1Var2 = fv7.f10076G;
                qh1 qh1Var3 = fv7.f10074E;
                qh1 qh1Var4 = fv7.f10075F;
                Integer num = (Integer) obj5;
                Long l = (Long) obj4;
                wz0 wz0Var = (wz0) obj;
                k93 k93Var4 = (k93) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                wz0Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= k93Var4.m6070f(wz0Var) ? 4 : 2;
                }
                if (k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    boolean z3 = gb2.m3990b(wz0Var.m11729d(), ((e42) k93Var4.m6078j(oj1.f25525h)).mo188k0() * 300.0f) < 0;
                    bh1 bh1VarM2831y = e72.m2831y(-405248285, new C0571pd(l, z), k93Var4);
                    if (num == null) {
                        k93Var4.m6065c0(1901641426);
                        bh1VarM2831y.mo5o(k93Var4, 6);
                        k93Var4.m6090p(false);
                    } else {
                        lb5 lb5Var = lb5.f19503i;
                        dc4 dc4Var = te4.f33812a0;
                        if (z3) {
                            k93Var4.m6065c0(1901702651);
                            C0964zz c0964zz = new C0964zz(12.0f, true, new fr2(b2));
                            kx0 kx0Var = fv7.f10117v;
                            xc1 xc1VarM11457a = wc1.m11457a(c0964zz, kx0Var, k93Var4, 6);
                            int iHashCode = Long.hashCode(k93Var4.f17470T);
                            n16 n16VarM6082l = k93Var4.m6082l();
                            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var4, lb5Var);
                            ni1.f23866d.getClass();
                            k93Var4.m6071f0();
                            if (k93Var4.f17469S) {
                                k93Var4.m6080k(dc4Var);
                            } else {
                                k93Var4.m6089o0();
                            }
                            tt4.m10372G(qh1Var4, k93Var4, xc1VarM11457a);
                            tt4.m10372G(qh1Var3, k93Var4, n16VarM6082l);
                            ml1.m7232t(iHashCode, k93Var4, qh1Var2, k93Var4);
                            tt4.m10372G(qh1Var, k93Var4, ob5VarM11941P);
                            bh1VarM2831y.mo5o(k93Var4, 6);
                            sk2.m9884j(num.intValue(), kx0Var, k93Var4, 48);
                            k93Var4.m6090p(true);
                            k93Var4.m6090p(false);
                        } else {
                            k93Var4.m6065c0(1901899811);
                            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                            cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2(b2)), fv7.f10114s, k93Var4, 6);
                            int iHashCode2 = Long.hashCode(k93Var4.f17470T);
                            n16 n16VarM6082l2 = k93Var4.m6082l();
                            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var4, ob5VarM7962f);
                            ni1.f23866d.getClass();
                            k93Var4.m6071f0();
                            if (k93Var4.f17469S) {
                                k93Var4.m6080k(dc4Var);
                            } else {
                                k93Var4.m6089o0();
                            }
                            tt4.m10372G(qh1Var4, k93Var4, cu7VarM628a);
                            tt4.m10372G(qh1Var3, k93Var4, n16VarM6082l2);
                            ml1.m7232t(iHashCode2, k93Var4, qh1Var2, k93Var4);
                            tt4.m10372G(qh1Var, k93Var4, ob5VarM11941P2);
                            if (1.25f <= 0.0d) {
                                qy3.m9032a("invalid weight; must be greater than zero");
                            }
                            if4 if4Var = new if4(1.25f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.25f, true);
                            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                            int iHashCode3 = Long.hashCode(k93Var4.f17470T);
                            n16 n16VarM6082l3 = k93Var4.m6082l();
                            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var4, if4Var);
                            k93Var4.m6071f0();
                            if (k93Var4.f17469S) {
                                k93Var4.m6080k(dc4Var);
                            } else {
                                k93Var4.m6089o0();
                            }
                            tt4.m10372G(qh1Var4, k93Var4, s15VarM9036c);
                            tt4.m10372G(qh1Var3, k93Var4, n16VarM6082l3);
                            ml1.m7232t(iHashCode3, k93Var4, qh1Var2, k93Var4);
                            tt4.m10372G(qh1Var, k93Var4, ob5VarM11941P3);
                            bh1VarM2831y.mo5o(k93Var4, 6);
                            k93Var4.m6090p(true);
                            if (1.0f <= 0.0d) {
                                qy3.m9032a("invalid weight; must be greater than zero");
                            }
                            if4 if4Var2 = new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10107l, false);
                            int iHashCode4 = Long.hashCode(k93Var4.f17470T);
                            n16 n16VarM6082l4 = k93Var4.m6082l();
                            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var4, if4Var2);
                            k93Var4.m6071f0();
                            if (k93Var4.f17469S) {
                                k93Var4.m6080k(dc4Var);
                            } else {
                                k93Var4.m6089o0();
                            }
                            tt4.m10372G(qh1Var4, k93Var4, s15VarM9036c2);
                            tt4.m10372G(qh1Var3, k93Var4, n16VarM6082l4);
                            ml1.m7232t(iHashCode4, k93Var4, qh1Var2, k93Var4);
                            tt4.m10372G(qh1Var, k93Var4, ob5VarM11941P4);
                            sk2.m9884j(num.intValue(), fv7.f10119x, k93Var4, 48);
                            ov6.m8196x(k93Var4, true, true, false);
                        }
                    }
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            default:
                ru8 ru8Var = (ru8) obj5;
                ky5 ky5Var = ru8Var.f31168f;
                ee5 ee5Var = (ee5) obj4;
                k93 k93Var5 = (k93) obj2;
                ((Integer) obj3).getClass();
                k93Var5.m6065c0(-2137546592);
                boolean z4 = ((bv5) ky5Var.getValue()) == bv5.f3294i || !(k93Var5.m6078j(oj1.f25531n) == ce4.f4131j);
                boolean zM6070f2 = k93Var5.m6070f(ru8Var);
                Object objM6051Q3 = k93Var5.m6051Q();
                if (zM6070f2 || objM6051Q3 == c0769up) {
                    objM6051Q3 = new es8(ru8Var, b2);
                    k93Var5.m6083l0(objM6051Q3);
                }
                ef5 ef5VarM4851u = i15.m4851u((y73) objM6051Q3, k93Var5);
                Object objM6051Q4 = k93Var5.m6051Q();
                if (objM6051Q4 == c0769up) {
                    i22 i22Var = new i22(new v26(ef5VarM4851u, (byte) 23));
                    k93Var5.m6083l0(i22Var);
                    objM6051Q4 = i22Var;
                }
                uy7 uy7Var = (uy7) objM6051Q4;
                boolean zM6070f3 = k93Var5.m6070f(uy7Var) | k93Var5.m6070f(ru8Var);
                Object objM6051Q5 = k93Var5.m6051Q();
                if (zM6070f3 || objM6051Q5 == c0769up) {
                    objM6051Q5 = new qu8(uy7Var, ru8Var);
                    k93Var5.m6083l0(objM6051Q5);
                }
                ob5 ob5VarM8580a = py7.m8580a(lb5.f19503i, (qu8) objM6051Q5, (bv5) ky5Var.getValue(), z && ru8Var.f31164b.m4324h() != 0.0f, z4, ee5Var);
                k93Var5.m6090p(false);
                return ob5VarM8580a;
        }
    }

    public /* synthetic */ la0(Object obj, boolean z, Object obj2, byte b) {
        this.f19437i = b;
        this.f19438j = obj;
        this.f19439k = z;
        this.f19440l = obj2;
    }
}
