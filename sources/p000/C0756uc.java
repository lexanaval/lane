package p000;

/* JADX INFO: renamed from: uc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0756uc implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35403i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f35404j;

    public /* synthetic */ C0756uc(w73 w73Var, byte b) {
        this.f35403i = b;
        this.f35404j = w73Var;
    }

    /* JADX WARN: Code duplicated, block: B:202:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:203:0x07d3  */
    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        lb5 lb5Var;
        ob5 ob5VarM2498q;
        lx5 lx5Var;
        float f;
        boolean z;
        byte b = this.f35403i;
        C0769up c0769up = ti1.f33974a;
        xn2 xn2Var = xn2.f40641i;
        dc4 dc4Var = te4.f33812a0;
        w73 w73Var = this.f35404j;
        lb5 lb5Var2 = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                int i = 2;
                tz0 tz0Var = (tz0) obj;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                tz0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    if (k93Var.m6070f(tz0Var)) {
                        i = 4;
                    }
                    iIntValue |= i;
                }
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                    z14.m12806d(this.f35404j, tz0Var.mo10593a(lb5Var2), false, null, null, ni0.f23854o, k93Var, 1572864, 60);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 1:
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    AbstractC0298hz.m4736e(0, 4, this.f35404j, k93Var2, kf2.m6239s(), ec4.m2880a((dl8) cj8.f4454W.getValue(), new Object[0], k93Var2), null);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 2:
                k93 k93Var3 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    qp4.m8843b(this.f35404j, ob8.m7966j(ob8.m7962f(lb5Var2, 1.0f), 48.0f, 0.0f, 2), false, null, null, C0860x5.f39740f, k93Var3, 196656, 28);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case 3:
                tz0 tz0Var2 = (tz0) obj;
                k93 k93Var4 = (k93) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                tz0Var2.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= k93Var4.m6070f(tz0Var2) ? 4 : 2;
                }
                if (k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    z14.m12806d(this.f35404j, tz0Var2.mo10593a(lb5Var2), false, null, null, kf2.f17751c, k93Var4, 1572864, 60);
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case 4:
                tz0 tz0Var3 = (tz0) obj;
                k93 k93Var5 = (k93) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                tz0Var3.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= k93Var5.m6070f(tz0Var3) ? 4 : 2;
                }
                if (k93Var5.m6053T(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    ob5 ob5VarM2498q2 = ds7.m2498q(tz0Var3.mo10593a(lb5Var2), false, null, new tr7(0), this.f35404j, 11);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l = k93Var5.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var5, ob5VarM2498q2);
                    ni1.f23866d.getClass();
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(dc4Var);
                    } else {
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var5, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var5, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var5, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var5);
                    tt4.m10372G(fv7.f10073D, k93Var5, ob5VarM11941P);
                    lq3.m6935a(z14.m12824x(), ec4.m2880a((dl8) oj8.f25679t0.getValue(), new Object[0], k93Var5), ob8.m7970n(lb5Var2, 26.0f), bc1.f2451e, k93Var5, 3456, 0);
                    k93Var5.m6090p(true);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                k93 k93Var6 = (k93) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var6.m6053T(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var6, 0);
                    int iHashCode2 = Long.hashCode(k93Var6.f17470T);
                    n16 n16VarM6082l2 = k93Var6.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var6, lb5Var2);
                    ni1.f23866d.getClass();
                    k93Var6.m6071f0();
                    if (k93Var6.f17469S) {
                        k93Var6.m6080k(dc4Var);
                    } else {
                        k93Var6.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var6, xc1VarM11457a);
                    tt4.m10372G(fv7.f10074E, k93Var6, n16VarM6082l2);
                    tt4.m10372G(fv7.f10076G, k93Var6, Integer.valueOf(iHashCode2));
                    tt4.m10369D(k93Var6);
                    tt4.m10372G(fv7.f10073D, k93Var6, ob5VarM11941P2);
                    pw8.m8565b(ec4.m2880a((dl8) tj8.f34129d.getValue(), new Object[0], k93Var6), null, bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var6), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var6, 384, 0, 262010);
                    o99.m7873s(this.f35404j, null, false, null, null, null, r00.f29648i, k93Var6, 805306368, 510);
                    k93Var6.m6090p(true);
                } else {
                    k93Var6.m6056W();
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                tz0 tz0Var4 = (tz0) obj;
                k93 k93Var7 = (k93) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                tz0Var4.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= k93Var7.m6070f(tz0Var4) ? 4 : 2;
                }
                if (k93Var7.m6053T(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    ob5 ob5VarM2498q3 = ds7.m2498q(tz0Var4.mo10593a(lb5Var2), false, null, new tr7(0), this.f35404j, 11);
                    s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode3 = Long.hashCode(k93Var7.f17470T);
                    n16 n16VarM6082l3 = k93Var7.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var7, ob5VarM2498q3);
                    ni1.f23866d.getClass();
                    k93Var7.m6071f0();
                    if (k93Var7.f17469S) {
                        k93Var7.m6080k(dc4Var);
                    } else {
                        k93Var7.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var7, s15VarM9036c2);
                    tt4.m10372G(fv7.f10074E, k93Var7, n16VarM6082l3);
                    tt4.m10372G(fv7.f10076G, k93Var7, Integer.valueOf(iHashCode3));
                    tt4.m10369D(k93Var7);
                    tt4.m10372G(fv7.f10073D, k93Var7, ob5VarM11941P3);
                    lq3.m6935a(z14.m12824x(), ec4.m2880a((dl8) oj8.f25679t0.getValue(), new Object[0], k93Var7), ob8.m7970n(lb5Var2, 26.0f), bc1.f2451e, k93Var7, 3456, 0);
                    k93Var7.m6090p(true);
                } else {
                    k93Var7.m6056W();
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                tz0 tz0Var5 = (tz0) obj;
                k93 k93Var8 = (k93) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                tz0Var5.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= k93Var8.m6070f(tz0Var5) ? 4 : 2;
                }
                if (k93Var8.m6053T(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    z14.m12806d(this.f35404j, tz0Var5.mo10593a(lb5Var2), false, null, null, b04.f1908f, k93Var8, 1572864, 60);
                } else {
                    k93Var8.m6056W();
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                k93 k93Var9 = (k93) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var9.m6053T(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    gn0.m4171g(48, w73Var, k93Var9, ni0.m7533T(ni0.m7531R(lb5Var2, 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 2.0f, 7));
                } else {
                    k93Var9.m6056W();
                }
                return dc9Var;
            case 9:
                k93 k93Var10 = (k93) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var10.m6053T(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    qp4.m8843b(this.f35404j, kg3.m6292o(ni0.m7531R(ob8.m7962f(lb5Var2, 1.0f), 24.0f, 0.0f, 2), 1.0f, bc1.m1005c(0.1f, bc1.f2451e), ot7.m8136b(40.0f)), false, null, null, j15.f15510e, k93Var10, 196608, 28);
                } else {
                    k93Var10.m6056W();
                }
                return dc9Var;
            case 10:
                k93 k93Var11 = (k93) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var11.m6053T(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    String strM2880a = ec4.m2880a((dl8) bk8.f2864g0.getValue(), new Object[0], k93Var11);
                    long j = bc1.f2451e;
                    q03 q03VarM1997D = cp4.m1997D(k93Var11);
                    long jM8959o = qu4.m8959o(25);
                    p13 p13Var = p13.f26603o;
                    Object objM6051Q = k93Var11.m6051Q();
                    if (objM6051Q == c0769up) {
                        objM6051Q = new iq2((byte) 21);
                        k93Var11.m6083l0(objM6051Q);
                    }
                    lb5 lb5Var3 = lb5.f19503i;
                    pw8.m8565b(strM2880a, e38.m2744b(lb5Var3, false, (y73) objM6051Q), j, jM8959o, null, p13Var, q03VarM1997D, 0L, null, new ir8(3), 0L, 0, false, 0, 0, null, null, k93Var11, 1597824, 0, 260904);
                    xo4.m12268c(k93Var11, ob8.m7964h(lb5Var3, 18.0f));
                    pw8.m8565b(ec4.m2880a((dl8) cj8.f4492r.getValue(), new Object[0], k93Var11), null, jo7.m5801h(4287203721L), qu4.m8959o(16), null, null, cp4.m1997D(k93Var11), 0L, null, new ir8(3), qu4.m8959o(27), 0, false, 0, 0, null, null, k93Var11, 24960, 48, 258922);
                    xo4.m12268c(k93Var11, ob8.m7964h(lb5Var3, 24.0f));
                    mt7 mt7VarM8135a = ot7.m8135a(50);
                    ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob8.m7975s(lb5Var3, 0.0f, 250.0f, 1), mt7VarM8135a), bc1.m1005c(0.04f, j), e65.f7205r), 1.0f, bc1.m1005c(0.08f, j), mt7VarM8135a);
                    w73 w73Var2 = this.f35404j;
                    if (w73Var2 != null) {
                        lb5Var = lb5Var3;
                        ob5VarM2498q = ds7.m2498q(lb5Var, false, null, new tr7(0), w73Var2, 11);
                        if (ob5VarM2498q == null) {
                        }
                        ob5 ob5VarM7530Q = ni0.m7530Q(ob5VarM6292o.mo6714D(ob5VarM2498q), 20.0f, 17.0f);
                        s15 s15VarM9036c3 = qz0.m9036c(fv7.f10109n, false);
                        int iHashCode4 = Long.hashCode(k93Var11.f17470T);
                        n16 n16VarM6082l4 = k93Var11.m6082l();
                        ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var11, ob5VarM7530Q);
                        ni1.f23866d.getClass();
                        k93Var11.m6071f0();
                        if (k93Var11.f17469S) {
                            k93Var11.m6080k(dc4Var);
                        } else {
                            k93Var11.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var11, s15VarM9036c3);
                        tt4.m10372G(fv7.f10074E, k93Var11, n16VarM6082l4);
                        tt4.m10372G(fv7.f10076G, k93Var11, Integer.valueOf(iHashCode4));
                        tt4.m10369D(k93Var11);
                        tt4.m10372G(fv7.f10073D, k93Var11, ob5VarM11941P4);
                        pw8.m8565b(ec4.m2880a((dl8) cj8.f4488p.getValue(), new Object[0], k93Var11), null, j, qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var11), 0L, null, new ir8(3), 0L, 0, false, 0, 0, null, null, k93Var11, 1597824, 0, 260906);
                        k93Var11.m6090p(true);
                    } else {
                        lb5Var = lb5Var3;
                    }
                    ob5VarM2498q = lb5Var;
                    ob5 ob5VarM7530Q2 = ni0.m7530Q(ob5VarM6292o.mo6714D(ob5VarM2498q), 20.0f, 17.0f);
                    s15 s15VarM9036c4 = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode5 = Long.hashCode(k93Var11.f17470T);
                    n16 n16VarM6082l5 = k93Var11.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var11, ob5VarM7530Q2);
                    ni1.f23866d.getClass();
                    k93Var11.m6071f0();
                    if (k93Var11.f17469S) {
                        k93Var11.m6080k(dc4Var);
                    } else {
                        k93Var11.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var11, s15VarM9036c4);
                    tt4.m10372G(fv7.f10074E, k93Var11, n16VarM6082l5);
                    tt4.m10372G(fv7.f10076G, k93Var11, Integer.valueOf(iHashCode5));
                    tt4.m10369D(k93Var11);
                    tt4.m10372G(fv7.f10073D, k93Var11, ob5VarM11941P5);
                    pw8.m8565b(ec4.m2880a((dl8) cj8.f4488p.getValue(), new Object[0], k93Var11), null, j, qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var11), 0L, null, new ir8(3), 0L, 0, false, 0, 0, null, null, k93Var11, 1597824, 0, 260906);
                    k93Var11.m6090p(true);
                } else {
                    k93Var11.m6056W();
                }
                return dc9Var;
            case 11:
                k93 k93Var12 = (k93) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var12.m6053T(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    qm4.m8772c(0, w73Var, k93Var12);
                    xo4.m12268c(k93Var12, ob8.m7964h(lb5Var2, 16.0f));
                } else {
                    k93Var12.m6056W();
                }
                return dc9Var;
            case 12:
                k93 k93Var13 = (k93) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var13.m6053T(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    qm4.m8770a(0, w73Var, k93Var13);
                    xo4.m12268c(k93Var13, ob8.m7964h(lb5Var2, 24.0f));
                    qm4.m8771b(0, k93Var13);
                    xo4.m12268c(k93Var13, ob8.m7964h(lb5Var2, 8.0f));
                } else {
                    k93Var13.m6056W();
                }
                return dc9Var;
            case 13:
                k93 k93Var14 = (k93) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var14.m6053T(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    qm4.m8778i(ec4.m2880a((dl8) tj8.f34139i.getValue(), new Object[0], k93Var14), ec4.m2880a((dl8) oj8.f25681u0.getValue(), new Object[0], k93Var14), this.f35404j, k93Var14, 0, 0);
                } else {
                    k93Var14.m6056W();
                }
                return dc9Var;
            case 14:
                k93 k93Var15 = (k93) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var15.m6053T(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    qp4.m8843b(this.f35404j, ni0.m7533T(ob8.m7962f(lb5Var2, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13), false, null, null, vv6.f37658h, k93Var15, 196656, 28);
                } else {
                    k93Var15.m6056W();
                }
                return dc9Var;
            case 15:
                tz0 tz0Var6 = (tz0) obj;
                k93 k93Var16 = (k93) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                tz0Var6.getClass();
                if ((iIntValue16 & 6) == 0) {
                    iIntValue16 |= k93Var16.m6070f(tz0Var6) ? 4 : 2;
                }
                if (k93Var16.m6053T(iIntValue16 & 1, (iIntValue16 & 19) != 18)) {
                    z14.m12806d(this.f35404j, tz0Var6.mo10593a(lb5Var2), false, null, null, vv6.f37660i, k93Var16, 1572864, 60);
                } else {
                    k93Var16.m6056W();
                }
                return dc9Var;
            case 16:
                k93 k93Var17 = (k93) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var17.m6053T(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    qp4.m8843b(this.f35404j, C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 48.0f), ot7.m8136b(24.0f)), bc1.f2451e, e65.f7205r), false, null, null, AbstractC0021ak.f930h, k93Var17, 196608, 28);
                    xo4.m12268c(k93Var17, ob8.m7964h(lb5Var2, 12.0f));
                } else {
                    k93Var17.m6056W();
                }
                return dc9Var;
            case 17:
                wz0 wz0Var = (wz0) obj;
                k93 k93Var18 = (k93) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                wz0Var.getClass();
                long j2 = wz0Var.f39464b;
                if ((iIntValue18 & 6) == 0) {
                    iIntValue18 |= k93Var18.m6070f(wz0Var) ? 4 : 2;
                }
                if (k93Var18.m6053T(iIntValue18 & 1, (iIntValue18 & 19) != 18)) {
                    float fM11728c = wz0Var.m11728c();
                    float f2 = 0.72f * fM11728c;
                    float f3 = ((gb2) C0860x5.m11839H(new gb2(wz0Var.m11729d()), new gb2(f2))).f10801i;
                    lx5 lx5VarM4698b = hr3.m4698b((ae2) ud2.f35444C.getValue(), k93Var18, 0);
                    boolean zM6070f = k93Var18.m6070f(w73Var);
                    Object objM6051Q2 = k93Var18.m6051Q();
                    Object obj4 = objM6051Q2;
                    if (zM6070f || objM6051Q2 == c0769up) {
                        q42 q42VarM271b = ae8.m271b(new C0346jb(w73Var, (byte) 19));
                        k93Var18.m6083l0(q42VarM271b);
                        obj4 = q42VarM271b;
                    }
                    if (((Boolean) ((jg8) obj4).getValue()).booleanValue()) {
                        k93Var18.m6065c0(-1857082490);
                        e42 e42Var = (e42) k93Var18.m6078j(oj1.f25525h);
                        f = 0.115f;
                        ce4 ce4Var = (ce4) k93Var18.m6078j(oj1.f25531n);
                        long jM7603h = (((long) nl1.m7603h(j2)) << 32) | (((long) nl1.m7602g(j2)) & 4294967295L);
                        int iMo849H0 = e42Var.mo849H0(f3);
                        int i2 = (int) (jM7603h >> 32);
                        if (i2 <= 0 || ((int) (jM7603h & 4294967295L)) <= 0 || iMo849H0 <= 0) {
                            lx5Var = lx5VarM4698b;
                            z = false;
                            k93Var18.m6065c0(-1855823890);
                            k93Var18.m6090p(false);
                        } else {
                            k93Var18.m6065c0(-1856773358);
                            int i3 = (i2 - iMo849H0) / 2;
                            int iMo849H1 = e42Var.mo849H0(fM11728c * 0.115f);
                            t04 t04Var = new t04(i3, iMo849H1, i3 + iMo849H0, iMo849H1 + iMo849H0);
                            lx5Var = lx5VarM4698b;
                            k93Var18.m6061a0(-1306814943, k93Var18.m6042H(k93Var18.m6042H(k93Var18.m6042H(k93Var18.m6042H(lx5Var, new x04(jM7603h)), t04Var), e42Var), ce4Var));
                            boolean zM6074h = k93Var18.m6074h(lx5Var) | k93Var18.m6068e(jM7603h) | k93Var18.m6070f(t04Var) | k93Var18.m6070f(e42Var) | k93Var18.m6066d(ce4Var.ordinal());
                            Object objM6051Q3 = k93Var18.m6051Q();
                            if (zM6074h || objM6051Q3 == c0769up) {
                                objM6051Q3 = new xi2(lx5Var, jM7603h, t04Var, e42Var, ce4Var, null);
                                k93Var18.m6083l0(objM6051Q3);
                            }
                            C0765ul c0765ul = (C0765ul) vz4.m11208v((m83) objM6051Q3, k93Var18, null).getValue();
                            if (c0765ul == null) {
                                k93Var18.m6065c0(-1856043991);
                                k93Var18.m6090p(false);
                                z = false;
                            } else {
                                k93Var18.m6065c0(-1856043990);
                                ob5 ob5VarM7960d = ob8.m7960d(lb5Var2, 1.0f);
                                boolean zM6070f2 = k93Var18.m6070f(w73Var);
                                Object objM6051Q4 = k93Var18.m6051Q();
                                Object obj5 = objM6051Q4;
                                if (zM6070f2 || objM6051Q4 == c0769up) {
                                    C0790v9 c0790v9 = new C0790v9(w73Var, (byte) 8);
                                    k93Var18.m6083l0(c0790v9);
                                    obj5 = c0790v9;
                                }
                                vv6.m11119e(c0765ul, z14.m12788B(ob5VarM7960d, (y73) obj5), tm1.f34376f, k93Var18, 24624, 232);
                                z = false;
                                k93Var18.m6090p(false);
                            }
                            k93Var18.m6090p(z);
                            k93Var18.m6090p(z);
                        }
                        k93Var18.m6090p(z);
                    } else {
                        f2 = f2;
                        lx5Var = lx5VarM4698b;
                        f = 0.115f;
                        k93Var18.m6065c0(-1855813970);
                        k93Var18.m6090p(false);
                    }
                    mx0 mx0Var = fv7.f10106k;
                    ob5 ob5VarM7970n = ob8.m7970n(wz0Var.m11727b(lb5Var2, mx0Var), f3);
                    boolean zM6070f3 = k93Var18.m6070f(w73Var) | k93Var18.m6064c(fM11728c);
                    Object objM6051Q5 = k93Var18.m6051Q();
                    Object obj6 = objM6051Q5;
                    if (zM6070f3 || objM6051Q5 == c0769up) {
                        ks1 ks1Var = new ks1(w73Var, fM11728c, (byte) 4);
                        k93Var18.m6083l0(ks1Var);
                        obj6 = ks1Var;
                    }
                    ob5 ob5VarM12788B = z14.m12788B(ob5VarM7970n, (y73) obj6);
                    boolean zM6070f4 = k93Var18.m6070f(w73Var);
                    Object objM6051Q6 = k93Var18.m6051Q();
                    Object obj7 = objM6051Q6;
                    if (zM6070f4 || objM6051Q6 == c0769up) {
                        C0790v9 c0790v10 = new C0790v9(w73Var, (byte) 9);
                        k93Var18.m6083l0(c0790v10);
                        obj7 = c0790v10;
                    }
                    vv6.m11118d(lx5Var, null, ld0.m6765r(ob5VarM12788B, (y73) obj7), null, tm1.f34371a, 0.0f, null, k93Var18, 24632, 104);
                    qz0.m9034a(C0863x8.m11969p(ob8.m7971o(ni0.m7533T(wz0Var.m11727b(lb5Var2, mx0Var), 0.0f, fM11728c * f, 0.0f, 0.0f, 13), 36.0f, 3.0f), bc1.m1005c(0.47f, bc1.f2451e), ot7.f26218a), k93Var18, 0);
                    gc6.m4002e(ni0.m7533T(wz0Var.m11727b(lb5Var2, mx0Var), 0.0f, f2, 0.0f, 0.0f, 13), k93Var18, 0);
                    ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var2, 1.0f);
                    Object objM6051Q7 = k93Var18.m6051Q();
                    Object obj8 = objM6051Q7;
                    if (objM6051Q7 == c0769up) {
                        xs5 xs5Var = new xs5((byte) 28);
                        k93Var18.m6083l0(xs5Var);
                        obj8 = xs5Var;
                    }
                    qz0.m9034a(ld0.m6765r(ob5VarM7960d2, (y73) obj8), k93Var18, 0);
                } else {
                    k93Var18.m6056W();
                }
                return dc9Var;
            case 18:
                u15 u15Var = (u15) obj;
                o15 o15Var = (o15) obj2;
                nl1 nl1Var = (nl1) obj3;
                u15Var.getClass();
                o15Var.getClass();
                int iIntValue19 = ((Number) w73Var.mo240b()).intValue();
                int i4 = iIntValue19 < 0 ? 0 : iIntValue19;
                l36 l36VarMo30s = o15Var.mo30s(nl1.m7596a(nl1Var.f24018a, 0, 0, i4, i4, 3));
                return u15Var.mo7507T(l36VarMo30s.f19043i, i4, xn2Var, new C0077c0(l36VarMo30s, (byte) 16));
            case 19:
                tz0 tz0Var7 = (tz0) obj;
                k93 k93Var19 = (k93) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                tz0Var7.getClass();
                if ((iIntValue20 & 6) == 0) {
                    iIntValue20 |= k93Var19.m6070f(tz0Var7) ? 4 : 2;
                }
                if (k93Var19.m6053T(iIntValue20 & 1, (iIntValue20 & 19) != 18)) {
                    z14.m12806d(this.f35404j, tz0Var7.mo10593a(lb5Var2), false, null, null, kg3.f17841r, k93Var19, 1572864, 60);
                } else {
                    k93Var19.m6056W();
                }
                return dc9Var;
            case 20:
                tz0 tz0Var8 = (tz0) obj;
                k93 k93Var20 = (k93) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                tz0Var8.getClass();
                if ((iIntValue21 & 6) == 0) {
                    iIntValue21 |= k93Var20.m6070f(tz0Var8) ? 4 : 2;
                }
                if (k93Var20.m6053T(iIntValue21 & 1, (iIntValue21 & 19) != 18)) {
                    ob5 ob5VarM2498q4 = ds7.m2498q(tz0Var8.mo10593a(lb5Var2), false, null, new tr7(0), this.f35404j, 11);
                    s15 s15VarM9036c5 = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode6 = Long.hashCode(k93Var20.f17470T);
                    n16 n16VarM6082l6 = k93Var20.m6082l();
                    ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var20, ob5VarM2498q4);
                    ni1.f23866d.getClass();
                    k93Var20.m6071f0();
                    if (k93Var20.f17469S) {
                        k93Var20.m6080k(dc4Var);
                    } else {
                        k93Var20.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var20, s15VarM9036c5);
                    tt4.m10372G(fv7.f10074E, k93Var20, n16VarM6082l6);
                    tt4.m10372G(fv7.f10076G, k93Var20, Integer.valueOf(iHashCode6));
                    tt4.m10369D(k93Var20);
                    tt4.m10372G(fv7.f10073D, k93Var20, ob5VarM11941P6);
                    lq3.m6935a(z14.m12824x(), ec4.m2880a((dl8) oj8.f25679t0.getValue(), new Object[0], k93Var20), ob8.m7970n(lb5Var2, 26.0f), bc1.f2451e, k93Var20, 3456, 0);
                    k93Var20.m6090p(true);
                } else {
                    k93Var20.m6056W();
                }
                return dc9Var;
            case 21:
                tz0 tz0Var9 = (tz0) obj;
                k93 k93Var21 = (k93) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                tz0Var9.getClass();
                if ((iIntValue22 & 6) == 0) {
                    iIntValue22 |= k93Var21.m6070f(tz0Var9) ? 4 : 2;
                }
                if (k93Var21.m6053T(iIntValue22 & 1, (iIntValue22 & 19) != 18)) {
                    ob5 ob5VarM8834C = qp4.m8834C(tz0Var9.mo10593a(lb5Var2), 0.0f, false, null, null, this.f35404j, 15);
                    s15 s15VarM9036c6 = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode7 = Long.hashCode(k93Var21.f17470T);
                    n16 n16VarM6082l7 = k93Var21.m6082l();
                    ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var21, ob5VarM8834C);
                    ni1.f23866d.getClass();
                    k93Var21.m6071f0();
                    if (k93Var21.f17469S) {
                        k93Var21.m6080k(dc4Var);
                    } else {
                        k93Var21.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var21, s15VarM9036c6);
                    tt4.m10372G(fv7.f10074E, k93Var21, n16VarM6082l7);
                    tt4.m10372G(fv7.f10076G, k93Var21, Integer.valueOf(iHashCode7));
                    tt4.m10369D(k93Var21);
                    tt4.m10372G(fv7.f10073D, k93Var21, ob5VarM11941P7);
                    lq3.m6935a(du4.m2566z(), ec4.m2880a((dl8) kk8.f18131C0.getValue(), new Object[0], k93Var21), ob8.m7970n(lb5Var2, 26.0f), bc1.f2451e, k93Var21, 3456, 0);
                    k93Var21.m6090p(true);
                } else {
                    k93Var21.m6056W();
                }
                return dc9Var;
            default:
                u15 u15Var2 = (u15) obj;
                o15 o15Var2 = (o15) obj2;
                nl1 nl1Var2 = (nl1) obj3;
                float f4 = ((gb2) w73Var.mo240b()).f10801i;
                l36 l36VarMo30s2 = o15Var2.mo30s(nl1.m7596a(nl1Var2.f24018a, 0, 0, ol1.m8076f(gb2.m3991c(f4, Float.NaN) ? 0 : u15Var2.mo849H0(f4), nl1Var2.f24018a), 0, 11));
                return u15Var2.mo7507T(l36VarMo30s2.f19043i, l36VarMo30s2.f19044j, xn2Var, new C0077c0(l36VarMo30s2, (byte) 20));
        }
    }
}
