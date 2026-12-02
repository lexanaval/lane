package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class on8 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25959i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f25960j;

    public /* synthetic */ on8(Object obj, byte b) {
        this.f25959i = b;
        this.f25960j = obj;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        String strM2880a;
        String strM2880a2;
        byte b = this.f25959i;
        lb5 lb5Var = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = true;
        Object obj4 = this.f25960j;
        switch (b) {
            case 0:
                qz6 qz6Var = (qz6) obj4;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    lb5 lb5Var2 = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7964h(lb5Var2, 20.0f));
                    rn8.m9362c(0, 1, k93Var, null);
                    ob5 ob5VarM8180h = ov6.m8180h(lb5Var2, 24.0f, k93Var, lb5Var2, 1.0f);
                    cu7 cu7VarM628a = au7.m628a(r00.f29645f, fv7.f10114s, k93Var, 6);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM8180h);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    pw8.m8565b(ec4.m2880a((dl8) ok8.f25813x.getValue(), new Object[0], k93Var), null, kn8.f18324a, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24576, 0, 261994);
                    if (qz6Var == qz6.f29608k) {
                        k93Var.m6065c0(692102224);
                        strM2880a = ec4.m2880a((dl8) xj8.f40496y0.getValue(), new Object[0], k93Var);
                    } else {
                        k93Var.m6065c0(692103822);
                        strM2880a = ec4.m2880a((dl8) xj8.f40498z0.getValue(), new Object[0], k93Var);
                    }
                    k93Var.m6090p(false);
                    pw8.m8565b(strM2880a, ni0.m7533T(lb5Var2, 12.0f, 0.0f, 0.0f, 0.0f, 14), bc1.f2451e, qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597872, 0, 261928);
                    k93Var.m6090p(true);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 1:
                sn8 sn8Var = (sn8) obj4;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    pw8.m8565b(ec4.m2880a((dl8) bk8.f2892u0.getValue(), new Object[0], k93Var2), null, kn8.f18324a, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var2, 24576, 48, 259946);
                    String str = sn8Var.f32620o;
                    if (str == null) {
                        k93Var2.m6065c0(-382872898);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(-382872897);
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 12.0f));
                        rn8.m9363d(0, 2, null, k93Var2, str);
                        k93Var2.m6090p(false);
                    }
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 2:
                ot8 ot8Var = (ot8) obj4;
                int iIntValue3 = ((Integer) obj).intValue();
                int iIntValue4 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                p79 p79Var = ot8Var.f26240y;
                vs8 vs8VarM11142b = zBooleanValue ? p79Var.f26926a.m11142b() : p79Var.m8327d();
                long j = vs8VarM11142b.f37528l;
                if (!ot8Var.f26221C || Math.min(iIntValue3, iIntValue4) < 0 || Math.max(iIntValue3, iIntValue4) > vs8VarM11142b.f37527k.length()) {
                    z = false;
                } else {
                    int i = dx8.f6869c;
                    if (iIntValue3 != ((int) (j >> 32)) || iIntValue4 != ((int) (j & 4294967295L))) {
                        long jM8900c = qr4.m8900c(iIntValue3, iIntValue4);
                        if (zBooleanValue || iIntValue3 == iIntValue4) {
                            ot8Var.f26219A.m8559x(px8.f28111i);
                        } else {
                            ot8Var.f26219A.m8559x(px8.f28113k);
                        }
                        p79 p79Var2 = ot8Var.f26240y;
                        if (zBooleanValue) {
                            p79Var2.m8332k(jM8900c);
                        } else {
                            p79Var2.m8331j(jM8900c);
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 3:
                yu8 yu8Var = (yu8) obj4;
                ob5 ob5Var = (ob5) obj;
                k93 k93Var3 = (k93) obj2;
                ((Integer) obj3).getClass();
                k93Var3.m6065c0(1980580247);
                e42 e42Var = (e42) k93Var3.m6078j(oj1.f25525h);
                Object objM6051Q = k93Var3.m6051Q();
                C0769up c0769up = ti1.f33974a;
                if (objM6051Q == c0769up) {
                    objM6051Q = i15.m4847q(new x04(0L));
                    k93Var3.m6083l0(objM6051Q);
                }
                ef5 ef5Var = (ef5) objM6051Q;
                boolean zM6074h = k93Var3.m6074h(yu8Var);
                Object objM6051Q2 = k93Var3.m6051Q();
                if (zM6074h || objM6051Q2 == c0769up) {
                    objM6051Q2 = new my6(yu8Var, ef5Var, (byte) 25);
                    k93Var3.m6083l0(objM6051Q2);
                }
                w73 w73Var = (w73) objM6051Q2;
                boolean zM6070f = k93Var3.m6070f(e42Var);
                Object objM6051Q3 = k93Var3.m6051Q();
                if (zM6070f || objM6051Q3 == c0769up) {
                    objM6051Q3 = new up6(e42Var, ef5Var, (byte) 1);
                    k93Var3.m6083l0(objM6051Q3);
                }
                ob5 ob5VarM11976w = C0863x8.m11976w(ob5Var, new t87(w73Var, (y73) objM6051Q3, (byte) 4));
                k93Var3.m6090p(false);
                return ob5VarM11976w;
            case 4:
                d39 d39Var = (d39) obj4;
                k93 k93Var4 = (k93) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (k93Var4.m6053T(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    pr3 pr3VarM8125e = fy5.f10233r;
                    if (pr3VarM8125e == null) {
                        or3 or3Var = new or3("Outlined.Image", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i2 = hi9.f12865a;
                        te8 te8Var = new te8(bc1.f2448b);
                        vk1 vk1Var = new vk1((byte) 14);
                        vk1Var.m11052F(19.0f, 5.0f);
                        vk1Var.m11061O(14.0f);
                        vk1Var.m11049C(5.0f, 19.0f);
                        vk1Var.m11049C(5.0f, 5.0f);
                        vk1Var.m11048B(14.0f);
                        vk1Var.m11053G(0.0f, -2.0f);
                        vk1Var.m11049C(5.0f, 3.0f);
                        vk1Var.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        vk1Var.m11061O(14.0f);
                        vk1Var.m11066y(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        vk1Var.m11048B(14.0f);
                        vk1Var.m11066y(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        vk1Var.m11049C(21.0f, 5.0f);
                        vk1Var.m11066y(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(14.14f, 11.86f);
                        vk1Var.m11050D(-3.0f, 3.87f);
                        vk1Var.m11049C(9.0f, 13.14f);
                        vk1Var.m11049C(6.0f, 17.0f);
                        vk1Var.m11048B(12.0f);
                        vk1Var.m11050D(-3.86f, -5.14f);
                        vk1Var.m11064w();
                        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                        pr3VarM8125e = or3Var.m8125e();
                        fy5.f10233r = pr3VarM8125e;
                    }
                    lq3.m6935a(pr3VarM8125e, ec4.m2880a((dl8) cj8.f4414B0.getValue(), new Object[0], k93Var4), ob8.m7970n(lb5Var, 22.0f), d39Var.f5440D ? p19.f26649a : jo7.m5801h(4283124555L), k93Var4, 384, 0);
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                List list = (List) obj4;
                k93 k93Var5 = (k93) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((vf4) obj).getClass();
                if (k93Var5.m6053T(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    if (list.isEmpty()) {
                        k93Var5.m6065c0(-1235424136);
                        strM2880a2 = ec4.m2880a((dl8) gk8.f11425u0.getValue(), new Object[0], k93Var5);
                    } else {
                        k93Var5.m6065c0(-1235422517);
                        strM2880a2 = ec4.m2880a((dl8) gk8.f11421s0.getValue(), new Object[0], k93Var5);
                    }
                    k93Var5.m6090p(false);
                    le9.m6789d(strM2880a2, ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 0.0f, 24.0f, 1), le9.f19654b, k93Var5, 432, 0);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
            default:
                kp9 kp9Var = (kp9) obj4;
                k93 k93Var6 = (k93) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var6.m6053T(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    jp9.m5828d(kp9Var.f18444e ? Long.valueOf(kp9Var.f18442c) : null, k93Var6, 0);
                } else {
                    k93Var6.m6056W();
                }
                return dc9Var;
        }
    }
}
