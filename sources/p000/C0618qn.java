package p000;

import java.util.List;

/* JADX INFO: renamed from: qn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0618qn implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f29016i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f29017j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f29018k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f29019l;

    public /* synthetic */ C0618qn(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.f29016i = b;
        this.f29018k = obj;
        this.f29019l = obj2;
        this.f29017j = obj3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        k93 k93Var;
        byte b = this.f29016i;
        C0769up c0769up = ti1.f33974a;
        dc4 dc4Var = te4.f33812a0;
        boolean z = false;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f29017j;
        Object obj4 = this.f29019l;
        Object obj5 = this.f29018k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC0841wn.m11590b((mx0) obj5, (ru6) obj4, (bh1) obj3, (k93) obj, i15.m4828F(27655));
                return dc9Var;
            case 1:
                ob5 ob5Var = (ob5) obj5;
                ef5 ef5Var = (ef5) obj4;
                bh1 bh1Var = (bh1) obj3;
                k93 k93Var2 = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objM6051Q = k93Var2.m6051Q();
                    if (objM6051Q == c0769up) {
                        objM6051Q = new C0864x9(ef5Var, (byte) 4);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM2470L = ds7.m2470L(ob5Var, (y73) objM6051Q);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, true);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2470L);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    ml1.m7230r(0, bh1Var, k93Var2, true);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 2:
                ((Integer) obj2).getClass();
                C0823w5.m11366b((y73) obj5, (ob5) obj4, (y73) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 3:
                ((Integer) obj2).getClass();
                w20.m11258d((r30) obj5, (y73) obj4, (w73) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 4:
                String str = (String) obj4;
                m83 m83Var = (m83) obj3;
                List list = (List) obj;
                Integer num = (Integer) obj2;
                num.intValue();
                list.getClass();
                fb4 fb4Var = ((n60) ((y60) obj5).f41396d.getValue()).f23308a;
                if (z14.m12812k(fb4Var != null ? fb4Var.f9151b : null, str)) {
                    m83Var.mo5o(list, num);
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                o99.m7856b((List) obj5, (y73) obj4, (ob5) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                xr0.m12308d((String) obj5, (y73) obj4, (ob5) obj3, (k93) obj, i15.m4828F(385));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                ni0.m7540a((c43) obj5, (v27) obj4, (w73) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                oj1.m8042a((ViewTreeObserverOnGlobalLayoutListenerC0429lj) obj5, (sd9) obj4, (bh1) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 9:
                ((Integer) obj2).getClass();
                dz0.m2628H((ob5) obj5, (yu8) obj4, (bh1) obj3, (k93) obj, i15.m4828F(385));
                return dc9Var;
            case 10:
                ((Integer) obj2).getClass();
                gk2.m4121b((if2) obj5, (Long) obj4, (C0765ul) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 11:
                tc6 tc6Var = (tc6) obj5;
                xc6 xc6Var = (xc6) obj4;
                lx5 lx5Var = (lx5) obj3;
                k93 k93Var3 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ic6 ic6Var = (ic6) tc6Var.f33720l.getValue();
                    if (ic6Var != null) {
                        k93Var3.m6065c0(-1201973632);
                        q53.m8654e(ic6Var.f14292c, ec4.m2880a((dl8) tj8.f34095K.getValue(), new Object[0], k93Var3), k93Var3, 0);
                        q53.m8655f(xc6Var, ic6Var.f14291b, k93Var3, 0);
                        k93Var3.m6090p(false);
                    } else {
                        k93Var3.m6065c0(-1201736265);
                        boolean zIsEmpty = xc6Var.m12090c().isEmpty();
                        lb5 lb5Var = lb5.f19503i;
                        C0769up c0769up2 = tm1.f34371a;
                        if (zIsEmpty) {
                            k93Var3.m6065c0(1069614132);
                            vv6.m11118d(lx5Var, ec4.m2880a((dl8) tj8.f34095K.getValue(), new Object[0], k93Var3), ob8.m7960d(lb5Var, 1.0f), null, c0769up2, 0.0f, null, k93Var3, 24968, 104);
                            k93Var = k93Var3;
                        } else {
                            k93Var = k93Var3;
                            k93Var.m6065c0(-1201579188);
                        }
                        k93Var.m6090p(false);
                        for (vc6 vc6Var : xc6Var.m12090c()) {
                            k93Var.m6061a0(1282595558, Long.valueOf(vc6Var.f36854a));
                            lx5 lx5Var2 = ((n07) vc6Var.f36856c).f23090b;
                            String strM2880a = vc6Var == xb1.m12067r0(xc6Var.m12090c()) ? ec4.m2880a((dl8) tj8.f34095K.getValue(), new Object[0], k93Var) : null;
                            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                            boolean zM6070f = k93Var.m6070f(xc6Var) | k93Var.m6074h(vc6Var);
                            Object objM6051Q2 = k93Var.m6051Q();
                            if (zM6070f || objM6051Q2 == c0769up) {
                                objM6051Q2 = new h53(xc6Var, vc6Var, (byte) 1);
                                k93Var.m6083l0(objM6051Q2);
                            }
                            C0769up c0769up3 = c0769up2;
                            vv6.m11118d(lx5Var2, strM2880a, z14.m12788B(ob5VarM7960d, (y73) objM6051Q2), null, c0769up3, 0.0f, null, k93Var, 24584, 104);
                            c0769up2 = c0769up3;
                            k93Var.m6090p(false);
                        }
                        k93Var.m6090p(false);
                    }
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case 12:
                ((Float) obj2).getClass();
                ((ar7) obj).getClass();
                return Float.valueOf(((tc6) obj5).m10191h((qc6) obj4) + ((hc6) obj3).f12537d);
            case 13:
                ((Integer) obj2).getClass();
                ds7.m2489h((Integer) obj5, (w73) obj4, (y73) obj3, (k93) obj, i15.m4828F(49));
                return dc9Var;
            case 14:
                se7 se7Var = (se7) obj5;
                j39 j39Var = (j39) obj4;
                xf6 xf6Var = (xf6) obj3;
                k93 k93Var4 = (k93) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (k93Var4.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    bz4.m1387a(se7Var, j39Var, xf6Var.f40242a == bf6.f2585i, null, k93Var4, j39.f15649n << 3);
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case 15:
                nj3 nj3Var = (nj3) obj5;
                String str2 = (String) obj3;
                int iIntValue4 = ((Integer) obj).intValue();
                int iIntValue5 = ((Integer) obj2).intValue();
                hj3 hj3Var = (hj3) nj3Var.f23908h.getValue();
                if (z14.m12812k(hj3Var.f12895b, (String) obj4) && z14.m12812k(hj3Var.f12896c, str2)) {
                    ej3 ej3Var = nj3Var.f23907g;
                    if (z14.m12812k(((hj3) ej3Var.f7829t.getValue()).f12895b, ej3Var.f7812c.mo240b())) {
                        ej3Var.f7823n.mo37c(new gh3(iIntValue4, iIntValue5));
                    }
                }
                return dc9Var;
            case 16:
                ((Integer) obj2).getClass();
                l14.m6456c((pv3) obj5, (w73) obj4, (w73) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 17:
                id0 id0Var = (id0) obj4;
                lo2 lo2Var = (lo2) obj3;
                t07 t07Var = (t07) obj;
                long jLongValue = ((Long) obj2).longValue();
                t07Var.getClass();
                if (!((Boolean) ((kg8) obj5).getValue()).booleanValue() && !id0Var.f14301A && z14.m12812k(id0Var.f14322p.f32186i.getValue(), t07Var) && ((Number) lo2Var.getValue()).longValue() == jLongValue && e72.m2825s(2026)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 18:
                ((Integer) obj2).getClass();
                qm4.m8773d((tk4) obj5, (y73) obj4, (ob5) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 19:
                ((Integer) obj2).getClass();
                qm4.m8776g((sm4) obj5, (w73) obj4, (w73) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 20:
                ((Integer) obj2).getClass();
                fy5.m3820i((Object[]) obj5, (mn4) obj4, (y73) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 21:
                List list2 = ((br4) obj5).f3176a;
                y73 y73Var = (y73) obj4;
                y73 y73Var2 = (y73) obj3;
                k93 k93Var5 = (k93) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (k93Var5.m6053T(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    ar4.m555f((fq4) xb1.m12058i0(list2), y73Var, y73Var2, list2.size(), k93Var5, fq4.f9801c, 0);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
            case 22:
                uz4 uz4Var = (uz4) obj5;
                List list3 = (List) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                list3.getClass();
                String str3 = ((z20) obj4).f42729a;
                str3.getClass();
                uz4Var.m10843t();
                l86.m6593H(uz4Var.f36312d, list3, iIntValue7, null, new n96(str3), new C0563p5(EnumC0309i9.f14083o, str3), null, (rh7) obj3, null, 1460);
                return dc9Var;
            case 23:
                String str4 = (String) obj;
                str4.getClass();
                fy4.m3721G((C0715t8) obj4, (ef5) obj3, EnumC0527o6.f24869m, str4, new C0563p5(EnumC0309i9.f14085q), new qw4((xi5) obj5, str4, (String) obj2, (byte) 2));
                return dc9Var;
            case 24:
                uz4 uz4Var2 = (uz4) obj5;
                List list4 = (List) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                list4.getClass();
                String str5 = ((c40) obj4).f3681a;
                str5.getClass();
                uz4Var2.m10843t();
                l86.m6593H(uz4Var2.f36312d, list4, iIntValue8, null, new n96(str5), new C0563p5(EnumC0309i9.f14083o, str5), null, (rh7) obj3, null, 1460);
                return dc9Var;
            case 25:
                ob5 ob5Var2 = (ob5) obj5;
                jy7 jy7Var = (jy7) obj4;
                bh1 bh1Var2 = (bh1) obj3;
                k93 k93Var6 = (k93) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (k93Var6.m6053T(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    ob5 ob5VarM6747Q = ld0.m6747Q(mr9.m7292C(ni0.m7531R(ob5Var2, 0.0f, e95.f7360a, 1)), jy7Var, false, 14);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var6, 0);
                    int iHashCode2 = Long.hashCode(k93Var6.f17470T);
                    n16 n16VarM6082l2 = k93Var6.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var6, ob5VarM6747Q);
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
                    bh1Var2.mo25g(yc1.f41668a, k93Var6, 6);
                    k93Var6.m6090p(true);
                } else {
                    k93Var6.m6056W();
                }
                return dc9Var;
            case 26:
                ((Integer) obj2).getClass();
                k15.m5944a((bi5) obj5, (jv7) obj4, (bh1) obj3, (k93) obj, i15.m4828F(385));
                return dc9Var;
            case 27:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                e65.m2776G((zo1) obj5, null, null, new cj5(fFloatValue, (v18) obj4, (bi5) obj3, (nn1) null), 3);
                return dc9Var;
            case 28:
                ((Integer) obj2).getClass();
                zn5.m13071f((uk5) obj5, (String) obj4, (w73) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            default:
                l86 l86Var = (l86) obj5;
                ms6 ms6Var = (ms6) obj4;
                ef5 ef5Var2 = (ef5) obj3;
                int iIntValue10 = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ef5Var2.setValue(zBooleanValue ? Long.valueOf(l86Var.m6665w()) : null);
                if (zBooleanValue) {
                    ms6Var.m7325t(true);
                } else {
                    fr6.m3621j(ms6Var.f22710c, iIntValue10, false, Long.valueOf(l86Var.m6665w()), 2);
                }
                return dc9Var;
        }
    }

    public /* synthetic */ C0618qn(Object obj, Object obj2, Object obj3, byte b) {
        this.f29016i = b;
        this.f29018k = obj;
        this.f29019l = obj2;
        this.f29017j = obj3;
    }
}
