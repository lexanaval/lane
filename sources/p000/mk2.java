package p000;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mk2 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22365i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f22366j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f22367k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f22368l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f22369m;

    public /* synthetic */ mk2(long j, bz0 bz0Var, y73 y73Var, w73 w73Var) {
        this.f22366j = j;
        this.f22367k = bz0Var;
        this.f22368l = y73Var;
        this.f22369m = w73Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:104:0x0509  */
    /* JADX WARN: Code duplicated, block: B:107:0x0512  */
    /* JADX WARN: Code duplicated, block: B:108:0x0515  */
    /* JADX WARN: Code duplicated, block: B:110:0x0522  */
    /* JADX WARN: Code duplicated, block: B:112:0x0525  */
    /* JADX WARN: Code duplicated, block: B:113:0x053e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0566  */
    /* JADX WARN: Code duplicated, block: B:117:0x056f  */
    /* JADX WARN: Code duplicated, block: B:119:0x057d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0580  */
    /* JADX WARN: Code duplicated, block: B:87:0x0480  */
    /* JADX WARN: Code duplicated, block: B:88:0x0484  */
    /* JADX WARN: Code duplicated, block: B:91:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:92:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:99:0x04e7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v7 */
    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        int i;
        String strM2880a;
        boolean z;
        Object obj4;
        mt7 mt7VarM8136b;
        float fLongValue;
        ob5 ob5VarM7962f;
        List list;
        String strValueOf;
        long j;
        gb2 gb2Var;
        gb2 gb2Var2;
        long j2;
        byte b;
        byte b2 = this.f22365i;
        dc9 dc9Var = dc9.f5870a;
        Object obj5 = ti1.f33974a;
        w73 w73Var = te4.f33812a0;
        Object obj6 = this.f22369m;
        Object obj7 = this.f22368l;
        Object obj8 = this.f22367k;
        long j3 = this.f22366j;
        switch (b2) {
            case 0:
                float f = 2.0f;
                qh1 qh1Var = fv7.f10073D;
                qh1 qh1Var2 = fv7.f10076G;
                qh1 qh1Var3 = fv7.f10074E;
                qh1 qh1Var4 = fv7.f10075F;
                List list2 = (List) obj8;
                Integer num = (Integer) obj6;
                List list3 = (List) obj7;
                wz0 wz0Var = (wz0) obj;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                Object obj9 = obj5;
                long j4 = sk2.f32488c;
                long j5 = sk2.f32486a;
                wz0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= k93Var.m6070f(wz0Var) ? 4 : 2;
                }
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                    k93Var.m6056W();
                } else {
                    boolean z2 = gb2.m3990b(wz0Var.m11729d(), ((e42) k93Var.m6078j(oj1.f25525h)).mo188k0() * 282.0f) < 0;
                    lb5 lb5Var = lb5.f19503i;
                    boolean z3 = z2;
                    ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
                    List list4 = list3;
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(4.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var, 6);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7962f2);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    float f2 = 4.0f;
                    if (k93Var.f17469S) {
                        k93Var.m6080k(w73Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var, cu7VarM628a);
                    tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
                    ml1.m7232t(iHashCode, k93Var, qh1Var2, k93Var);
                    tt4.m10372G(qh1Var, k93Var, ob5VarM11941P);
                    k93Var.m6065c0(1754891062);
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        xg2 xg2Var = (xg2) it.next();
                        Long l = xg2Var.f40272c;
                        int i2 = xg2Var.f40270a;
                        Long l2 = xg2Var.f40271b;
                        boolean z4 = num != null && i2 == num.intValue();
                        Iterator it2 = it;
                        k93Var.m6065c0(1754896172);
                        bp4 bp4VarM13037p = zl5.m13037p();
                        String strM3706a = fw8.m3706a(i2);
                        if (strM3706a.length() > 0) {
                            StringBuilder sb = new StringBuilder();
                            String strValueOf2 = String.valueOf(strM3706a.charAt(0));
                            strValueOf2.getClass();
                            String upperCase = strValueOf2.toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                            sb.append((Object) upperCase);
                            sb.append(strM3706a.substring(1));
                            strM3706a = sb.toString();
                        }
                        bp4VarM13037p.add(strM3706a);
                        if (z4 != 0) {
                            k93Var.m6065c0(-1843812366);
                            i = 0;
                            bp4VarM13037p.add(ec4.m2880a((dl8) tj8.f34102N0.getValue(), new Object[0], k93Var));
                        } else {
                            i = 0;
                            k93Var.m6065c0(-1323553719);
                        }
                        k93Var.m6090p(i);
                        if (l2 == null) {
                            k93Var.m6065c0(-1843808205);
                            strM2880a = ec4.m2880a((dl8) xj8.f40467k.getValue(), new Object[i], k93Var);
                            k93Var.m6090p(i);
                            z = i;
                        } else if (l == 0) {
                            k93Var.m6065c0(-1843804944);
                            strM2880a = ec4.m2880a((dl8) xj8.f40465j.getValue(), new Object[i], k93Var);
                            k93Var.m6090p(i);
                            z = i;
                        } else {
                            k93Var.m6065c0(-1843802085);
                            strM2880a = "≈ " + ec4.m2880a((dl8) xj8.f40463i.getValue(), new Object[]{fv7.m3686o(l.longValue() / 60)}, k93Var);
                            z = 0;
                            k93Var.m6090p(false);
                        }
                        bp4VarM13037p.add(strM2880a);
                        if (l2 != null) {
                            bp4VarM13037p.add(fw8.m3707b(l2.longValue()));
                        }
                        bp4 bp4VarM13034m = zl5.m13034m(bp4VarM13037p);
                        k93Var.m6090p(z);
                        String strM12066q0 = xb1.m12066q0(bp4VarM13034m, ", ", null, null, null, 62);
                        if4 if4Var = new if4(1.0f, true);
                        boolean zM6070f = k93Var.m6070f(strM12066q0);
                        Object objM6051Q = k93Var.m6051Q();
                        byte b3 = 13;
                        if (zM6070f) {
                            obj4 = obj9;
                        } else {
                            obj4 = obj9;
                            if (objM6051Q == obj4) {
                            }
                            ob5 ob5VarM2743a = e38.m2743a(if4Var, (y73) objM6051Q);
                            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var, 48);
                            Object obj10 = obj4;
                            int iHashCode2 = Long.hashCode(k93Var.f17470T);
                            n16 n16VarM6082l2 = k93Var.m6082l();
                            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM2743a);
                            ni1.f23866d.getClass();
                            k93Var.m6071f0();
                            if (k93Var.f17469S) {
                                k93Var.m6080k(w73Var);
                            } else {
                                k93Var.m6089o0();
                            }
                            tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a);
                            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l2);
                            ml1.m7232t(iHashCode2, k93Var, qh1Var2, k93Var);
                            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P2);
                            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 150.0f);
                            s15 s15VarM9036c = qz0.m9036c(fv7.f10112q, false);
                            int iHashCode3 = Long.hashCode(k93Var.f17470T);
                            n16 n16VarM6082l3 = k93Var.m6082l();
                            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7964h);
                            k93Var.m6071f0();
                            if (k93Var.f17469S) {
                                k93Var.m6080k(w73Var);
                            } else {
                                k93Var.m6089o0();
                            }
                            tt4.m10372G(qh1Var4, k93Var, s15VarM9036c);
                            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l3);
                            ml1.m7232t(iHashCode3, k93Var, qh1Var2, k93Var);
                            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P3);
                            mt7VarM8136b = ot7.m8136b(f2);
                            if (l != 0 || j3 <= 0) {
                                fLongValue = 0.0f;
                            } else {
                                fLongValue = (float) (l.longValue() / j3);
                            }
                            ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                            if (l != 0) {
                                k93Var.m6065c0(708120584);
                                gb2Var = new gb2(fLongValue * 150.0f);
                                gb2Var2 = new gb2(f);
                                if (gb2Var.compareTo(gb2Var2) < 0) {
                                    gb2Var = gb2Var2;
                                }
                                ob5 ob5VarM7964h2 = ob8.m7964h(ob5VarM7962f, gb2Var.f10801i);
                                if (z4) {
                                    j2 = j5;
                                } else {
                                    j2 = j4;
                                }
                                xo4.m12268c(k93Var, C0863x8.m11969p(ob5VarM7964h2, j2, mt7VarM8136b));
                                k93Var.m6090p(false);
                            } else if (l2 != null) {
                                k93Var.m6065c0(708126512);
                                xo4.m12268c(k93Var, kg3.m6292o(ob8.m7964h(ob5VarM7962f, f2), 1.0f, j4, mt7VarM8136b));
                                k93Var.m6090p(false);
                            } else {
                                k93Var.m6065c0(708129431);
                                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob5VarM7962f, 2.0f), jo7.m5801h(4281808695L), mt7VarM8136b));
                                k93Var.m6090p(false);
                            }
                            ov6.m8170A(k93Var, true, lb5Var, 7.0f, k93Var);
                            if (z3) {
                                strValueOf = String.valueOf(i2);
                                list = list4;
                            } else {
                                list = list4;
                                strValueOf = (String) list.get(i2 - 1);
                            }
                            if (z4 != 0) {
                                j = j5;
                            } else {
                                j = sk2.f32489d;
                            }
                            pw8.m8565b(strValueOf, null, j, qu4.m8959o(9), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(13), 0, false, 1, 0, null, null, k93Var, 24576, 27696, 235370);
                            k93Var.m6090p(true);
                            list4 = list;
                            obj9 = obj10;
                            f2 = 4.0f;
                            f = 2.0f;
                            it = it2;
                        }
                        objM6051Q = new C0712t5(strM12066q0, b3);
                        k93Var.m6083l0(objM6051Q);
                        ob5 ob5VarM2743a2 = e38.m2743a(if4Var, (y73) objM6051Q);
                        xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var, 48);
                        Object obj11 = obj4;
                        int iHashCode4 = Long.hashCode(k93Var.f17470T);
                        n16 n16VarM6082l4 = k93Var.m6082l();
                        ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM2743a2);
                        ni1.f23866d.getClass();
                        k93Var.m6071f0();
                        if (k93Var.f17469S) {
                            k93Var.m6080k(w73Var);
                        } else {
                            k93Var.m6089o0();
                        }
                        tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a2);
                        tt4.m10372G(qh1Var3, k93Var, n16VarM6082l4);
                        ml1.m7232t(iHashCode4, k93Var, qh1Var2, k93Var);
                        tt4.m10372G(qh1Var, k93Var, ob5VarM11941P4);
                        ob5 ob5VarM7964h3 = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 150.0f);
                        s15 s15VarM9036c2 = qz0.m9036c(fv7.f10112q, false);
                        int iHashCode5 = Long.hashCode(k93Var.f17470T);
                        n16 n16VarM6082l5 = k93Var.m6082l();
                        ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var, ob5VarM7964h3);
                        k93Var.m6071f0();
                        if (k93Var.f17469S) {
                            k93Var.m6080k(w73Var);
                        } else {
                            k93Var.m6089o0();
                        }
                        tt4.m10372G(qh1Var4, k93Var, s15VarM9036c2);
                        tt4.m10372G(qh1Var3, k93Var, n16VarM6082l5);
                        ml1.m7232t(iHashCode5, k93Var, qh1Var2, k93Var);
                        tt4.m10372G(qh1Var, k93Var, ob5VarM11941P5);
                        mt7VarM8136b = ot7.m8136b(f2);
                        if (l != 0) {
                            fLongValue = 0.0f;
                        } else {
                            fLongValue = 0.0f;
                        }
                        ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                        if (l != 0) {
                            k93Var.m6065c0(708120584);
                            gb2Var = new gb2(fLongValue * 150.0f);
                            gb2Var2 = new gb2(f);
                            if (gb2Var.compareTo(gb2Var2) < 0) {
                                gb2Var = gb2Var2;
                            }
                            ob5 ob5VarM7964h4 = ob8.m7964h(ob5VarM7962f, gb2Var.f10801i);
                            if (z4) {
                                j2 = j5;
                            } else {
                                j2 = j4;
                            }
                            xo4.m12268c(k93Var, C0863x8.m11969p(ob5VarM7964h4, j2, mt7VarM8136b));
                            k93Var.m6090p(false);
                        } else if (l2 != null) {
                            k93Var.m6065c0(708126512);
                            xo4.m12268c(k93Var, kg3.m6292o(ob8.m7964h(ob5VarM7962f, f2), 1.0f, j4, mt7VarM8136b));
                            k93Var.m6090p(false);
                        } else {
                            k93Var.m6065c0(708129431);
                            xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob5VarM7962f, 2.0f), jo7.m5801h(4281808695L), mt7VarM8136b));
                            k93Var.m6090p(false);
                        }
                        ov6.m8170A(k93Var, true, lb5Var, 7.0f, k93Var);
                        if (z3) {
                            strValueOf = String.valueOf(i2);
                            list = list4;
                        } else {
                            list = list4;
                            strValueOf = (String) list.get(i2 - 1);
                        }
                        if (z4 != 0) {
                            j = j5;
                        } else {
                            j = sk2.f32489d;
                        }
                        pw8.m8565b(strValueOf, null, j, qu4.m8959o(9), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(13), 0, false, 1, 0, null, null, k93Var, 24576, 27696, 235370);
                        k93Var.m6090p(true);
                        list4 = list;
                        obj9 = obj11;
                        f2 = 4.0f;
                        f = 2.0f;
                        it = it2;
                    }
                    k93Var.m6090p(false);
                    k93Var.m6090p(true);
                }
                break;
            default:
                bz0 bz0Var = (bz0) obj8;
                y73 y73Var = (y73) obj7;
                w73 w73Var2 = (w73) obj6;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarM7531R = ni0.m7531R(j15.m5470z(ld0.m6747Q(ob8.m7962f(lb5Var2, 1.0f), ld0.m6740H(k93Var2), false, 14)), 24.0f, 0.0f, 2);
                    xc1 xc1VarM11457a3 = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
                    int iHashCode6 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l6 = k93Var2.m6082l();
                    ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var2, ob5VarM7531R);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(w73Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a3);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l6);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode6));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P6);
                    ob5 ob5VarM2814h = e72.m2814h(ob8.m7971o(ni0.m7533T(lb5Var2, 0.0f, 20.0f, 0.0f, 40.0f, 5), 36.0f, 3.0f), ot7.m8136b(2.0f));
                    long j6 = bc1.f2451e;
                    qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(0.5f, j6), e65.f7205r), k93Var2, 0);
                    lq3.m6935a(e72.m2820n(), null, ob8.m7970n(lb5Var2, 28.0f), j6, k93Var2, 3504, 0);
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var2, 26.0f));
                    String strM2880a2 = ec4.m2880a((dl8) oj8.f25637X.getValue(), new Object[0], k93Var2);
                    q03 q03VarM1997D = cp4.m1997D(k93Var2);
                    long jM8959o = qu4.m8959o(22);
                    long jM8959o2 = qu4.m8959o(30);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (objM6051Q2 == obj5) {
                        b = 3;
                        objM6051Q2 = new a78(b);
                        k93Var2.m6083l0(objM6051Q2);
                    } else {
                        b = 3;
                    }
                    pw8.m8565b(strM2880a2, e38.m2744b(lb5Var2, false, (y73) objM6051Q2), j6, jM8959o, null, null, q03VarM1997D, 0L, null, new ir8(b), jM8959o2, 0, false, 0, 0, null, null, k93Var2, 24960, 48, 258920);
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var2, 16.0f));
                    pw8.m8565b(ec4.m2880a((dl8) tk8.f34318z0.getValue(), new Object[]{th8.m10313g(j3)}, k93Var2), null, jo7.m5801h(4286940549L), qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, new ir8(3), qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var2, 24960, 48, 258922);
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var2, 40.0f));
                    String strM2880a3 = ec4.m2880a((dl8) oj8.f25636W.getValue(), new Object[0], k93Var2);
                    long jM5801h = jo7.m5801h(4290264384L);
                    boolean z5 = !bz0Var.m1382b();
                    boolean zM6070f2 = k93Var2.m6070f(y73Var) | k93Var2.m6070f(w73Var2);
                    Object objM6051Q3 = k93Var2.m6051Q();
                    if (zM6070f2 || objM6051Q3 == obj5) {
                        objM6051Q3 = new mk4(y73Var, w73Var2, (byte) 6);
                        k93Var2.m6083l0(objM6051Q3);
                    }
                    tt4.m10378d(strM2880a3, jM5801h, z5, (w73) objM6051Q3, k93Var2, 48);
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var2, 12.0f));
                    String strM2880a4 = ec4.m2880a((dl8) xj8.f40428L.getValue(), new Object[0], k93Var2);
                    long jM5801h2 = jo7.m5801h(4280295456L);
                    boolean z6 = !bz0Var.m1382b();
                    boolean zM6070f3 = k93Var2.m6070f(y73Var);
                    Object objM6051Q4 = k93Var2.m6051Q();
                    if (zM6070f3 || objM6051Q4 == obj5) {
                        objM6051Q4 = new C0313id(y73Var, (byte) 21);
                        k93Var2.m6083l0(objM6051Q4);
                    }
                    tt4.m10378d(strM2880a4, jM5801h2, z6, (w73) objM6051Q4, k93Var2, 48);
                    wv8.m11689h(lb5Var2, 20.0f, k93Var2, true);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ mk2(List list, Integer num, List list2, long j) {
        this.f22367k = list;
        this.f22369m = num;
        this.f22368l = list2;
        this.f22366j = j;
    }
}
