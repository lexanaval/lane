package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hm0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12993i;

    public /* synthetic */ hm0(byte b) {
        this.f12993i = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f12993i;
        lb5 lb5Var = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                return ov6.m8178f(-1812805757, (k93) obj, false);
            case 1:
                ((Integer) obj2).getClass();
                gn0.m4168d(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                ((rp0) obj2).getClass();
                return "section:" + iIntValue;
            case 3:
                ((Integer) obj2).getClass();
                return ov6.m8178f(-1159360313, (k93) obj, false);
            case 4:
                rn3 rn3Var = (rn3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                rn3Var.getClass();
                return Character.valueOf(rn3Var.f30818a.charAt(iIntValue2));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                tb1.m10137e(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                String str = (String) obj;
                oo1 oo1Var = (oo1) obj2;
                str.getClass();
                oo1Var.getClass();
                if (str.length() == 0) {
                    return oo1Var.toString();
                }
                return str + ", " + oo1Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                StringBuilder sb = (StringBuilder) obj;
                mb5 mb5Var = (mb5) obj2;
                if (sb.length() > 1) {
                    sb.append(", ");
                }
                sb.append(mb5Var);
                return sb;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                k93 k93Var = (k93) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (k93Var.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 18.0f, 0.0f, 16.0f, 5);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7533T);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob8.m7971o(lb5Var, 36.0f, 4.0f), ot7.m8136b(2.0f)), bc1.m1005c(0.5f, bc1.f2451e), e65.f7205r), k93Var, 0);
                    k93Var.m6090p(true);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 9:
                k93 k93Var2 = (k93) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (k93Var2.m6053T(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    lq3.m6935a(z14.m12824x(), ec4.m2880a((dl8) oj8.f25679t0.getValue(), new Object[0], k93Var2), ob8.m7970n(lb5Var, 26.0f), bc1.f2451e, k93Var2, 3456, 0);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 10:
                k93 k93Var3 = (k93) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (k93Var3.m6053T(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    lq3.m6935a(y95.m12505A(), ec4.m2880a((dl8) ok8.f25765Y.getValue(), new Object[0], k93Var3), null, bc1.f2451e, k93Var3, 3072, 4);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case 11:
                k93 k93Var4 = (k93) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (k93Var4.m6053T(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    lq3.m6935a(rq4.m9399q(), null, null, 0L, k93Var4, 48, 12);
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case 12:
                k93 k93Var5 = (k93) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (k93Var5.m6053T(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    lq3.m6935a(r00.m9058J(), ec4.m2880a((dl8) oj8.f25639Z.getValue(), new Object[0], k93Var5), null, bc1.f2451e, k93Var5, 3072, 4);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
            case 13:
                k93 k93Var6 = (k93) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (!k93Var6.m6053T(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    k93Var6.m6056W();
                }
                return dc9Var;
            case 14:
                k93 k93Var7 = (k93) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (!k93Var7.m6053T(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    k93Var7.m6056W();
                }
                return dc9Var;
            case 15:
                k93 k93Var8 = (k93) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (k93Var8.m6053T(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    m15.m7048i(0, k93Var8);
                    nv4.m7744c(0, k93Var8);
                } else {
                    k93Var8.m6056W();
                }
                return dc9Var;
            case 16:
                k93 k93Var9 = (k93) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (k93Var9.m6053T(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    h15.m4356b(null, null, null, x11.f39556e, k93Var9, 3072, 7);
                } else {
                    k93Var9.m6056W();
                }
                return dc9Var;
            case 17:
                k93 k93Var10 = (k93) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (k93Var10.m6053T(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    lq3.m6935a(s85.m9671r(), ec4.m2880a((dl8) tk8.f34234G.getValue(), new Object[0], k93Var10), ob8.m7970n(lb5Var, 22.0f), w20.f37983c, k93Var10, 3456, 0);
                } else {
                    k93Var10.m6056W();
                }
                return dc9Var;
            case 18:
                k93 k93Var11 = (k93) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                if (k93Var11.m6053T(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    lq3.m6935a(r00.m9058J(), ec4.m2880a((dl8) oj8.f25639Z.getValue(), new Object[0], k93Var11), ob8.m7970n(lb5Var, 20.0f), w20.f37983c, k93Var11, 3456, 0);
                } else {
                    k93Var11.m6056W();
                }
                return dc9Var;
            case 19:
                k93 k93Var12 = (k93) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                if (k93Var12.m6053T(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    lq3.m6935a(z14.m12824x(), ec4.m2880a((dl8) oj8.f25679t0.getValue(), new Object[0], k93Var12), ob8.m7970n(lb5Var, 26.0f), bc1.f2451e, k93Var12, 3456, 0);
                } else {
                    k93Var12.m6056W();
                }
                return dc9Var;
            case 20:
                k93 k93Var13 = (k93) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                if (k93Var13.m6053T(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    lq3.m6935a(r00.m9058J(), ec4.m2880a((dl8) oj8.f25639Z.getValue(), new Object[0], k93Var13), null, bc1.f2451e, k93Var13, 3072, 4);
                } else {
                    k93Var13.m6056W();
                }
                return dc9Var;
            case 21:
                k93 k93Var14 = (k93) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                if (k93Var14.m6053T(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    lq3.m6935a(du4.m2566z(), ec4.m2880a((dl8) cj8.f4483m0.getValue(), new Object[0], k93Var14), null, bc1.f2451e, k93Var14, 3072, 4);
                } else {
                    k93Var14.m6056W();
                }
                return dc9Var;
            case 22:
                k93 k93Var15 = (k93) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                if (k93Var15.m6053T(iIntValue17 & 1, (iIntValue17 & 3) != 2)) {
                    lq3.m6935a(rq4.m9399q(), ec4.m2880a((dl8) ok8.f25755R0.getValue(), new Object[0], k93Var15), ob8.m7970n(lb5Var, 27.0f), bc1.m1005c(0.72f, bc1.f2451e), k93Var15, 3456, 0);
                } else {
                    k93Var15.m6056W();
                }
                return dc9Var;
            case 23:
                k93 k93Var16 = (k93) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                if (k93Var16.m6053T(iIntValue18 & 1, (iIntValue18 & 3) != 2)) {
                    wa0.m11438g(0, k93Var16);
                } else {
                    k93Var16.m6056W();
                }
                return dc9Var;
            case 24:
                k93 k93Var17 = (k93) obj;
                int iIntValue19 = ((Integer) obj2).intValue();
                if (k93Var17.m6053T(iIntValue19 & 1, (iIntValue19 & 3) != 2)) {
                    wa0.m11439h(0, k93Var17);
                } else {
                    k93Var17.m6056W();
                }
                return dc9Var;
            case 25:
                k93 k93Var18 = (k93) obj;
                int iIntValue20 = ((Integer) obj2).intValue();
                if (k93Var18.m6053T(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                    wa0.m11438g(0, k93Var18);
                } else {
                    k93Var18.m6056W();
                }
                return dc9Var;
            case 26:
                k93 k93Var19 = (k93) obj;
                int iIntValue21 = ((Integer) obj2).intValue();
                if (k93Var19.m6053T(iIntValue21 & 1, (iIntValue21 & 3) != 2)) {
                    wa0.m11439h(0, k93Var19);
                } else {
                    k93Var19.m6056W();
                }
                return dc9Var;
            case 27:
                k93 k93Var20 = (k93) obj;
                int iIntValue22 = ((Integer) obj2).intValue();
                if (k93Var20.m6053T(iIntValue22 & 1, (iIntValue22 & 3) != 2)) {
                    lq3.m6935a(kg3.m6301x(), ec4.m2880a((dl8) oj8.f25639Z.getValue(), new Object[0], k93Var20), ob8.m7970n(lb5Var, 18.0f), xr0.f40799b, k93Var20, 3456, 0);
                } else {
                    k93Var20.m6056W();
                }
                return dc9Var;
            case 28:
                k93 k93Var21 = (k93) obj;
                int iIntValue23 = ((Integer) obj2).intValue();
                if (k93Var21.m6053T(iIntValue23 & 1, (iIntValue23 & 3) != 2)) {
                    pr3 pr3VarM8125e = C0863x8.f39943v;
                    if (pr3VarM8125e == null) {
                        or3 or3Var = new or3("Filled.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i = hi9.f12865a;
                        te8 te8Var = new te8(bc1.f2448b);
                        vk1 vk1Var = new vk1((byte) 14);
                        vk1Var.m11052F(20.0f, 11.0f);
                        vk1Var.m11047A(7.83f);
                        vk1Var.m11050D(5.59f, -5.59f);
                        vk1Var.m11049C(12.0f, 4.0f);
                        vk1Var.m11050D(-8.0f, 8.0f);
                        vk1Var.m11050D(8.0f, 8.0f);
                        vk1Var.m11050D(1.41f, -1.41f);
                        vk1Var.m11049C(7.83f, 13.0f);
                        vk1Var.m11047A(20.0f);
                        vk1Var.m11061O(-2.0f);
                        vk1Var.m11064w();
                        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                        pr3VarM8125e = or3Var.m8125e();
                        C0863x8.f39943v = pr3VarM8125e;
                    }
                    lq3.m6935a(pr3VarM8125e, ec4.m2880a((dl8) oj8.f25679t0.getValue(), new Object[0], k93Var21), null, bc1.f2451e, k93Var21, 3072, 4);
                } else {
                    k93Var21.m6056W();
                }
                return dc9Var;
            default:
                k93 k93Var22 = (k93) obj;
                int iIntValue24 = ((Integer) obj2).intValue();
                if (k93Var22.m6053T(iIntValue24 & 1, (iIntValue24 & 3) != 2)) {
                    lq3.m6935a(ka5.m6145s(), ec4.m2880a((dl8) kk8.f18153N0.getValue(), new Object[0], k93Var22), null, bc1.f2451e, k93Var22, 3072, 4);
                } else {
                    k93Var22.m6056W();
                }
                return dc9Var;
        }
    }

    public /* synthetic */ hm0(int i, byte b) {
        this.f12993i = b;
    }
}
