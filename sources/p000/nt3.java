package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nt3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f24339i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f24340j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f24341k;

    public /* synthetic */ nt3(Object obj, Object obj2, byte b) {
        this.f24339i = b;
        this.f24340j = obj;
        this.f24341k = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [nb5] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20, types: [nb5] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r2v10, types: [kf5] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [kf5] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v16 */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        String[] strArrNames;
        Object oq7Var;
        byte b = this.f24339i;
        xn2 xn2Var = xn2.f40641i;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f24341k;
        Object obj2 = this.f24340j;
        switch (b) {
            case 0:
                w73 w73Var = (w73) obj;
                if (!((pv3) obj2).f27924f) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 1:
                ((y73) obj2).mo37c(((C0668rz) obj).f31329b);
                return dc9Var;
            case 2:
                jv3 jv3Var = (jv3) obj2;
                y73 y73Var = (y73) obj;
                if (jv3Var != null) {
                    y73Var.mo37c(jv3Var);
                }
                return dc9Var;
            case 3:
                ((ef5) obj).setValue(((jv3) obj2).name());
                return dc9Var;
            case 4:
                ((ef5) obj2).setValue(Boolean.FALSE);
                ((gy5) obj).m4325i(0.0f);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                g48 g48Var = (g48) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ld0.m6739G((e44) obj, g48Var);
                int iMo3927f = g48Var.mo3927f();
                for (int i = 0; i < iMo3927f; i++) {
                    List listMo3930i = g48Var.mo3930i(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : listMo3930i) {
                        if (obj3 instanceof q54) {
                            arrayList.add(obj3);
                        }
                    }
                    q54 q54Var = (q54) xb1.m12030J0(arrayList);
                    if (q54Var != null && (strArrNames = q54Var.names()) != null) {
                        for (String str : strArrNames) {
                            String str2 = z14.m12812k(g48Var.mo536e(), k48.f17304d) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new u44(z14.m12823w(-1, "The suggested name '" + str + "' for " + str2 + ' ' + g48Var.mo3928g(i) + " is already one of the names for " + str2 + ' ' + g48Var.mo3928g(((Number) s05.m9516o(str, linkedHashMap)).intValue()) + " in " + g48Var, null, null, null));
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return !linkedHashMap.isEmpty() ? linkedHashMap : xn2Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                hd4 hd4Var = (hd4) obj2;
                ef5 ef5Var = (ef5) obj;
                if (hd4Var != null) {
                    ef5Var.setValue(hd4Var);
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ck7 ck7Var = (ck7) obj;
                C0288hp c0288hp = ((te4) obj2).f33828N;
                if ((((nb5) c0288hp.f13144g).f23504l & 8) != 0) {
                    for (nb5 nb5Var = (dq8) c0288hp.f13143f; nb5Var != null; nb5Var = nb5Var.f23505m) {
                        if ((nb5Var.f23503k & 8) != 0) {
                            ?? M11348K = nb5Var;
                            ?? kf5Var = 0;
                            while (M11348K != 0) {
                                if (M11348K instanceof f38) {
                                    f38 f38Var = (f38) M11348K;
                                    if (f38Var.mo3300S()) {
                                        c38 c38Var = new c38();
                                        ck7Var.f4584i = c38Var;
                                        c38Var.f3630l = true;
                                    }
                                    if (f38Var.mo3301U0()) {
                                        ((c38) ck7Var.f4584i).f3629k = true;
                                    }
                                    f38Var.mo519T0((o38) ck7Var.f4584i);
                                } else if ((M11348K.f23503k & 8) != 0 && (M11348K instanceof k32)) {
                                    nb5 nb5Var2 = ((k32) M11348K).f17225x;
                                    int i2 = 0;
                                    M11348K = M11348K;
                                    kf5Var = kf5Var;
                                    while (nb5Var2 != null) {
                                        if ((nb5Var2.f23503k & 8) != 0) {
                                            i2++;
                                            kf5Var = kf5Var;
                                            if (i2 == 1) {
                                                M11348K = nb5Var2;
                                            } else {
                                                if (kf5Var == 0) {
                                                    kf5Var = new kf5(0, new nb5[16]);
                                                }
                                                if (M11348K != 0) {
                                                    kf5Var.m6248b(M11348K);
                                                    M11348K = 0;
                                                }
                                                kf5Var.m6248b(nb5Var2);
                                            }
                                        }
                                        nb5Var2 = nb5Var2.f23506n;
                                        M11348K = M11348K;
                                        kf5Var = kf5Var;
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                M11348K = C0823w5.m11348K(kf5Var);
                            }
                        }
                    }
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                mg4 mg4Var = (mg4) obj;
                sf4 sf4Var = (sf4) ((q42) obj2).getValue();
                return new tf4(mg4Var, sf4Var, new C0950zl((s04) mg4Var.f22182d.f9358f.getValue(), sf4Var));
            case 9:
                l12 l12Var = (l12) obj;
                rw5 rw5Var = (rw5) ((q42) obj2).getValue();
                return new sw5(l12Var, rw5Var, new C0950zl((s04) ((ph4) l12Var.f6840d.f37711n).getValue(), rw5Var));
            case 10:
                return new cj4((lv7) obj2, xn2Var, (jv7) obj);
            case 11:
                ((y73) obj2).mo37c((C0656rn) obj);
                return dc9Var;
            case 12:
                ((y73) obj2).mo37c((C0656rn) obj);
                return dc9Var;
            case 13:
                ((y73) obj2).mo37c((hm4) obj);
                return dc9Var;
            case 14:
                ((y73) obj2).mo37c(((sk4) obj).f32496f);
                return dc9Var;
            case 15:
                ((y73) obj2).mo37c((vp1) obj);
                return dc9Var;
            case 16:
                y73 y73Var2 = (y73) obj;
                be4 be4Var = ((lm4) obj2).f20052a;
                if (be4Var != null && be4Var.mo639g()) {
                    y73Var2.mo37c(C0863x8.m11930E(be4Var).mo635N(be4Var, true));
                }
                return dc9Var;
            case 17:
                ((y73) obj2).mo37c((sm4) obj);
                return dc9Var;
            case 18:
                C0616ql c0616ql = (C0616ql) obj2;
                wd0 wd0Var = (wd0) obj;
                if (c0616ql != null) {
                    wd0Var.f38574f.m1002b(new C0007a6(wd0Var, c0616ql, null, (byte) 5));
                }
                return dc9Var;
            case 19:
                wd0 wd0Var2 = (wd0) obj2;
                wd0Var2.f38574f.m1002b(new C0007a6(wd0Var2, new v84(1, (sd9) obj, sd9.class, "openUri", "openUri(Ljava/lang/String;)V", 0, (byte) 6), null, (byte) 6));
                return dc9Var;
            case 20:
                rk6 rk6Var = (rk6) obj2;
                xi5 xi5Var = (xi5) obj;
                if (rk6Var.f30685b) {
                    xi5Var.m12194b(new dx4((byte) 1), new zo6(rk6Var.f30684a, null, null, null));
                } else {
                    xi5Var.m12195d();
                }
                return dc9Var;
            case 21:
                ((xi5) obj2).m12194b(new dx4((byte) 10), new rk6(((xl6) obj).f40556a, false));
                return dc9Var;
            case 22:
                ((xi5) obj2).m12194b(new dx4((byte) 2), new at3(((jv3) obj).name()));
                return dc9Var;
            case 23:
                ((uz4) obj2).m10841A((j39) obj);
                return dc9Var;
            case 24:
                xi5 xi5Var2 = (xi5) obj2;
                ((ef5) obj).setValue(Boolean.FALSE);
                xi5Var2.getClass();
                ii5 ii5Var = xi5Var2.f40371b;
                bi5 bi5VarM5113f = ii5Var.m5113f();
                if (bi5VarM5113f != null) {
                    int i3 = qi5.f28866m;
                    if (s85.m9673t(bi5VarM5113f.f2691j, fk7.m3566a(ru3.class)) || s85.m9673t(bi5VarM5113f.f2691j, fk7.m3566a(bv3.class))) {
                        try {
                            oq7Var = xi5Var2.m12193a(fk7.m3566a(gv3.class));
                        } catch (Throwable th) {
                            oq7Var = new oq7(th);
                        }
                        bi5 bi5Var = (bi5) (oq7Var instanceof oq7 ? null : oq7Var);
                        if (bi5Var != null) {
                            bi5VarM5113f = bi5Var;
                        }
                        ii5Var.m5121n(bi5VarM5113f.f2691j.f28868j.f29492a, true);
                    }
                    break;
                }
                return dc9Var;
            case 25:
                ((y73) obj2).mo37c((zy4) obj);
                return dc9Var;
            case 26:
                return Float.valueOf(((Number) ((y79) obj).f41490r.getValue()).floatValue() * ((Number) ((y79) obj2).f41490r.getValue()).floatValue());
            case 27:
                return Boolean.valueOf(((rv4) obj2) == rv4.f31191i || ((Number) ((jg8) obj).getValue()).floatValue() > 0.0f);
            case 28:
                x05 x05Var = (x05) obj;
                e42 e42Var = C0823w5.m11355R(x05Var).f33821G;
                x05Var.f39502A.m4727h();
                x05Var.f39503B.m4727h();
                return Integer.valueOf(e42Var.mo849H0(((pv0) obj2).f27905j));
            default:
                zo1 zo1Var = ((wh5) obj2).f38743b;
                f22 f22Var = p92.f26968a;
                e65.m2776G(zo1Var, sv4.f32931a.f10964n, null, new wr0((w73) obj, null, (byte) 2), 2);
                return dc9Var;
        }
    }
}
