package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sr0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32754i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f32755j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f32756k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f32757l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f32758m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f32759n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f32760o;

    public /* synthetic */ sr0(String str, y73 y73Var, y73 y73Var2, zo1 zo1Var, ef5 ef5Var, yi4 yi4Var) {
        this.f32754i = (byte) 11;
        this.f32755j = str;
        this.f32757l = y73Var;
        this.f32758m = y73Var2;
        this.f32756k = zo1Var;
        this.f32759n = ef5Var;
        this.f32760o = yi4Var;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x040d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0479 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x047b  */
    /* JADX WARN: Code duplicated, block: B:185:0x047e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0484  */
    /* JADX WARN: Code duplicated, block: B:189:0x048a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0496  */
    /* JADX WARN: Code duplicated, block: B:191:0x0498  */
    /* JADX WARN: Code duplicated, block: B:193:0x049e  */
    /* JADX WARN: Code duplicated, block: B:195:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:196:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:197:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:205:0x04d9  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Object obj2;
        ox5 ox5VarM8657h;
        List listM13004D;
        List list;
        List list2;
        List listM12073x0;
        bi5 bi5VarM5113f;
        String lowerCase;
        String str;
        Long lM7063x;
        String str2;
        String string;
        byte b = this.f32754i;
        lValueOf = null;
        lValueOf = null;
        lValueOf = null;
        lValueOf = null;
        lValueOf = null;
        Long lValueOf = null;
        ep3Var = null;
        ep3Var = null;
        ep3 ep3Var = null;
        final byte b2 = 1;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f32760o;
        Object obj4 = this.f32759n;
        Object obj5 = this.f32758m;
        Object obj6 = this.f32757l;
        Object obj7 = this.f32756k;
        Object obj8 = this.f32755j;
        switch (b) {
            case 0:
                final as0 as0Var = (as0) obj8;
                y73 y73Var = (y73) obj5;
                final w73 w73Var = (w73) obj4;
                final w73 w73Var2 = (w73) obj3;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                mi4.m7188S(mi4Var, "badge", new bh1(2044911956, true, new C0867xc((rr0) obj7, (byte) 4)), 2);
                mi4.m7188S(mi4Var, "search", new bh1(-2108955125, true, new C0821w3(as0Var, (y73) obj6, (byte) 9)), 2);
                Integer num = as0Var.f1584c;
                List list3 = as0Var.f1583b;
                if (num != null) {
                    mi4.m7188S(mi4Var, "total", new bh1(468883550, true, new ur0(num.intValue(), (byte) 0)), 2);
                }
                mi4Var.m7191T(list3.size(), new C0236ga(new op0((byte) 7), list3, (byte) 17), new C0236ga(new op0((byte) 8), list3, (byte) 18), new bh1(802480018, true, new C0757ud(list3, y73Var, (byte) 2)));
                if (as0Var.f1588g != null) {
                    final byte b3 = 0;
                    mi4.m7188S(mi4Var, "error", new bh1(208180227, true, new n83() { // from class: vr0
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj9, Object obj10, Object obj11) {
                            byte b4 = b3;
                            dc9 dc9Var2 = dc9.f5870a;
                            dc4 dc4Var = te4.f33812a0;
                            lb5 lb5Var = lb5.f19503i;
                            C0769up c0769up = ti1.f33974a;
                            as0 as0Var2 = as0Var;
                            switch (b4) {
                                case 0:
                                    k93 k93Var = (k93) obj10;
                                    int iIntValue = ((Integer) obj11).intValue();
                                    ((pg4) obj9).getClass();
                                    if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        k93Var.m6056W();
                                    } else {
                                        ob5 ob5VarM7531R = ni0.m7531R(lb5Var, 0.0f, 14.0f, 1);
                                        xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
                                        int iHashCode = Long.hashCode(k93Var.f17470T);
                                        n16 n16VarM6082l = k93Var.m6082l();
                                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7531R);
                                        ni1.f23866d.getClass();
                                        k93Var.m6071f0();
                                        if (k93Var.f17469S) {
                                            k93Var.m6080k(dc4Var);
                                        } else {
                                            k93Var.m6089o0();
                                        }
                                        tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
                                        tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                                        tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                                        tt4.m10369D(k93Var);
                                        tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                                        String str3 = as0Var2.f1588g;
                                        Object objM6051Q = k93Var.m6051Q();
                                        if (objM6051Q == c0769up) {
                                            objM6051Q = new op0((byte) 5);
                                            k93Var.m6083l0(objM6051Q);
                                        }
                                        pw8.m8565b(str3, e38.m2744b(lb5Var, false, (y73) objM6051Q), xr0.f40799b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
                                        qp4.m8843b(w73Var, ob8.m7966j(lb5Var, 48.0f, 0.0f, 2), false, null, null, zl5.f43541b, k93Var, 196656, 28);
                                        k93Var.m6090p(true);
                                    }
                                    break;
                                default:
                                    k93 k93Var2 = (k93) obj10;
                                    int iIntValue2 = ((Integer) obj11).intValue();
                                    ((pg4) obj9).getClass();
                                    if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                        k93Var2.m6056W();
                                    } else {
                                        if (!as0Var2.f1587f || as0Var2.f1585d || as0Var2.f1586e) {
                                            k93Var2.m6065c0(-2145063306);
                                            k93Var2.m6090p(false);
                                        } else {
                                            k93Var2.m6065c0(-2145184392);
                                            String str4 = as0Var2.f1582a;
                                            lr0 lr0Var = (lr0) xb1.m12068s0(as0Var2.f1583b);
                                            Integer numValueOf = lr0Var != null ? Integer.valueOf(lr0Var.f20258d) : null;
                                            w73 w73Var3 = w73Var;
                                            boolean zM6070f = k93Var2.m6070f(w73Var3);
                                            Object objM6051Q2 = k93Var2.m6051Q();
                                            if (zM6070f || objM6051Q2 == c0769up) {
                                                objM6051Q2 = new wr0(w73Var3, null, (byte) 0);
                                                k93Var2.m6083l0(objM6051Q2);
                                            }
                                            ni0.m7558l(str4, numValueOf, (m83) objM6051Q2, k93Var2);
                                            k93Var2.m6090p(false);
                                        }
                                        ob5 ob5VarM7531R2 = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 0.0f, 22.0f, 1);
                                        s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                                        int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                                        n16 n16VarM6082l2 = k93Var2.m6082l();
                                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7531R2);
                                        ni1.f23866d.getClass();
                                        k93Var2.m6071f0();
                                        if (k93Var2.f17469S) {
                                            k93Var2.m6080k(dc4Var);
                                        } else {
                                            k93Var2.m6089o0();
                                        }
                                        tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                                        tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l2);
                                        tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode2));
                                        tt4.m10369D(k93Var2);
                                        tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P2);
                                        la7.m6675a(ob8.m7970n(lb5Var, 22.0f), xr0.f40799b, 2.0f, 0L, 0, 0.0f, k93Var2, 438, 56);
                                        k93Var2.m6090p(true);
                                    }
                                    break;
                            }
                            return dc9Var2;
                        }
                    }), 2);
                } else if (as0Var.f1585d || as0Var.f1586e || as0Var.f1587f) {
                    mi4.m7188S(mi4Var, "loading", new bh1(-895511636, true, new n83() { // from class: vr0
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj9, Object obj10, Object obj11) {
                            byte b4 = b2;
                            dc9 dc9Var2 = dc9.f5870a;
                            dc4 dc4Var = te4.f33812a0;
                            lb5 lb5Var = lb5.f19503i;
                            C0769up c0769up = ti1.f33974a;
                            as0 as0Var2 = as0Var;
                            switch (b4) {
                                case 0:
                                    k93 k93Var = (k93) obj10;
                                    int iIntValue = ((Integer) obj11).intValue();
                                    ((pg4) obj9).getClass();
                                    if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        k93Var.m6056W();
                                    } else {
                                        ob5 ob5VarM7531R = ni0.m7531R(lb5Var, 0.0f, 14.0f, 1);
                                        xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
                                        int iHashCode = Long.hashCode(k93Var.f17470T);
                                        n16 n16VarM6082l = k93Var.m6082l();
                                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7531R);
                                        ni1.f23866d.getClass();
                                        k93Var.m6071f0();
                                        if (k93Var.f17469S) {
                                            k93Var.m6080k(dc4Var);
                                        } else {
                                            k93Var.m6089o0();
                                        }
                                        tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
                                        tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                                        tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                                        tt4.m10369D(k93Var);
                                        tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                                        String str3 = as0Var2.f1588g;
                                        Object objM6051Q = k93Var.m6051Q();
                                        if (objM6051Q == c0769up) {
                                            objM6051Q = new op0((byte) 5);
                                            k93Var.m6083l0(objM6051Q);
                                        }
                                        pw8.m8565b(str3, e38.m2744b(lb5Var, false, (y73) objM6051Q), xr0.f40799b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
                                        qp4.m8843b(w73Var2, ob8.m7966j(lb5Var, 48.0f, 0.0f, 2), false, null, null, zl5.f43541b, k93Var, 196656, 28);
                                        k93Var.m6090p(true);
                                    }
                                    break;
                                default:
                                    k93 k93Var2 = (k93) obj10;
                                    int iIntValue2 = ((Integer) obj11).intValue();
                                    ((pg4) obj9).getClass();
                                    if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                        k93Var2.m6056W();
                                    } else {
                                        if (!as0Var2.f1587f || as0Var2.f1585d || as0Var2.f1586e) {
                                            k93Var2.m6065c0(-2145063306);
                                            k93Var2.m6090p(false);
                                        } else {
                                            k93Var2.m6065c0(-2145184392);
                                            String str4 = as0Var2.f1582a;
                                            lr0 lr0Var = (lr0) xb1.m12068s0(as0Var2.f1583b);
                                            Integer numValueOf = lr0Var != null ? Integer.valueOf(lr0Var.f20258d) : null;
                                            w73 w73Var3 = w73Var2;
                                            boolean zM6070f = k93Var2.m6070f(w73Var3);
                                            Object objM6051Q2 = k93Var2.m6051Q();
                                            if (zM6070f || objM6051Q2 == c0769up) {
                                                objM6051Q2 = new wr0(w73Var3, null, (byte) 0);
                                                k93Var2.m6083l0(objM6051Q2);
                                            }
                                            ni0.m7558l(str4, numValueOf, (m83) objM6051Q2, k93Var2);
                                            k93Var2.m6090p(false);
                                        }
                                        ob5 ob5VarM7531R2 = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 0.0f, 22.0f, 1);
                                        s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                                        int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                                        n16 n16VarM6082l2 = k93Var2.m6082l();
                                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7531R2);
                                        ni1.f23866d.getClass();
                                        k93Var2.m6071f0();
                                        if (k93Var2.f17469S) {
                                            k93Var2.m6080k(dc4Var);
                                        } else {
                                            k93Var2.m6089o0();
                                        }
                                        tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                                        tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l2);
                                        tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode2));
                                        tt4.m10369D(k93Var2);
                                        tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P2);
                                        la7.m6675a(ob8.m7970n(lb5Var, 22.0f), xr0.f40799b, 2.0f, 0L, 0, 0.0f, k93Var2, 438, 56);
                                        k93Var2.m6090p(true);
                                    }
                                    break;
                            }
                            return dc9Var2;
                        }
                    }), 2);
                } else if (list3.isEmpty()) {
                    mi4.m7188S(mi4Var, "empty", new bh1(-135377397, true, new C0867xc(as0Var, (byte) 5)), 2);
                }
                return dc9Var;
            case 1:
                jt7 jt7Var = (jt7) obj7;
                zj7 zj7Var = (zj7) obj6;
                ck7 ck7Var = (ck7) obj5;
                C0951zm c0951zm = (C0951zm) obj4;
                o01 o01Var = (o01) obj3;
                md2 md2Var = (md2) obj;
                fm8 fm8Var = (fm8) ((dc1) obj8).f5824j;
                fm8Var.getClass();
                float fFloatValue = Float.valueOf(fm8Var.f9616i).floatValue();
                float f = fFloatValue < 0.0f ? 0.0f : fFloatValue;
                b2 = 2.0f * f <= Math.min(Math.abs(jt7Var.m5881b()), Math.abs(jt7Var.m5880a())) ? (byte) 0 : (byte) 1;
                if (zj7Var.f43474i != f) {
                    c0951zm.m13058j();
                    C0951zm.m13051c(c0951zm, jt7Var);
                    if (b2 == 0) {
                        C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                        C0951zm.m13051c(c0951zmM1818a, new jt7(jt7Var.f16770a + f, jt7Var.f16771b + f, jt7Var.f16772c - f, jt7Var.f16773d - f, r00.m9088g0(f, jt7Var.f16774e), r00.m9088g0(f, jt7Var.f16775f), r00.m9088g0(f, jt7Var.f16776g), r00.m9088g0(f, jt7Var.f16777h)));
                        c0951zm.m13057i(c0951zm, c0951zmM1818a, 0);
                    }
                    ck7Var.f4584i = c0951zm;
                    zj7Var.f43474i = f;
                }
                Object obj9 = ck7Var.f4584i;
                obj9.getClass();
                md2.m7153t(md2Var, (C0951zm) obj9, o01Var, 0.0f, null, null, 0, 60);
                return dc9Var;
            case 2:
                l36[] l36VarArr = (l36[]) obj8;
                List list4 = (List) obj7;
                u15 u15Var = (u15) obj6;
                ak7 ak7Var = (ak7) obj5;
                ak7 ak7Var2 = (ak7) obj4;
                sz0 sz0Var = (sz0) obj3;
                k36 k36Var = (k36) obj;
                int length = l36VarArr.length;
                int i = 0;
                int i2 = 0;
                while (i2 < length) {
                    l36 l36Var = l36VarArr[i2];
                    l36Var.getClass();
                    qz0.m9037d(k36Var, l36Var, (o15) list4.get(i), u15Var.getLayoutDirection(), ak7Var.f987i, ak7Var2.f987i, sz0Var.f33112a);
                    i2++;
                    i++;
                }
                return dc9Var;
            case 3:
                ox5 ox5Var = (ox5) obj8;
                tc6 tc6Var = (tc6) obj7;
                kc6 kc6Var = (kc6) obj6;
                xc6 xc6Var = (xc6) obj5;
                lx5 lx5Var = (lx5) obj4;
                kc1 kc1Var = (kc1) obj3;
                sa6 sa6Var = (sa6) obj;
                sa6Var.getClass();
                List<vc6> listM12090c = xc6Var.m12090c();
                ArrayList arrayList = new ArrayList(yb1.m12566V(listM12090c, 10));
                for (vc6 vc6Var : listM12090c) {
                    arrayList.add(new nc6(((n07) vc6Var.f36856c).f23090b, xc6Var.m12088a(vc6Var)));
                }
                j39 j39VarM9709c = sa6Var.m9709c();
                if (j39VarM9709c != null) {
                    ox5 ox5Var2 = new ox5(j39VarM9709c.f15652b, j39VarM9709c.f15651a);
                    int i3 = sa6Var.f32008b;
                    qc6 qc6VarM10189f = tc6Var.m10189f();
                    ic6 ic6Var = (ic6) tc6Var.f33720l.getValue();
                    if (ic6Var != null) {
                        jc6 jc6Var = ic6Var.f14290a;
                        if (!z14.m12812k(jc6Var.f16010a, ox5Var2) || jc6Var.f16012c != i3) {
                            ic6Var = null;
                        }
                    } else {
                        ic6Var = null;
                    }
                    jc6 jc6VarM10188e = tc6Var.m10188e();
                    if (jc6VarM10188e == null || !z14.m12812k(jc6VarM10188e.f16010a, ox5Var2) || jc6VarM10188e.f16012c != i3) {
                        jc6VarM10188e = null;
                    }
                    ox5 ox5VarM10368C = tt4.m10368C(i3, sa6Var.f32007a, sa6Var.m9710d());
                    Object obj10 = ox5VarM10368C.f26457j;
                    if ((qc6VarM10189f != null || ic6Var != null || kc6Var.f17607a != null || kc6Var.f17608b != null) && ((obj2 = ox5VarM10368C.f26456i) != null || obj10 != null || qc6VarM10189f != null || ic6Var != null)) {
                        ox5 ox5VarM8658i = q53.m8658i(kc1Var, qc6VarM10189f, kc6Var, (ix3) obj2);
                        ox5 ox5VarM8658i2 = q53.m8658i(kc1Var, qc6VarM10189f, kc6Var, (ix3) obj10);
                        if (jc6VarM10188e != null) {
                            lx5 lx5Var2 = jc6VarM10188e.f16011b;
                            if (qc6VarM10189f != null) {
                                if (tc6Var.f33718j.m4727h() > 0) {
                                    listM13004D = qc6VarM10189f.f28621i;
                                    if (listM13004D == null) {
                                        listM13004D = zl5.m13004D(new nc6(lx5Var2));
                                    }
                                } else {
                                    listM13004D = qc6VarM10189f.f28620h;
                                    if (listM13004D == null) {
                                        listM13004D = zl5.m13004D(new nc6(lx5Var2));
                                    }
                                }
                            } else if (ic6Var != null) {
                                listM13004D = ic6Var.f14292c;
                            } else if (ox5Var2.equals(ox5Var)) {
                                ox5VarM8657h = q53.m8657h(qc6VarM10189f, kc6Var, ox5Var2, i3);
                                if (ox5VarM8657h != null) {
                                    list = (List) ox5VarM8657h.f26457j;
                                    if (list == null) {
                                        listM13004D = zl5.m13004D(new nc6(((jc6) ox5VarM8657h.f26456i).f16011b));
                                    } else {
                                        listM13004D = list;
                                    }
                                } else {
                                    listM13004D = zl5.m13004D(new nc6(kc1Var));
                                }
                            } else if (arrayList.isEmpty()) {
                                listM13004D = zl5.m13004D(new nc6(lx5Var, 1.0f));
                            } else {
                                listM13004D = arrayList;
                            }
                        } else if (ic6Var != null) {
                            listM13004D = ic6Var.f14292c;
                        } else if (ox5Var2.equals(ox5Var)) {
                            ox5VarM8657h = q53.m8657h(qc6VarM10189f, kc6Var, ox5Var2, i3);
                            if (ox5VarM8657h != null) {
                                list = (List) ox5VarM8657h.f26457j;
                                if (list == null) {
                                    listM13004D = zl5.m13004D(new nc6(((jc6) ox5VarM8657h.f26456i).f16011b));
                                } else {
                                    listM13004D = list;
                                }
                            } else {
                                listM13004D = zl5.m13004D(new nc6(kc1Var));
                            }
                        } else if (arrayList.isEmpty()) {
                            listM13004D = zl5.m13004D(new nc6(lx5Var, 1.0f));
                        } else {
                            listM13004D = arrayList;
                        }
                        if (jc6VarM10188e == null || !((Boolean) tc6Var.f33721m.getValue()).booleanValue()) {
                            if (ic6Var != null) {
                                list2 = ic6Var.f14291b;
                            } else {
                                list2 = null;
                            }
                        } else if (qc6VarM10189f != null) {
                            list2 = qc6VarM10189f.f28618f;
                        } else {
                            list2 = null;
                        }
                        if (list2 == null || !ox5Var2.equals(ox5Var)) {
                            listM12073x0 = listM13004D;
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj11 = arrayList.get(i4);
                                i4++;
                                nc6 nc6Var = (nc6) obj11;
                                if (!list2.isEmpty()) {
                                    Iterator it = list2.iterator();
                                    do {
                                        if (it.hasNext()) {
                                        }
                                    } while (((lx5) it.next()) != nc6Var.f23654a);
                                }
                                arrayList2.add(obj11);
                            }
                            listM12073x0 = xb1.m12073x0(listM13004D, arrayList2);
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj12 : listM12073x0) {
                            if (((nc6) obj12).f23655b > 0.0f) {
                                arrayList3.add(obj12);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            listM13004D = arrayList3;
                        }
                        if (listM13004D.size() > 5) {
                            listM13004D = xb1.m12073x0(zl5.m13004D(xb1.m12058i0(listM13004D)), xb1.m12034N0(4, listM13004D));
                        }
                        jc6 jc6Var2 = ox5VarM8658i != null ? (jc6) ox5VarM8658i.f26456i : null;
                        jc6 jc6Var3 = ox5VarM8658i2 != null ? (jc6) ox5VarM8658i2.f26456i : null;
                        ArrayList arrayList4 = new ArrayList(yb1.m12566V(arrayList, 10));
                        int size2 = arrayList.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj13 = arrayList.get(i5);
                            i5++;
                            arrayList4.add(((nc6) obj13).f23654a);
                        }
                        ArrayList arrayList5 = new ArrayList(yb1.m12566V(listM13004D, 10));
                        Iterator it2 = listM13004D.iterator();
                        while (it2.hasNext()) {
                            arrayList5.add(((nc6) it2.next()).f23654a);
                        }
                        return new qc6(ox5Var2, i3, listM13004D, jc6Var2, jc6Var3, xb1.m12040T0(xb1.m12044X0(xb1.m12073x0(arrayList4, arrayList5))), 0.0f, ox5VarM8658i != null ? (List) ox5VarM8658i.f26457j : null, ox5VarM8658i2 != null ? (List) ox5VarM8658i2.f26457j : null, wn2.f38991i);
                    }
                }
                return null;
            case 4:
                nb3 nb3Var = (nb3) obj8;
                mt7 mt7Var = (mt7) obj6;
                ce4 ce4Var = (ce4) obj5;
                e42 e42Var = (e42) obj3;
                w73 w73Var3 = (w73) obj4;
                be4 be4Var = (be4) obj;
                be4Var.getClass();
                be4 be4Var2 = nb3Var != null ? (be4) nb3Var.f23499b.mo240b() : null;
                if (nb3Var != null && be4Var2 != null && be4Var2.mo639g() && be4Var.mo639g()) {
                    long jM11778O = x11.m11778O(be4Var.mo642k());
                    ob3 ob3Var = new ob3(s85.m9657d(be4Var2.mo632J(be4Var, 0L), jM11778O), mt7Var.mo6028a(jM11778O, ce4Var, e42Var), w73Var3);
                    obj7.getClass();
                    fe8 fe8Var = nb3Var.f23500c;
                    if (!z14.m12812k(fe8Var.get(obj7), ob3Var)) {
                        fe8Var.put(obj7, ob3Var);
                    }
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                pv3 pv3Var = (pv3) obj8;
                bz0 bz0Var = (bz0) obj7;
                w73 w73Var4 = (w73) obj5;
                mi4 mi4Var2 = (mi4) obj;
                mi4Var2.getClass();
                mi4.m7188S(mi4Var2, "create", new bh1(1550611224, true, new kh4(pv3Var, bz0Var, (w73) obj4, (w73) obj3, (byte) 7)), 2);
                List list5 = pv3Var.f27935q;
                mi4Var2.m7191T(list5.size(), new ov3(new cn3((byte) 15), list5, (byte) 0), new C0791va(list5, (byte) 20), new bh1(802480018, true, new go0(list5, pv3Var, bz0Var, (y73) obj6, (byte) 1)));
                if (pv3Var.f27936r) {
                    mi4.m7188S(mi4Var2, "loading", yb4.f41626b, 2);
                }
                String str3 = pv3Var.f27940v;
                if (str3 == null) {
                    str3 = pv3Var.f27937s;
                }
                if (str3 != null) {
                    mi4.m7188S(mi4Var2, "error", new bh1(-306183034, true, new C0645rc(str3, w73Var4, pv3Var, (byte) 18)), 2);
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                jv3 jv3Var = (jv3) obj7;
                xi5 xi5Var = (xi5) obj6;
                ef5 ef5Var = (ef5) obj5;
                ef5 ef5Var2 = (ef5) obj4;
                ef5 ef5Var3 = (ef5) obj3;
                it3 it3Var = (it3) obj;
                it3Var.getClass();
                if (((aw3) obj8).m657E(jv3Var)) {
                    int iOrdinal = it3Var.ordinal();
                    if (iOrdinal == 0) {
                        int iOrdinal2 = jv3Var.ordinal();
                        if (iOrdinal2 == 0) {
                            ef5Var2.setValue(Boolean.TRUE);
                        } else if (iOrdinal2 != 1) {
                            ef5Var3.setValue(jd4.m5641b(mc4.f21270E6, new Object[0]));
                        } else {
                            xi5Var.m12194b(new dx4((byte) 24), vu3.INSTANCE);
                        }
                    } else if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            fr2.m3615n();
                            return null;
                        }
                        ef5Var3.setValue(jd4.m5641b(mc4.f21255D6, new Object[0]));
                    } else if (jv3Var != jv3.TELEGRAM) {
                        xi5Var.m12194b(new dx4((byte) 25), new lu3(jv3Var.name()));
                    }
                } else {
                    String str4 = ((pv3) ef5Var.getValue()).f27919a;
                    if (str4 != null) {
                        xi5Var.m12194b(new dx4((byte) 23), new bv3(str4));
                    }
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                jc4 jc4Var = (jc4) obj8;
                oa1 oa1Var = (oa1) obj7;
                id0 id0Var = (id0) obj6;
                ef5 ef5Var4 = (ef5) obj5;
                ef5 ef5Var5 = (ef5) obj4;
                ef5 ef5Var6 = (ef5) obj3;
                j39 j39Var = (j39) obj;
                j39Var.getClass();
                if (((jc4) ef5Var4.getValue()) == jc4Var && ((ic4) ((se7) oa1Var.f25078l).f32186i.getValue()).f14282a == null && z14.m12812k(id0Var.f14322p.f32186i.getValue(), (t07) ef5Var5.getValue())) {
                    ef5Var6.setValue(j39Var);
                }
                ef5Var4.setValue(null);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                xi5 xi5Var2 = (xi5) obj8;
                r19 r19Var = (r19) obj7;
                id0 id0Var2 = (id0) obj6;
                ae6 ae6Var = (ae6) obj5;
                ef5 ef5Var7 = (ef5) obj4;
                ef5 ef5Var8 = (ef5) obj3;
                String str5 = (String) obj;
                str5.getClass();
                bi5 bi5VarM5113f2 = xi5Var2.f40371b.m5113f();
                if (z14.m12812k(bi5VarM5113f2 != null ? bi5VarM5113f2.f2695n : null, r19Var.f29789g) && z14.m12812k((t07) ef5Var7.getValue(), id0Var2.f14322p.f32186i.getValue()) && !id0Var2.f14301A) {
                    if (r19Var.f29787e != null) {
                        ae6Var.m265a();
                    }
                    ii5 ii5Var = xi5Var2.f40371b;
                    if (!nl8.m7654p0(str5) && (bi5VarM5113f = ii5Var.m5113f()) != null) {
                        xi5.m12192c(xi5Var2, new c97(str5));
                        bi5 bi5VarM5113f3 = ii5Var.m5113f();
                        if (bi5VarM5113f3 != null) {
                            ep3Var = new ep3(bi5VarM5113f, bi5VarM5113f3, (byte) 7);
                        }
                    }
                    if (ep3Var != null) {
                        ef5Var8.setValue(new v06(ep3Var, r19Var));
                    }
                }
                return dc9Var;
            case 9:
                j39 j39Var2 = (j39) obj;
                j39Var2.getClass();
                s05.m9504c((hq5) obj8, (id0) obj7, (jq5) obj6, (zo1) obj5, (rp5) obj4, (l86) obj3, j39Var2);
                return dc9Var;
            case 10:
                String str6 = (String) obj7;
                String str7 = (String) obj6;
                ef5 ef5Var9 = (ef5) obj5;
                ef5 ef5Var10 = (ef5) obj4;
                ef5 ef5Var11 = (ef5) obj3;
                long jLongValue = ((Long) obj).longValue();
                sa6 sa6Var2 = (sa6) ((se7) obj8).f32186i.getValue();
                j39 j39VarM9709c2 = sa6Var2.m9709c();
                if (z14.m12812k(j39VarM9709c2 != null ? j39VarM9709c2.f15651a : null, str6)) {
                    j39 j39VarM9709c3 = sa6Var2.m9709c();
                    if (j39VarM9709c3 == null || (str2 = j39VarM9709c3.f15652b) == null || (string = nl8.m7639L0(str2).toString()) == null) {
                        lowerCase = null;
                    } else {
                        lowerCase = string.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    }
                    if (z14.m12812k(lowerCase, str7)) {
                        long j = sa6Var2.f32013g;
                        xa6 xa6Var = sa6Var2.f32009c;
                        if (xa6Var != xa6.f40017j && xa6Var != xa6.f40018k) {
                            if (sa6Var2.f32021o.m2731a()) {
                                j39 j39VarM9709c4 = sa6Var2.m9709c();
                                if (j39VarM9709c4 != null && (str = j39VarM9709c4.f15656f) != null && (lM7063x = m15.m7063x(str)) != null) {
                                    long jLongValue2 = lM7063x.longValue();
                                    if (j > 0) {
                                        lValueOf = Long.valueOf(j15.m5436D(nv4.m7750i(jLongValue / jLongValue2, 0.0d, 1.0d) * j));
                                    }
                                }
                            } else {
                                if (jLongValue < 0) {
                                    jLongValue = 0;
                                }
                                if (j > 0) {
                                    if (jLongValue <= j) {
                                        j = jLongValue;
                                    }
                                    jLongValue = j;
                                }
                                lValueOf = Long.valueOf(jLongValue);
                            }
                        }
                        if (lValueOf != null) {
                            long jLongValue3 = lValueOf.longValue();
                            Boolean bool = Boolean.TRUE;
                            ef5Var10.setValue(bool);
                            ((y73) ef5Var9.getValue()).mo37c(Long.valueOf(jLongValue3));
                            ef5Var11.setValue(bool);
                        }
                    }
                }
                return dc9Var;
            case 11:
                y73 y73Var2 = (y73) obj6;
                y73 y73Var3 = (y73) obj5;
                zo1 zo1Var = (zo1) obj7;
                yi4 yi4Var = (yi4) obj3;
                es6 es6Var = (es6) obj;
                es6Var.getClass();
                ((ef5) obj4).setValue(Boolean.FALSE);
                if (!nl8.m7654p0((String) obj8)) {
                    y73Var2.mo37c("");
                }
                y73Var3.mo37c(es6Var);
                e65.m2776G(zo1Var, null, null, new uu3(yi4Var, null, (byte) 3), 3);
                return dc9Var;
            default:
                t07 t07Var = (t07) obj8;
                id0 id0Var3 = (id0) obj7;
                y73 y73Var4 = (y73) obj6;
                String str8 = (String) obj5;
                String str9 = (String) obj4;
                ms6 ms6Var = (ms6) obj3;
                j39 j39Var3 = (j39) obj;
                j39Var3.getClass();
                if (t07Var != null && z14.m12812k(id0Var3.f14322p.f32186i.getValue(), t07Var) && !id0Var3.f14301A) {
                    y73Var4.mo37c(new n59(j39Var3, zl5.m13004D(str8), t07Var, new eg6(str9, ms6Var, (byte) 12)));
                }
                return dc9Var;
        }
    }

    public /* synthetic */ sr0(pv3 pv3Var, bz0 bz0Var, w73 w73Var, w73 w73Var2, y73 y73Var, w73 w73Var3) {
        this.f32754i = (byte) 5;
        this.f32755j = pv3Var;
        this.f32756k = bz0Var;
        this.f32759n = w73Var;
        this.f32760o = w73Var2;
        this.f32757l = y73Var;
        this.f32758m = w73Var3;
    }

    public /* synthetic */ sr0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.f32754i = b;
        this.f32755j = obj;
        this.f32756k = obj2;
        this.f32757l = obj3;
        this.f32758m = obj4;
        this.f32759n = obj5;
        this.f32760o = obj6;
    }

    public /* synthetic */ sr0(nb3 nb3Var, Object obj, mt7 mt7Var, ce4 ce4Var, e42 e42Var, w73 w73Var) {
        this.f32754i = (byte) 4;
        this.f32755j = nb3Var;
        this.f32756k = obj;
        this.f32757l = mt7Var;
        this.f32758m = ce4Var;
        this.f32760o = e42Var;
        this.f32759n = w73Var;
    }
}
