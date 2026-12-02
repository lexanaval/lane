package p000;

import java.util.List;

/* JADX INFO: renamed from: jc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0347jc implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15994i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f15995j;

    public /* synthetic */ C0347jc(ef5 ef5Var, byte b) {
        this.f15994i = b;
        this.f15995j = ef5Var;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ed  */
    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        float fMin;
        String strM2880a;
        byte b = this.f15994i;
        byte b2 = 29;
        lb5 lb5Var = lb5.f19503i;
        C0769up c0769up = ti1.f33974a;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f15995j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    boolean zM6070f = k93Var.m6070f(ef5Var);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new C0126da(ef5Var, (byte) 6);
                        k93Var.m6083l0(objM6051Q);
                    }
                    o99.m7873s((w73) objM6051Q, null, false, null, null, null, ni0.f23851l, k93Var, 805306368, 510);
                }
                break;
            case 1:
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    boolean zM6070f2 = k93Var2.m6070f(ef5Var);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (zM6070f2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0126da(ef5Var, (byte) 8);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    o99.m7873s((w73) objM6051Q2, null, false, null, null, null, ni0.f23850k, k93Var2, 805306368, 510);
                }
                break;
            case 2:
                k93 k93Var3 = (k93) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    k93Var3.m6056W();
                } else {
                    Object objM6051Q3 = k93Var3.m6051Q();
                    if (objM6051Q3 == c0769up) {
                        objM6051Q3 = new C0856x1(b2);
                        k93Var3.m6083l0(objM6051Q3);
                    }
                    b04.m766d(e38.m2744b(lb5Var, false, (y73) objM6051Q3), (m83) ef5Var.getValue(), k93Var3, 0);
                }
                break;
            case 3:
                t04 t04Var = (t04) obj;
                t04 t04Var2 = (t04) obj2;
                float f = e95.f7360a;
                int i = t04Var2.f33180a;
                int i2 = t04Var2.f33183d;
                int i3 = t04Var2.f33182c;
                int i4 = t04Var2.f33181b;
                int i5 = t04Var.f33182c;
                int i6 = t04Var.f33181b;
                int i7 = t04Var.f33183d;
                int i8 = t04Var.f33180a;
                float fMin2 = 1.0f;
                if (i >= i5) {
                    fMin = 0.0f;
                } else if (i3 <= i8) {
                    fMin = 1.0f;
                } else if (t04Var2.m9992d() == 0) {
                    fMin = 0.0f;
                } else {
                    fMin = (((Math.min(t04Var.f33182c, i3) + Math.max(i8, i)) / 2) - i) / t04Var2.m9992d();
                }
                if (i4 >= i7) {
                    fMin2 = 0.0f;
                } else if (i2 > i6) {
                    if (t04Var2.m9990b() == 0) {
                        fMin2 = 0.0f;
                    } else {
                        fMin2 = (((Math.min(i7, i2) + Math.max(i6, i4)) / 2) - i4) / t04Var2.m9990b();
                    }
                }
                ef5Var.setValue(new j79(yy4.m12756i(fMin, fMin2)));
                break;
            case 4:
                k93 k93Var4 = (k93) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    k93Var4.m6056W();
                } else {
                    if (((Boolean) ef5Var.getValue()).booleanValue()) {
                        k93Var4.m6065c0(-204709362);
                        strM2880a = ec4.m2880a((dl8) tj8.f34159s.getValue(), new Object[0], k93Var4);
                        k93Var4.m6090p(false);
                    } else {
                        k93Var4.m6065c0(-204706643);
                        strM2880a = ec4.m2880a((dl8) tj8.f34157r.getValue(), new Object[0], k93Var4);
                        k93Var4.m6090p(false);
                    }
                    pw8.m8565b(strM2880a, null, bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var4), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var4, 384, 0, 262010);
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                k93 k93Var5 = (k93) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!k93Var5.m6053T(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    k93Var5.m6056W();
                } else {
                    Object objM6051Q4 = k93Var5.m6051Q();
                    if (objM6051Q4 == c0769up) {
                        objM6051Q4 = new lh4(ef5Var, b2);
                        k93Var5.m6083l0(objM6051Q4);
                    }
                    o99.m7873s((w73) objM6051Q4, null, false, null, null, null, ds7.f6621c, k93Var5, 805306374, 510);
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                k93 k93Var6 = (k93) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!k93Var6.m6053T(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    k93Var6.m6056W();
                } else {
                    Object objM6051Q5 = k93Var6.m6051Q();
                    if (objM6051Q5 == c0769up) {
                        objM6051Q5 = new yx4((byte) 9);
                        k93Var6.m6083l0(objM6051Q5);
                    }
                    ob5 ob5VarM2744b = e38.m2744b(lb5Var, false, (y73) objM6051Q5);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var6.f17470T);
                    n16 n16VarM6082l = k93Var6.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var6, ob5VarM2744b);
                    ni1.f23866d.getClass();
                    k93Var6.m6071f0();
                    if (k93Var6.f17469S) {
                        k93Var6.m6080k(te4.f33812a0);
                    } else {
                        k93Var6.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var6, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var6, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var6, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var6);
                    tt4.m10372G(fv7.f10073D, k93Var6, ob5VarM11941P);
                    ml1.m7231s(0, (m83) ef5Var.getValue(), k93Var6, true);
                }
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                k93 k93Var7 = (k93) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (!k93Var7.m6053T(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    k93Var7.m6056W();
                } else {
                    boolean zM6070f3 = k93Var7.m6070f(ef5Var);
                    Object objM6051Q6 = k93Var7.m6051Q();
                    if (zM6070f3 || objM6051Q6 == c0769up) {
                        objM6051Q6 = new lx4(ef5Var, (byte) 25);
                        k93Var7.m6083l0(objM6051Q6);
                    }
                    o99.m7873s((w73) objM6051Q6, null, false, null, null, null, kg3.f17836m, k93Var7, 805306368, 510);
                }
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                k93 k93Var8 = (k93) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (!k93Var8.m6053T(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    k93Var8.m6056W();
                } else {
                    String strM2880a2 = ((rq6) ef5Var.getValue()).f31013f;
                    if (strM2880a2 == null) {
                        k93Var8.m6065c0(48780411);
                        strM2880a2 = ec4.m2880a((dl8) tk8.f34245L0.getValue(), new Object[]{Integer.valueOf(((rq6) ef5Var.getValue()).f31009b.size())}, k93Var8);
                    } else {
                        k93Var8.m6065c0(48779822);
                    }
                    k93Var8.m6090p(false);
                    pw8.m8565b(strM2880a2, null, hq6.f13222b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var8, 384, 0, 262138);
                }
                break;
            case 9:
                k93 k93Var9 = (k93) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (!k93Var9.m6053T(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    k93Var9.m6056W();
                } else {
                    boolean zM6070f4 = k93Var9.m6070f(ef5Var);
                    Object objM6051Q7 = k93Var9.m6051Q();
                    if (zM6070f4 || objM6051Q7 == c0769up) {
                        objM6051Q7 = new pp6(ef5Var, (byte) 3);
                        k93Var9.m6083l0(objM6051Q7);
                    }
                    o99.m7873s((w73) objM6051Q7, null, false, null, null, null, kg3.f17838o, k93Var9, 805306368, 510);
                }
                break;
            default:
                nt6 nt6Var = (nt6) obj;
                nt6Var.getClass();
                nt6Var.m7707a();
                List list = x57.f39772d;
                ef5Var.setValue(new nq5(nq5.m7695g(((nq5) ef5Var.getValue()).f24231a, ((nq5) obj2).f24231a)));
                break;
        }
        return dc9Var;
    }
}
