package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q57 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28394i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f28395j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f28396k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f28397l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f28398m;

    public /* synthetic */ q57(Object obj, tx9 tx9Var, String str, String str2, String str3, byte b) {
        this.f28394i = b;
        this.f28395j = obj;
        this.f28396k = str;
        this.f28397l = str2;
        this.f28398m = str3;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0363  */
    /* JADX WARN: Code duplicated, block: B:80:0x030a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0343  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws Throwable {
        xf8 xf8Var;
        long j;
        long j2;
        r99 r99VarM3568c;
        r99 r99VarM3568c2;
        byte b = this.f28394i;
        lo5 lo5Var = lo5.f20136a;
        byte b2 = 2;
        dc9 dc9Var = dc9.f5870a;
        boolean z = true;
        Object obj2 = this.f28398m;
        Object obj3 = this.f28397l;
        Object obj4 = this.f28396k;
        Object obj5 = this.f28395j;
        switch (b) {
            case 0:
                List list = (List) obj5;
                z57 z57Var = (z57) obj3;
                n57 n57Var = (n57) obj2;
                String str = (String) obj4;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                mi4.m7188S(mi4Var, "title", new bh1(1587526334, true, new p57(z57Var, z ? 1 : 0)), 2);
                mi4.m7188S(mi4Var, "description", new bh1(-189214283, true, new p57(z57Var, b2)), 2);
                mi4.m7188S(mi4Var, "search", new bh1(597136374, true, new C0821w3(z57Var, n57Var, (byte) 26)), 2);
                byte b3 = 22;
                byte b4 = 27;
                mi4Var.m7191T(list.size(), new ov3(new yy6(b3), list, (byte) 28), new C0791va(list, (byte) 27), new bh1(802480018, true, new am0(list, n57Var, z57Var, (byte) 7)));
                boolean z2 = z57Var.f42943m;
                String str2 = z57Var.f42945o;
                if (z2) {
                    mi4.m7188S(mi4Var, "loading", zl5.f43550k, 2);
                }
                if (str2 != null) {
                    mi4.m7188S(mi4Var, "error", new bh1(1844802974, true, new C0821w3(str2, n57Var, b4)), 2);
                }
                if (!z2 && str2 == null && list.isEmpty()) {
                    mi4.m7188S(mi4Var, "empty", new bh1(1824573712, true, new C0793vc(str, (byte) 19)), 2);
                }
                if (z57Var.f42944n && !z2) {
                    mi4.m7188S(mi4Var, "load-more", new bh1(-1684042927, true, new C0867xc(n57Var, b3)), 2);
                }
                return dc9Var;
            case 1:
                List list2 = (List) obj5;
                String str3 = (String) obj4;
                yi4 yi4Var = (yi4) obj3;
                ef5 ef5Var = (ef5) obj2;
                mi4 mi4Var2 = (mi4) obj;
                mi4Var2.getClass();
                mi4.m7188S(mi4Var2, "all", new bh1(352281221, true, new e47(str3, yi4Var, ef5Var, b2)), 2);
                mi4Var2.m7191T(list2.size(), new m67(new h67((byte) 1), list2, (byte) 0), new C0791va(list2, (byte) 29), new bh1(802480018, true, new go0(list2, str3, yi4Var, ef5Var, (byte) 5)));
                return dc9Var;
            case 2:
                ca7 ca7Var = (ca7) obj5;
                String str4 = (String) obj4;
                ef5 ef5Var2 = (ef5) obj3;
                ef5 ef5Var3 = (ef5) obj2;
                sn4 sn4Var = (sn4) obj;
                sn4Var.getClass();
                ef5Var2.setValue(Boolean.TRUE);
                ca7Var.m1650t(true);
                Object value = ca7Var.f3986f.getValue();
                r97 r97Var = value instanceof r97 ? (r97) value : null;
                if (r97Var != null) {
                    m77 m77Var = r97Var.f30182a;
                    if (!(str4 == null ? m77Var.f20981j : z14.m12812k(m77Var.f20972a, str4))) {
                        u67 u67Var = ca7Var.f3988h;
                        u67Var.f35200i = (t07) u67Var.f35193b.f32186i.getValue();
                        u67Var.f35201j = false;
                        u67Var.m10631b();
                    }
                } else {
                    u67 u67Var2 = ca7Var.f3988h;
                    u67Var2.f35200i = (t07) u67Var2.f35193b.f32186i.getValue();
                    u67Var2.f35201j = false;
                    u67Var2.m10631b();
                }
                qw3 qw3Var = ca7Var.f3985e;
                Object value2 = qw3Var.f29441b.getValue();
                r97 r97Var2 = value2 instanceof r97 ? (r97) value2 : null;
                if (r97Var2 != null) {
                    m77 m77Var2 = r97Var2.f30182a;
                    if (str4 == null ? m77Var2.f20981j : z14.m12812k(m77Var2.f20972a, str4)) {
                        qw3Var.m8987p();
                    } else if (r97Var2 == null || !z14.m12812k((String) qw3Var.f29460u, str4) || (((xf8Var = qw3Var.f29447h) == null || !xf8Var.mo892g()) && (((r97) qw3Var.f29462w) == null || !qw3Var.f29442c))) {
                        qw3Var.m8982k(str4);
                    }
                } else if (r97Var2 == null) {
                    qw3Var.m8982k(str4);
                } else {
                    qw3Var.m8982k(str4);
                }
                return new c53(sn4Var, ca7Var, ef5Var2, ef5Var3, (byte) 1);
            case 3:
                vw3 vw3Var = (vw3) obj5;
                it7 it7Var = (it7) obj3;
                ad7 ad7Var = (ad7) obj2;
                t62 t62Var = (t62) obj4;
                sn4 sn4Var2 = (sn4) obj;
                sn4Var2.getClass();
                qw3 qw3Var2 = vw3Var.f37702b;
                if (!qw3Var2.f29443d) {
                    qw3Var2.m8992u();
                    if (!qw3Var2.f29442c) {
                        qw3Var2.f29442c = true;
                    }
                }
                it7Var.m5275t(true);
                ad7Var.m253e(true);
                return new qq4(sn4Var2, vw3Var, it7Var, ad7Var, t62Var, (byte) 1);
            case 4:
                sw8 sw8Var = (sw8) obj5;
                sw8 sw8Var2 = (sw8) obj3;
                C0951zm c0951zm = (C0951zm) obj2;
                C0951zm c0951zm2 = (C0951zm) obj4;
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * 0.5f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) * 0.5f)) & 4294967295L);
                oa1 oa1VarMo194y0 = md2Var.mo194y0();
                long jM7889E = oa1VarMo194y0.m7889E();
                oa1VarMo194y0.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y0.f25076j).m2127t(-13.0f, jFloatToRawIntBits);
                    rq4.m9394l(md2Var, sw8Var, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * 0.15f)) << 32) | (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L))) * 0.74f)) & 4294967295L), 0.0f, 250);
                    j = jM7889E;
                    try {
                        rq4.m9394l(md2Var, sw8Var2, 0L, (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32))) * 0.18f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) * 0.16f)) & 4294967295L), 0.0f, 250);
                        oa1VarMo194y0.m7923v().mo9349q();
                        oa1VarMo194y0.m7907Y(j);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L));
                        oa1 oa1VarMo194y1 = md2Var.mo194y0();
                        long jM7889E2 = oa1VarMo194y1.m7889E();
                        oa1VarMo194y1.m7923v().mo9341i();
                        try {
                            ((ct7) oa1VarMo194y1.f25076j).m2128u(0L, fIntBitsToFloat, fIntBitsToFloat2);
                            j2 = jM7889E2;
                            try {
                                md2.m7147Z0(md2Var, c0951zm, bc1.m1005c(0.3f, jo7.m5801h(4287583580L)), 0.0f, null, 60);
                                md2.m7147Z0(md2Var, c0951zm2, v68.f36671a, 0.0f, null, 60);
                                for (int i = 0; i < 8; i++) {
                                    float f = i * 0.026f;
                                    C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                                    c0951zmM1818a.m13056h(0.72f + f, 1.08f);
                                    c0951zmM1818a.m13053e(f + 0.73f, 0.78f, f + 0.8f, 0.87f, f + 0.82f, 0.64f);
                                    c0951zmM1818a.m13053e(f + 0.85f, 0.34f, f + 0.95f, 0.51f, f + 1.08f, 0.49f);
                                    md2.m7147Z0(md2Var, c0951zmM1818a, bc1.m1005c(0.22f, v68.f36671a), 0.0f, new vl8(0.0015f, 0.0f, 0, 0, null, 30), 52);
                                }
                                ov6.m8194v(oa1VarMo194y1, j2);
                                return dc9Var;
                            } catch (Throwable th) {
                                th = th;
                                ov6.m8194v(oa1VarMo194y1, j2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j2 = jM7889E2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        ov6.m8194v(oa1VarMo194y0, j);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    j = jM7889E;
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                vv0 vv0Var = (vv0) obj3;
                pv8 pv8Var = (pv8) obj2;
                px8 px8Var = (px8) obj4;
                is8 is8Var = (is8) obj;
                ((w73) obj5).mo240b();
                if (vv0Var != null ? ((Boolean) vv0Var.mo240b()).booleanValue() : true) {
                    is8Var.close();
                }
                pv8Var.m8559x(px8Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                gh7 gh7Var = (gh7) obj5;
                String str5 = (String) obj2;
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("PUT");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/users/me/recommendation-feedback/" + kb1.m6164f(3, String.valueOf((String) obj4)) + "/" + kb1.m6164f(3, String.valueOf((String) obj3)));
                if (gh7Var == null) {
                    ho3Var.f13111d = lo5Var;
                } else {
                    ho3Var.f13111d = gh7Var;
                }
                p91 p91VarM3566a = fk7.m3566a(gh7.class);
                try {
                    r99VarM3568c = fk7.m3568c(gh7.class);
                    break;
                } catch (Throwable unused) {
                    r99VarM3568c = null;
                }
                wv8.m11688g(p91VarM3566a, r99VarM3568c, ho3Var);
                cf3 cf3Var = ho3Var.f13110c;
                if (str5 != null) {
                    cf3Var.m5282S0("Authorization", str5);
                }
                cf3Var.m5282S0("Content-Type", "application/json");
                return dc9Var;
            default:
                ld7 ld7Var = (ld7) obj5;
                String str6 = (String) obj3;
                String str7 = (String) obj2;
                ho3 ho3Var2 = (ho3) obj;
                ho3Var2.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var2.f13109b = iz1.m5339G("PUT");
                wv8.m11691j((String) obj4, 3, "https://beta.laneapi.com/users/me/push-devices/", ho3Var2.f13108a);
                if (ld7Var == null) {
                    ho3Var2.f13111d = lo5Var;
                } else {
                    ho3Var2.f13111d = ld7Var;
                }
                p91 p91VarM3566a2 = fk7.m3566a(ld7.class);
                try {
                    r99VarM3568c2 = fk7.m3568c(ld7.class);
                    break;
                } catch (Throwable unused2) {
                    r99VarM3568c2 = null;
                }
                wv8.m11688g(p91VarM3566a2, r99VarM3568c2, ho3Var2);
                cf3 cf3Var2 = ho3Var2.f13110c;
                cf3Var2.m5282S0("Authorization", str6);
                if (str7 != null) {
                    cf3Var2.m5282S0("LDI", str7);
                }
                cf3Var2.m5282S0("Content-Type", "application/json");
                return dc9Var;
        }
    }

    public /* synthetic */ q57(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f28394i = b;
        this.f28395j = obj;
        this.f28397l = obj2;
        this.f28398m = obj3;
        this.f28396k = obj4;
    }

    public /* synthetic */ q57(Object obj, String str, Object obj2, ef5 ef5Var, byte b) {
        this.f28394i = b;
        this.f28395j = obj;
        this.f28396k = str;
        this.f28397l = obj2;
        this.f28398m = ef5Var;
    }
}
