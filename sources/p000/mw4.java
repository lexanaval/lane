package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mw4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22865i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f22866j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f22867k;

    public /* synthetic */ mw4(xi5 xi5Var, mn4 mn4Var) {
        this.f22865i = (byte) 11;
        this.f22867k = xi5Var;
        this.f22866j = mn4Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        String str;
        String strM5004m;
        qn4 qn4VarMo1185g;
        byte b = this.f22865i;
        boolean zM665w = false;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f22867k;
        Object obj3 = this.f22866j;
        switch (b) {
            case 0:
                aw3 aw3Var = (aw3) obj3;
                xi5 xi5Var = (xi5) obj2;
                String str2 = (String) obj;
                str2.getClass();
                if (!nl8.m7654p0(str2)) {
                    jv3 jv3Var = jv3.SOUNDCLOUD;
                    c46 c46Var = d46.Companion;
                    String string = nl8.m7639L0(str2).toString();
                    c46Var.getClass();
                    string.getClass();
                    zM665w = aw3Var.m665w(jv3Var, new d46(14, "likes", null, null, null, string));
                }
                if (zM665w && (str = ((pv3) aw3Var.f1756l.f32186i.getValue()).f27919a) != null) {
                    xi5Var.m12194b(new dx4((byte) 16), new bv3(str));
                }
                return dc9Var;
            case 1:
                uz4 uz4Var = (uz4) obj3;
                String str3 = (String) obj;
                str3.getClass();
                lh4 lh4Var = new lh4((ef5) obj2, (byte) 25);
                id0 id0Var = uz4Var.f36311c;
                if (!nl8.m7654p0(str3) && (strM5004m = id0Var.m5004m()) != null) {
                    long jM5005n = id0Var.m5005n();
                    uz4Var.m10843t();
                    if (!uz4Var.m10842B(str3, null)) {
                        uz4Var.f36321m = e65.m2776G(r00.m9066R(uz4Var), null, null, new qz4(uz4Var, str3, lh4Var, uz4Var.f36322n, strM5004m, jM5005n, uz4Var.f36312d.m6665w(), (nn1) null), 3);
                    }
                }
                return dc9Var;
            case 2:
                ((x92) obj).getClass();
                return new f90((bi5) obj3, (ef5) obj2, (byte) 10);
            case 3:
                String str4 = (String) obj;
                str4.getClass();
                ((aw3) obj3).m663u((Integer) ((ef5) obj2).getValue(), str4);
                return dc9Var;
            case 4:
                hd4 hd4Var = (hd4) obj;
                hd4Var.getClass();
                e65.m2776G((zo1) obj3, null, null, new tw3((id4) obj2, hd4Var, null, (byte) 14), 3);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                t07 t07Var = (t07) obj3;
                id4 id4Var = (id4) obj2;
                String str5 = (String) obj;
                str5.getClass();
                if (t07Var != null) {
                    id4Var.m5024a(new hd4(t07Var, str5, (String) null, (d65) null, 28));
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                x04 x04Var = (x04) obj;
                ((hy5) obj2).m4728i((int) (x04Var.f39501a & 4294967295L));
                ((y73) obj3).mo37c(Integer.valueOf((int) (x04Var.f39501a & 4294967295L)));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                q91 q91Var = (q91) obj;
                q91Var.getClass();
                q91Var.m8686a("key", ((a74) obj3).mo24e());
                q91Var.m8686a("value", ((a74) obj2).mo24e());
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((pd5) obj3).f27155k.add(new md5(obj, (u71) obj2));
                return dc9Var;
            case 9:
                qi5 qi5Var = (qi5) obj3;
                ii5 ii5Var = ((xi5) obj2).f40371b;
                fj5 fj5Var = (fj5) obj;
                fj5Var.getClass();
                op3 op3Var = fj5Var.f9508a;
                op3Var.f26039i = 0;
                op3Var.f26040j = 0;
                if (qi5Var instanceof ti5) {
                    int i = qi5.f28866m;
                    for (qi5 qi5Var2 : s85.m9669p(qi5Var)) {
                        qi5 qi5VarM5114g = ii5Var.m5114g();
                        if (z14.m12812k(qi5Var2, qi5VarM5114g != null ? qi5VarM5114g.f28869k : null)) {
                        }
                    }
                    int i2 = ti5.f33995o;
                    fj5Var.m3545a(f95.m3340h(ii5Var.m5115h()).f28868j.f29492a);
                    fj5Var.f9512e = false;
                    fj5Var.f9513f = true;
                }
                return dc9Var;
            case 10:
                return new f90((jg8) obj3, (zh1) obj2, (byte) 11);
            case 11:
                xi5 xi5Var2 = (xi5) obj2;
                mn4 mn4Var = (mn4) obj3;
                xi5Var2.getClass();
                mn4Var.getClass();
                ii5 ii5Var2 = xi5Var2.f40371b;
                vs3 vs3Var = ii5Var2.f14654s;
                if (!mn4Var.equals(ii5Var2.f14650o)) {
                    mn4 mn4Var2 = ii5Var2.f14650o;
                    if (mn4Var2 != null && (qn4VarMo1185g = mn4Var2.mo1185g()) != null) {
                        qn4VarMo1185g.m8805f(vs3Var);
                    }
                    ii5Var2.f14650o = mn4Var;
                    mn4Var.mo1185g().m8800a(vs3Var);
                }
                return new C0730tn((byte) 2);
            case 12:
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                cq2 cq2Var = lp5.f20180l;
                mi4Var.m7191T(cq2Var.mo34a(), new ov3(new wl5((byte) 19), cq2Var, (byte) 12), new pm4(cq2Var, (byte) 1), new bh1(802480018, true, new am0(cq2Var, (iq5) obj3, (y73) obj2, (byte) 5)));
                return dc9Var;
            case 13:
                ku7 ku7Var = (ku7) obj;
                ku7Var.getClass();
                ((kq5) obj3).f18481b.m3115c0(ku7Var, (lq5) obj2);
                return dc9Var;
            case 14:
                xq5 xq5Var = (xq5) obj3;
                l36 l36Var = (l36) obj2;
                k36 k36Var = (k36) obj;
                boolean z = xq5Var.f40778y;
                float f = xq5Var.f40776w;
                if (z) {
                    k36.m5998j(k36Var, l36Var, k36Var.mo849H0(f), k36Var.mo849H0(xq5Var.f40777x));
                } else {
                    k36Var.m6007f(l36Var, k36Var.mo849H0(f), k36Var.mo849H0(xq5Var.f40777x), 0.0f);
                }
                return dc9Var;
            case 15:
                ar5 ar5Var = (ar5) obj3;
                l36 l36Var2 = (l36) obj2;
                k36 k36Var2 = (k36) obj;
                long j = ((p04) ar5Var.f1535w.mo37c(k36Var2)).f26552a;
                int i3 = (int) (j >> 32);
                int i4 = (int) (j & 4294967295L);
                if (ar5Var.f1536x) {
                    k36.m5999k(k36Var2, l36Var2, i3, i4, null, 12);
                } else {
                    k36.m6001n(k36Var2, l36Var2, i3, i4, null, 12);
                }
                return dc9Var;
            case 16:
                yd7 yd7Var = (yd7) obj3;
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                md2.m7146Y(md2Var, bc1.m1005c(0.65f, jo7.m5801h(4279374354L)), 0L, 0L, 0.0f, null, null, 126);
                md2.m7144Q0(md2Var, yd7Var, 0L, 0L, 0.0f, null, null, 0, 126);
                md2.m7144Q0(md2Var, (oo4) obj2, 0L, 0L, 0.0f, null, null, 0, 126);
                return dc9Var;
            case 17:
                zo1 zo1Var = (zo1) obj3;
                d01 d01Var = (d01) obj2;
                uz2 uz2Var = (uz2) obj;
                uz2Var.getClass();
                if (uz2Var.m10836b()) {
                    e65.m2776G(zo1Var, null, null, new uc0(d01Var, null, (byte) 7), 3);
                }
                return dc9Var;
            case 18:
                by3 by3Var = (by3) obj3;
                ef5 ef5Var = (ef5) obj2;
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m559B(((Number) ef5Var.getValue()).floatValue() > 0.0f ? ((Number) ef5Var.getValue()).floatValue() * ((Number) by3Var.f3435k.getValue()).floatValue() : 0.0f);
                return dc9Var;
            case 19:
                fw5 fw5Var = (fw5) obj3;
                l36 l36Var3 = (l36) obj2;
                k36 k36Var3 = (k36) obj;
                boolean z2 = fw5Var.f10157A;
                float f2 = fw5Var.f10158w;
                if (z2) {
                    k36.m5998j(k36Var3, l36Var3, k36Var3.mo849H0(f2), k36Var3.mo849H0(fw5Var.f10159x));
                } else {
                    k36Var3.m6007f(l36Var3, k36Var3.mo849H0(f2), k36Var3.mo849H0(fw5Var.f10159x), 0.0f);
                }
                return dc9Var;
            case 20:
                ((m83) obj3).mo5o(Integer.valueOf(((rv6) obj).f31200a), Integer.valueOf(((j05) obj2).m5409o().f34774b));
                return dc9Var;
            case 21:
                k36 k36Var4 = (k36) obj;
                C0764uk c0764uk = new C0764uk((ArrayList) obj2, (byte) 2);
                k36Var4.f17233i = true;
                c0764uk.mo37c(k36Var4);
                k36Var4.f17233i = false;
                ((ef5) obj3).getValue();
                return dc9Var;
            case 22:
                ku7 ku7Var2 = (ku7) obj;
                ku7Var2.getClass();
                ((l26) obj3).f19003b.m3115c0(ku7Var2, (s26) obj2);
                return dc9Var;
            case 23:
                uj7 uj7Var = (uj7) obj3;
                dd3 dd3Var = (dd3) obj2;
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                oa1 oa1VarMo194y0 = md2Var2.mo194y0();
                long jM7889E = oa1VarMo194y0.m7889E();
                oa1VarMo194y0.m7923v().mo9341i();
                try {
                    ct7 ct7Var = (ct7) oa1VarMo194y0.f25076j;
                    float f3 = uj7Var.f35801c;
                    float f4 = uj7Var.f35800b;
                    float f5 = uj7Var.f35799a;
                    ct7Var.m2128u(0L, 24.0f / (f3 - f5), 3.0f / (uj7Var.f35802d - f4));
                    ct7Var.m2131x(-f5, -f4);
                    b04.m781s(md2Var2, dd3Var);
                    return dc9Var;
                } finally {
                    ov6.m8194v(oa1VarMo194y0, jM7889E);
                }
            case 24:
                u56 u56Var = (u56) obj3;
                s56 s56Var = (s56) obj2;
                dj9 dj9Var = (dj9) obj;
                dj9Var.getClass();
                if (u56Var.f35137e == s56Var && z14.m12812k(s56Var.f31618a, u56Var.f35133a.m10105h()) && !nl8.m7654p0(dj9Var.f6261a)) {
                    String str6 = dj9Var.f6261a;
                    String str7 = s56Var.f31618a;
                    String str8 = s56Var.f31619b;
                    ra6 ra6Var = s56Var.f31621d;
                    C0563p5 c0563p5 = s56Var.f31622e;
                    String str9 = s56Var.f31623f;
                    str8.getClass();
                    ra6Var.getClass();
                    u56Var.f35137e = new s56(str7, str8, str6, ra6Var, c0563p5, str9);
                    q56 q56Var = u56Var.f35138f;
                    if (q56Var != null) {
                        long jLongValue = ((Number) u56Var.f35135c.mo240b()).longValue();
                        Long l = dj9Var.f6262b;
                        if ((l != null ? l.longValue() : ((Number) u56Var.f35134b.mo240b()).longValue()) - q56Var.f28387f > 300000) {
                            zM665w = u56Var.f35139g != null;
                            u56Var.f35138f = null;
                            u56Var.f35139g = null;
                            if (zM665w) {
                                u56Var.m10629l(jLongValue);
                            }
                        } else {
                            u56Var.m10618a(jLongValue);
                            u56Var.f35138f = q56.m8659a(q56Var, 0L, 0L, dj9Var.f6261a, 3583);
                            u56Var.m10625h(jLongValue);
                        }
                    }
                }
                return dc9Var;
            case 25:
                l86 l86Var = (l86) obj3;
                String str10 = (String) obj;
                str10.getClass();
                g66 g66Var = l86Var.f19321K0;
                Object obj4 = ((ck7) obj2).f4584i;
                if (obj4 == null) {
                    z14.m12800N("chain");
                    throw null;
                }
                if (g66Var == ((g66) obj4) && !l86Var.f19337S0) {
                    l86Var.f19313G0 = str10;
                }
                return dc9Var;
            case 26:
                ku7 ku7Var3 = (ku7) obj;
                ku7Var3.getClass();
                ((z96) obj3).f43048b.m3115c0(ku7Var3, (aa6) obj2);
                return dc9Var;
            case 27:
                ve4 ve4Var = (ve4) obj;
                ve4Var.getClass();
                ve4Var.m11009a();
                md2.m7144Q0(ve4Var, (oo4) obj3, 0L, 0L, ((Number) ((w73) obj2).mo240b()).floatValue(), null, null, 8, 54);
                return dc9Var;
            case 28:
                Long l2 = ((ue6) obj3).f35563b;
                l2.longValue();
                ((y73) obj2).mo37c(l2);
                return dc9Var;
            default:
                y73 y73Var = (y73) obj2;
                String str11 = (String) obj;
                str11.getClass();
                int iIndexOf = ((sa6) ((l86) obj3).f19399y.f32186i.getValue()).f32020n.indexOf(str11);
                if (iIndexOf >= 0) {
                    y73Var.mo37c(Integer.valueOf(iIndexOf));
                }
                return dc9Var;
        }
    }

    public /* synthetic */ mw4(Object obj, Object obj2, byte b) {
        this.f22865i = b;
        this.f22866j = obj;
        this.f22867k = obj2;
    }
}
