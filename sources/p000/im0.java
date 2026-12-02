package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class im0 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14760i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y73 f14761j;

    public /* synthetic */ im0(y73 y73Var, byte b) {
        this.f14760i = b;
        this.f14761j = y73Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        pr3 pr3VarM9671r;
        byte b = this.f14760i;
        float f = 20.0f;
        float f2 = 0.0f;
        dc4 dc4Var = te4.f33812a0;
        byte b2 = 2;
        float f3 = 1.0f;
        lb5 lb5Var = lb5.f19503i;
        int i = 0;
        boolean z = true;
        byte b3 = 16;
        dc9 dc9Var = dc9.f5870a;
        y73 y73Var = this.f14761j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    for (ul0 ul0Var : ul0.f35829l) {
                        ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, f3), 48.0f, f2, b2);
                        tr7 tr7Var = new tr7(i);
                        boolean zM6070f = k93Var.m6070f(y73Var) | k93Var.m6066d(ul0Var.ordinal());
                        Object objM6051Q = k93Var.m6051Q();
                        if (zM6070f || objM6051Q == ti1.f33974a) {
                            objM6051Q = new C0058bh(y73Var, ul0Var, b3);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ob5 ob5VarM7530Q = ni0.m7530Q(qp4.m8834C(ob5VarM7966j, 0.98f, false, null, tr7Var, (w73) objM6051Q, 6), 18.0f, 10.0f);
                        cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, z, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
                        int iHashCode = Long.hashCode(k93Var.f17470T);
                        n16 n16VarM6082l = k93Var.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7530Q);
                        ni1.f23866d.getClass();
                        k93Var.m6071f0();
                        if (k93Var.f17469S) {
                            k93Var.m6080k(dc4Var);
                        } else {
                            k93Var.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
                        tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                        tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                        tt4.m10369D(k93Var);
                        tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                        int i2 = 14;
                        if (ul0Var == ul0.SORT) {
                            pr3VarM9671r = s85.m9671r();
                            i2 = 14;
                        } else {
                            pr3VarM9671r = r00.f29639J;
                            if (pr3VarM9671r == null) {
                                or3 or3Var = new or3("Outlined.GraphicEq", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i3 = hi9.f12865a;
                                te8 te8Var = new te8(bc1.f2448b);
                                vk1 vk1Var = new vk1((byte) 14);
                                vk1Var.m11052F(7.0f, 18.0f);
                                vk1Var.m11048B(2.0f);
                                vk1Var.m11049C(9.0f, 6.0f);
                                vk1Var.m11049C(7.0f, 6.0f);
                                vk1Var.m11061O(12.0f);
                                vk1Var.m11064w();
                                vk1Var.m11052F(11.0f, 22.0f);
                                vk1Var.m11048B(2.0f);
                                vk1Var.m11049C(13.0f, 2.0f);
                                vk1Var.m11048B(-2.0f);
                                vk1Var.m11061O(f);
                                vk1Var.m11064w();
                                vk1Var.m11052F(3.0f, 14.0f);
                                vk1Var.m11048B(2.0f);
                                vk1Var.m11061O(-4.0f);
                                vk1Var.m11049C(3.0f, 10.0f);
                                vk1Var.m11061O(4.0f);
                                vk1Var.m11064w();
                                vk1Var.m11052F(15.0f, 18.0f);
                                vk1Var.m11048B(2.0f);
                                vk1Var.m11049C(17.0f, 6.0f);
                                vk1Var.m11048B(-2.0f);
                                vk1Var.m11061O(12.0f);
                                vk1Var.m11064w();
                                vk1Var.m11052F(19.0f, 10.0f);
                                vk1Var.m11061O(4.0f);
                                vk1Var.m11048B(2.0f);
                                vk1Var.m11061O(-4.0f);
                                vk1Var.m11048B(-2.0f);
                                vk1Var.m11064w();
                                or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                                pr3 pr3VarM8125e = or3Var.m8125e();
                                r00.f29639J = pr3VarM8125e;
                                pr3VarM9671r = pr3VarM8125e;
                            }
                            f = 20.0f;
                        }
                        ob5 ob5VarM7970n = ob8.m7970n(lb5Var, f);
                        long j = bc1.f2451e;
                        k93 k93Var2 = k93Var;
                        lq3.m6935a(pr3VarM9671r, null, ob5VarM7970n, j, k93Var2, 3504, 0);
                        pw8.m8565b(ec4.m2880a(ul0Var.f35830i, new Object[0], k93Var2), null, j, qu4.m8959o(i2), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 24960, 0, 261994);
                        k93Var2.m6090p(true);
                        k93Var = k93Var2;
                        z = true;
                        i = 0;
                        f2 = 0.0f;
                        b2 = 2;
                        f3 = 1.0f;
                        b3 = 16;
                    }
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 1:
                k93 k93Var3 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    e72.m2809c(null, ot7.m8136b(26.0f), ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 20.0f, 0.0f, 2), null, bc1.m1005c(0.025f, bc1.f2451e), e72.m2831y(-283267774, new im0(y73Var, b2), k93Var3), k93Var3, 221574, 8);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case 2:
                k93 k93Var4 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (k93Var4.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var4, 0);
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
                    tt4.m10372G(fv7.f10075F, k93Var4, xc1VarM11457a);
                    tt4.m10372G(fv7.f10074E, k93Var4, n16VarM6082l2);
                    tt4.m10372G(fv7.f10076G, k93Var4, Integer.valueOf(iHashCode2));
                    tt4.m10369D(k93Var4);
                    tt4.m10372G(fv7.f10073D, k93Var4, ob5VarM11941P2);
                    k93Var4.m6065c0(1602050499);
                    int i4 = 0;
                    for (Object obj4 : sp0.f32669n) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            zl5.m13018R();
                            throw null;
                        }
                        sp0 sp0Var = (sp0) obj4;
                        if (i4 > 0) {
                            k93Var4.m6065c0(-131206608);
                            fy5.m3815d(null, 0.0f, qp0.f29175c, k93Var4, 384, 3);
                        } else {
                            k93Var4.m6065c0(227599929);
                        }
                        k93Var4.m6090p(false);
                        qp0.m8829g(sp0Var, y73Var, k93Var4, 0);
                        i4 = i5;
                    }
                    k93Var4.m6090p(false);
                    k93Var4.m6090p(true);
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            default:
                y73Var.mo37c(new nq5(((nt6) obj2).f24345c));
                return dc9Var;
        }
    }
}
