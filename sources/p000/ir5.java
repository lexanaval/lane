package p000;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ir5 extends tm3 {

    /* JADX INFO: renamed from: r */
    public static final rp8 f15053r = new rp8(new ci5(7));

    /* JADX INFO: renamed from: m */
    public final fr5 f15054m;

    /* JADX INFO: renamed from: n */
    public final Set f15055n = r00.m9108q0(new um3[]{gp3.f11596a, ml9.f22421a, ru7.f31161a});

    /* JADX INFO: renamed from: o */
    public final qo1 f15056o;

    /* JADX INFO: renamed from: p */
    public final qo1 f15057p;

    /* JADX INFO: renamed from: q */
    public final Map f15058q;

    public ir5(fr5 fr5Var) {
        this.f15054m = fr5Var;
        Map mapSynchronizedMap = Collections.synchronizedMap(new ma4(new v84(1, this, ir5.class, "createOkHttpClient", "createOkHttpClient(Lio/ktor/client/plugins/HttpTimeoutConfig;)Lokhttp3/OkHttpClient;", 0, (byte) 29), new wl5((byte) 24), fr5Var.f9856b));
        mapSynchronizedMap.getClass();
        this.f15058q = mapSynchronizedMap;
        if (System.getProperty("kotlinx.io.pool.size.bytes") == null && z14.m12812k(System.getProperty("java.vm.name"), "Dalvik") && Runtime.getRuntime().maxMemory() > 10000000) {
            System.setProperty("kotlinx.io.pool.size.bytes", "2097152");
        }
        qo1 qo1VarM11770E = x11.m11770E(new co8(b04.m737A(super.mo672f())), new ep1(ko3.f18360p, (byte) 0));
        this.f15056o = qo1VarM11770E;
        this.f15057p = super.mo672f().mo88J(qo1VarM11770E);
        e65.m2775F(ub3.f35381i, super.mo672f(), cp1.f4896k, new w05(this, null, (byte) 5));
    }

    @Override // p000.tm3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        oo1 oo1VarMo89O = this.f15056o.mo89O(ko3.f18367w);
        oo1VarMo89O.getClass();
        ((r34) oo1VarMo89O).m9145q0();
    }

    @Override // p000.tm3, p000.zo1
    /* JADX INFO: renamed from: f */
    public final qo1 mo672f() {
        return this.f15057p;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // p000.tm3
    /* JADX INFO: renamed from: g */
    public final Object mo5247g(xg1 xg1Var, pn1 pn1Var) {
        gr5 gr5Var;
        xg1 xg1Var2;
        Object obj;
        String strMo5733e;
        String strMo5733e2;
        xg1 xg1Var3;
        rn7 qn7Var;
        si8 si8Var;
        t85 t85VarM9667n;
        String strValueOf;
        if (pn1Var instanceof gr5) {
            gr5Var = (gr5) pn1Var;
            int i = gr5Var.f11688o;
            if ((i & Integer.MIN_VALUE) != 0) {
                gr5Var.f11688o = i - Integer.MIN_VALUE;
            } else {
                gr5Var = new gr5(this, pn1Var);
            }
        } else {
            gr5Var = new gr5(this, pn1Var);
        }
        gr5 gr5Var2 = gr5Var;
        Object obj2 = gr5Var2.f11686m;
        int i2 = gr5Var2.f11688o;
        Object obj3 = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj2);
            xg1Var2 = xg1Var;
            gr5Var2.f11685l = xg1Var2;
            gr5Var2.f11688o = 1;
            Set set = ph9.f27301a;
            qo1 qo1Var = gr5Var2.f27540j;
            qo1Var.getClass();
            oo1 oo1VarMo89O = qo1Var.mo89O(da4.f5769j);
            oo1VarMo89O.getClass();
            obj = ((da4) oo1VarMo89O).f5770i;
            if (obj != obj3) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3) {
                yy4.m12769w(obj2);
                return obj2;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        xg1 xg1Var4 = gr5Var2.f11685l;
        yy4.m12769w(obj2);
        obj = obj2;
        xg1Var2 = xg1Var4;
        qo1 qo1Var2 = (qo1) obj;
        dc1 dc1Var = new dc1((byte) 14);
        vd9 vd9Var = (vd9) xg1Var2.f40263j;
        gv5 gv5Var = (gv5) xg1Var2.f40266m;
        rn3 rn3Var = (rn3) xg1Var2.f40264k;
        String strConcat = vd9Var.f36926p;
        if (ul8.m10761Y(strConcat, "ws:", true)) {
            strConcat = "http:".concat(strConcat.substring(3));
        } else if (ul8.m10761Y(strConcat, "wss:", true)) {
            strConcat = "https:".concat(strConcat.substring(4));
        }
        lp3 lp3Var = new lp3();
        lp3Var.m6928c(null, strConcat);
        dc1Var.f5823i = lp3Var.m6926a();
        Set set2 = sn3.f32581a;
        rn3Var.getClass();
        String str = rn3Var.f30818a;
        byte b = 0;
        boolean z = sn3.f32581a.contains(rn3Var) && (gv5Var instanceof sn2);
        ff3 ff3Var = (ff3) xg1Var2.f40265l;
        jr5 jr5Var = new jr5(z, dc1Var);
        Set set3 = ph9.f27301a;
        cf3 cf3Var = new cf3(b);
        cf3Var.m5283T0(ff3Var);
        cf3Var.m5283T0(gv5Var.m4304c());
        byte b2 = 5;
        cf3Var.m1697G1().mo5730b(new as8(jr5Var, (byte) 5));
        if (ff3Var.mo5733e("User-Agent") == null && gv5Var.m4304c().mo5733e("User-Agent") == null) {
            int i3 = m56.f20919a;
            jr5Var.mo5o("User-Agent", "ktor-client");
        }
        an1 an1VarMo4303b = gv5Var.mo4303b();
        if ((an1VarMo4303b == null || (strMo5733e = an1VarMo4303b.toString()) == null) && (strMo5733e = gv5Var.m4304c().mo5733e("Content-Type")) == null) {
            strMo5733e = ff3Var.mo5733e("Content-Type");
        }
        Long lMo4302a = gv5Var.mo4302a();
        if (lMo4302a == null || (strValueOf = String.valueOf(lMo4302a.longValue())) == null) {
            strMo5733e2 = gv5Var.m4304c().mo5733e("Content-Length");
            if (strMo5733e2 == null) {
                strMo5733e2 = ff3Var.mo5733e("Content-Length");
            }
        } else {
            strMo5733e2 = strValueOf;
        }
        if (strMo5733e != null) {
            jr5Var.mo5o("Content-Type", strMo5733e);
        }
        if (strMo5733e2 != null) {
            jr5Var.mo5o("Content-Length", strMo5733e2);
        }
        if (e72.m2830x(str)) {
            qo1Var2.getClass();
            this.f15054m.getClass();
            if (gv5Var instanceof dv5) {
                byte[] bArrMo2578d = ((dv5) gv5Var).mo2578d();
                int i4 = rn7.f30835a;
                xk7 xk7Var = t85.f33531b;
                try {
                    t85VarM9667n = s85.m9667n(String.valueOf(gv5Var.mo4303b()));
                } catch (IllegalArgumentException unused) {
                    t85VarM9667n = null;
                }
                int length = bArrMo2578d.length;
                ux9.m10818a(bArrMo2578d.length, 0L, length);
                qn7Var = new qn7(t85VarM9667n, length, bArrMo2578d);
            } else {
                if (gv5Var instanceof ev5) {
                    si8Var = new si8(qo1Var2, gv5Var.mo4302a(), new zj5(gv5Var, b2));
                } else if (gv5Var instanceof fv5) {
                    si8Var = new si8(qo1Var2, gv5Var.mo4302a(), new qh5((Object) qo1Var2, (Object) gv5Var, (byte) 8));
                } else {
                    if (!(gv5Var instanceof sn2)) {
                        fr2.m3615n();
                        return null;
                    }
                    int i5 = rn7.f30835a;
                    ux9.m10818a(0L, 0L, 0L);
                    xg1Var3 = null;
                    qn7Var = new qn7(null, 0, new byte[0]);
                }
                qn7Var = si8Var;
            }
            xg1Var3 = null;
        } else {
            xg1Var3 = null;
            qn7Var = null;
        }
        dc1Var.m2298A(str, qn7Var);
        C0953zo c0953zo = new C0953zo(dc1Var);
        er5 er5Var = (er5) this.f15058q.get(xg1Var2.m12132k());
        if (er5Var == null) {
            fr2.m3619r("OkHttpClient can't be constructed because HttpTimeout plugin is not installed");
            return xg1Var3;
        }
        i90 i90Var = io3.f14933a;
        gr5Var2.f11685l = xg1Var3;
        gr5Var2.f11688o = 3;
        Object objM5249l = m5249l(er5Var, c0953zo, qo1Var2, xg1Var2, gr5Var2);
        return objM5249l == obj3 ? obj3 : objM5249l;
    }

    @Override // p000.tm3
    /* JADX INFO: renamed from: j */
    public final fr5 mo5248j() {
        return this.f15054m;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: l */
    public final Object m5249l(er5 er5Var, C0953zo c0953zo, qo1 qo1Var, xg1 xg1Var, pn1 pn1Var) {
        hr5 hr5Var;
        d93 d93Var;
        qo1 qo1Var2 = qo1Var;
        xg1 xg1Var2 = xg1Var;
        if (pn1Var instanceof hr5) {
            hr5Var = (hr5) pn1Var;
            int i = hr5Var.f13259q;
            if ((i & Integer.MIN_VALUE) != 0) {
                hr5Var.f13259q = i - Integer.MIN_VALUE;
            } else {
                hr5Var = new hr5(this, pn1Var);
            }
        } else {
            hr5Var = new hr5(this, pn1Var);
        }
        Object obj = hr5Var.f13257o;
        ap1 ap1Var = ap1.f1423i;
        int i2 = hr5Var.f13259q;
        byte b = 2;
        if (i2 == 0) {
            yy4.m12769w(obj);
            d93 d93VarM703a = ay1.m703a(null);
            hr5Var.f13254l = qo1Var2;
            hr5Var.f13255m = xg1Var2;
            hr5Var.f13256n = d93VarM703a;
            hr5Var.f13259q = 1;
            t61 t61Var = new t61(1, iz1.m5335C(hr5Var));
            t61Var.m10088v();
            er5Var.getClass();
            c0953zo.getClass();
            ye7 ye7Var = new ye7(er5Var, c0953zo, false);
            oo1 oo1VarMo89O = qo1Var2.mo89O(ko3.f18367w);
            oo1VarMo89O.getClass();
            ((p34) oo1VarMo89O).mo900l(true, true, new C0804vn(ye7Var, b));
            dz3 dz3Var = new dz3(xg1Var2, t61Var);
            if (!ye7Var.f41768n.compareAndSet(false, true)) {
                fr2.m3619r("Already Executed");
                return null;
            }
            r36 r36Var = r36.f29918a;
            ye7Var.f41769o = r36.f29918a.mo9184g();
            s58 s58Var = er5Var.f8284a;
            ve7 ve7Var = new ve7(ye7Var, dz3Var);
            s58Var.getClass();
            s58.m9590T(s58Var, ve7Var, null, 6);
            Object objM10086t = t61Var.m10086t();
            if (objM10086t == ap1Var) {
                return ap1Var;
            }
            d93Var = d93VarM703a;
            obj = objM10086t;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d93 d93Var2 = hr5Var.f13256n;
            xg1 xg1Var3 = hr5Var.f13255m;
            qo1 qo1Var3 = hr5Var.f13254l;
            yy4.m12769w(obj);
            xg1Var2 = xg1Var3;
            qo1Var2 = qo1Var3;
            d93Var = d93Var2;
        }
        dq7 dq7Var = (dq7) obj;
        gq7 gq7Var = dq7Var.f6527o;
        b04.m737A(qo1Var2).mo878S(new oy4(gq7Var, (byte) 10));
        g31 g31Var = (g31) fy5.m3811U(ub3.f35381i, qo1Var2, new sf5(gq7Var.mo3605T(), qo1Var2, xg1Var2, null), 2).f11458i;
        ao3 ao3Var = ao3.f1389e;
        fp3 fp3Var = new fp3(dq7Var.f6524l, dq7Var.f6523k);
        bb7 bb7Var = dq7Var.f6522j;
        bb7Var.getClass();
        switch (bb7Var.ordinal()) {
            case 0:
                ao3Var = ao3.f1391g;
                break;
            case 1:
                ao3Var = ao3.f1390f;
                break;
            case 2:
                ao3Var = ao3.f1392h;
                break;
            case 3:
            case 4:
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ao3Var = ao3.f1393i;
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ao3Var = ao3.f1388d;
                break;
            default:
                fr2.m3615n();
                return null;
        }
        ao3 ao3Var2 = ao3Var;
        kr5 kr5Var = new kr5(dq7Var.f6526n);
        if (g31Var == null || ((xj1) xg1Var2.f40268o).m12204d(io3.f14933a) == null) {
            return new po3(fp3Var, d93Var, kr5Var, ao3Var2, g31Var, qo1Var2);
        }
        px7.m8567c();
        return null;
    }
}
