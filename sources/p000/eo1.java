package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eo1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f8059m;

    /* JADX INFO: renamed from: n */
    public boolean f8060n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f8061o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f8062p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo1(nn1 nn1Var, y73 y73Var, cs7 cs7Var) {
        super(2, nn1Var);
        this.f8059m = (byte) 3;
        this.f8061o = cs7Var;
        this.f8062p = y73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f8059m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 3:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((eo1) mo6u((nn1) obj2, (ew1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((eo1) mo6u((nn1) obj2, (t95) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((eo1) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 10:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 11:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 12:
                return ((eo1) mo6u((nn1) obj2, (y47) obj)).mo7w(dc9Var);
            case 13:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 14:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 15:
                ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 16:
                return ((eo1) mo6u((nn1) obj2, (y47) obj)).mo7w(dc9Var);
            case 17:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 18:
                ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 19:
                return ((eo1) mo6u((nn1) obj2, (ch6) obj)).mo7w(dc9Var);
            case 20:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 21:
                return ((eo1) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 22:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 23:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 24:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 25:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 26:
                return ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 27:
                ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 28:
                return ((eo1) mo6u((nn1) obj2, (t07) obj)).mo7w(dc9Var);
            default:
                ((eo1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f8059m;
        Object obj2 = this.f8062p;
        switch (b) {
            case 0:
                return new eo1((yu8) this.f8061o, (d01) obj2, nn1Var, (byte) 0);
            case 1:
                return new eo1((rt6) obj2, (yu8) this.f8061o, nn1Var);
            case 2:
                return new eo1((id0) this.f8061o, (eq1) obj2, nn1Var, (byte) 2);
            case 3:
                return new eo1(nn1Var, (y73) obj2, (cs7) this.f8061o);
            case 4:
                eo1 eo1Var = new eo1((List) obj2, nn1Var, (byte) 4);
                eo1Var.f8061o = obj;
                return eo1Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new eo1((m83) this.f8061o, (wu1) obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                eo1 eo1Var2 = new eo1((sw1) obj2, nn1Var, (byte) 6);
                eo1Var2.f8061o = obj;
                return eo1Var2;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new eo1((String) this.f8061o, (p12) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new eo1((d52) this.f8061o, (String) obj2, nn1Var, (byte) 8);
            case 9:
                return new eo1((id0) this.f8061o, (x52) obj2, nn1Var, (byte) 9);
            case 10:
                return new eo1((c82) this.f8061o, (u62) obj2, nn1Var, (byte) 10);
            case 11:
                return new eo1((hz5) this.f8061o, (ku2) obj2, nn1Var, (byte) 11);
            case 12:
                eo1 eo1Var3 = new eo1((Context) obj2, nn1Var, (byte) 12);
                eo1Var3.f8061o = (nn1) obj;
                return eo1Var3;
            case 13:
                return new eo1((bi2) this.f8061o, (ai2) obj2, nn1Var, (byte) 13);
            case 14:
                return new eo1((el2) this.f8061o, (t07) obj2, nn1Var, (byte) 14);
            case 15:
                return new eo1((id0) this.f8061o, (hm2) obj2, nn1Var, (byte) 15);
            case 16:
                eo1 eo1Var4 = new eo1((da2) obj2, nn1Var, (byte) 16);
                eo1Var4.f8061o = (nn1) obj;
                return eo1Var4;
            case 17:
                return new eo1((C0356jl) this.f8061o, (C0206fh) obj2, nn1Var, (byte) 17);
            case 18:
                return new eo1((se7) this.f8061o, (eh6) obj2, nn1Var, (byte) 18);
            case 19:
                eo1 eo1Var5 = new eo1((eh6) obj2, nn1Var, (byte) 19);
                eo1Var5.f8061o = obj;
                return eo1Var5;
            case 20:
                return new eo1((id0) this.f8061o, (u73) obj2, nn1Var, (byte) 20);
            case 21:
                eo1 eo1Var6 = new eo1((fh3) obj2, nn1Var, (byte) 21);
                eo1Var6.f8061o = obj;
                return eo1Var6;
            case 22:
                return new eo1((yi4) this.f8061o, (ef5) obj2, nn1Var, (byte) 22);
            case 23:
                return new eo1((C0133dh) this.f8061o, (nj3) obj2, nn1Var, (byte) 23);
            case 24:
                return new eo1((ek3) this.f8061o, (t07) obj2, nn1Var, (byte) 24);
            case 25:
                return new eo1((tm3) this.f8061o, (xg1) obj2, nn1Var, (byte) 25);
            case 26:
                return new eo1((m83) this.f8061o, (v02) obj2, nn1Var, (byte) 26);
            case 27:
                return new eo1((hu3) this.f8061o, (ex2) obj2, nn1Var, (byte) 27);
            case 28:
                eo1 eo1Var7 = new eo1((aw3) obj2, nn1Var, (byte) 28);
                eo1Var7.f8061o = obj;
                return eo1Var7;
            default:
                return new eo1((id0) this.f8061o, (vw3) obj2, nn1Var, (byte) 29);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Object objM8168r;
        Throwable th;
        h70 h70Var;
        Object objM2782O;
        Throwable th2;
        byte[] bArrM9480t;
        Long l;
        Long l2;
        ch6 ch6Var;
        Object objMo37c;
        dk3 dk3Var;
        eo1 eo1Var = this;
        byte b = eo1Var.f8059m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = eo1Var.f8062p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = eo1Var.f8060n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                yu8 yu8Var = (yu8) eo1Var.f8061o;
                wq5 wq5Var = yu8Var.f42382b;
                long j = yu8Var.m12732l().f3362b;
                int i = dx8.f6869c;
                int iMo10783l = wq5Var.mo10783l((int) (j >> 32));
                sj4 sj4Var = yu8Var.f42384d;
                tw8 tw8VarM9871d = sj4Var != null ? sj4Var.m9871d() : null;
                tw8VarM9871d.getClass();
                sw8 sw8Var = tw8VarM9871d.f34799a;
                uj7 uj7VarM9950c = sw8Var.m9950c(nv4.m7752k(iMo10783l, 0, sw8Var.f32982a.f31251a.f32825j.length()));
                eo1Var.f8060n = true;
                return ((d01) obj2).m2187a(uj7VarM9950c, eo1Var) == ap1Var ? ap1Var : dc9Var;
            case 1:
                boolean z2 = eo1Var.f8060n;
                if (!z2) {
                    yy4.m12769w(obj);
                    do1 do1Var = new do1((yu8) eo1Var.f8061o, (byte) 1);
                    eo1Var.f8060n = true;
                    return pq8.m8468d((rt6) obj2, null, null, do1Var, eo1Var, 7) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = eo1Var.f8060n;
                if (z3) {
                    if (z3) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = ((id0) eo1Var.f8061o).f14322p;
                C0005a4 c0005a4 = new C0005a4((eq1) obj2, (byte) 9);
                eo1Var.f8060n = true;
                se7Var.f32186i.mo418a(c0005a4, eo1Var);
                return ap1Var;
            case 3:
                boolean z4 = eo1Var.f8060n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                cs7 cs7Var = (cs7) eo1Var.f8061o;
                ru1 ru1Var = new ru1(cs7Var, null, (y73) obj2, (byte) 1);
                eo1Var.f8060n = true;
                Object objM2108k = cs7Var.m2108k(false, ru1Var, eo1Var);
                return objM2108k == ap1Var ? ap1Var : objM2108k;
            case 4:
                boolean z5 = eo1Var.f8060n;
                if (!z5) {
                    yy4.m12769w(obj);
                    ew1 ew1Var = (ew1) eo1Var.f8061o;
                    eo1Var.f8060n = true;
                    return a25.f69e.m6880w((List) obj2, ew1Var, eo1Var) == ap1Var ? ap1Var : dc9Var;
                }
                if (z5) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = eo1Var.f8060n;
                if (z6) {
                    if (z6) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                m83 m83Var = (m83) eo1Var.f8061o;
                Object obj3 = ((wu1) obj2).f39301b;
                eo1Var.f8060n = true;
                Object objMo5o = m83Var.mo5o(obj3, eo1Var);
                return objMo5o == ap1Var ? ap1Var : objMo5o;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z7 = eo1Var.f8060n;
                if (!z7) {
                    yy4.m12769w(obj);
                    t95 t95Var = (t95) eo1Var.f8061o;
                    eo1Var.f8060n = true;
                    return ((sw1) obj2).m9942d(t95Var, eo1Var) == ap1Var ? ap1Var : dc9Var;
                }
                if (z7) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                String str = (String) eo1Var.f8061o;
                boolean z8 = eo1Var.f8060n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                if (!p12.f26591f.contains(str)) {
                    return new nq7(new pk5(400, "Unsupported payment plan", null, null, 12));
                }
                p12 p12Var = (p12) obj2;
                C0007a6 c0007a6 = new C0007a6(str, p12Var, null);
                eo1Var.f8060n = true;
                Object objM8251a = p12Var.m8251a(c0007a6, eo1Var);
                return objM8251a == ap1Var ? ap1Var : objM8251a;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                String str2 = (String) obj2;
                d52 d52Var = (d52) eo1Var.f8061o;
                boolean z9 = eo1Var.f8060n;
                if (!z9) {
                    yy4.m12769w(obj);
                    C0552ov c0552ov = d52Var.f5526b;
                    eo1Var.f8060n = true;
                    objM8168r = c0552ov.m8168r(str2, eo1Var);
                    if (objM8168r == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z9) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM8168r = obj;
                }
                if (!(((qq7) objM8168r) instanceof nq7)) {
                    return dc9Var;
                }
                d52Var.f5530f = new ee1(d52Var, str2, (byte) 7);
                return dc9Var;
            case 9:
                boolean z10 = eo1Var.f8060n;
                if (z10) {
                    if (z10) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var2 = ((id0) eo1Var.f8061o).f14322p;
                C0005a4 c0005a5 = new C0005a4((x52) obj2, (byte) 13);
                eo1Var.f8060n = true;
                se7Var2.f32186i.mo418a(c0005a5, eo1Var);
                return ap1Var;
            case 10:
                boolean z11 = eo1Var.f8060n;
                if (!z11) {
                    yy4.m12769w(obj);
                    eo1Var.f8060n = true;
                    return ((c82) eo1Var.f8061o).m1622v((u62) obj2, eo1Var) == ap1Var ? ap1Var : dc9Var;
                }
                if (z11) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                hz5 hz5Var = (hz5) eo1Var.f8061o;
                ku2 ku2Var = (ku2) obj2;
                boolean z12 = eo1Var.f8060n;
                try {
                    if (!z12) {
                        yy4.m12769w(obj);
                        hz5 hz5VarM4804e = hz5Var.m4804e("artwork.json");
                        au2 au2VarMo3974B = ku2Var.mo3974B(hz5VarM4804e);
                        long jLongValue = (au2VarMo3974B == null || (l2 = (Long) au2VarMo3974B.f1682e) == null) ? 0L : l2.longValue();
                        if (1 <= jLongValue && jLongValue < 4194305) {
                            ue7 ue7VarM10902m = v15.m10902m(ku2Var.mo3977K(hz5VarM4804e));
                            try {
                                d44 d44Var = e44.f7100d;
                                s01 s01Var = ue7VarM10902m.f35567j;
                                s01Var.m9465Y(ue7VarM10902m.f35566i);
                                String strM9460J = s01Var.m9460J();
                                d44Var.getClass();
                                h70Var = (h70) d44Var.m2762b(h70.Companion.serializer(), strM9460J);
                                try {
                                    ue7VarM10902m.close();
                                    th = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                try {
                                    ue7VarM10902m.close();
                                } catch (Throwable th5) {
                                    kf2.m6228h(th4, th5);
                                }
                                th = th4;
                                h70Var = null;
                                break;
                            }
                            if (th != null) {
                                throw th;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            int i2 = 0;
                            for (g51 g51Var : h70Var.f12294b) {
                                int i3 = i2 + 1;
                                qo1 qo1Var = eo1Var.f27540j;
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                if (!g51Var.f10506a.isEmpty()) {
                                    b70 b70Var = g51Var.f10507b;
                                    if (b70Var.f2192a.length == 24 && b70Var.f2193b.length == 24 && b70Var.f2194c.length == 4) {
                                        hz5 hz5VarM4804e2 = hz5Var.m4804e("image-" + i2 + ".png");
                                        au2 au2VarMo3974B2 = ku2Var.mo3974B(hz5VarM4804e2);
                                        long jLongValue2 = (au2VarMo3974B2 == null || (l = (Long) au2VarMo3974B2.f1682e) == null) ? 0L : l.longValue();
                                        if (1 <= jLongValue2 && jLongValue2 < 4194305) {
                                            ue7 ue7VarM10902m2 = v15.m10902m(ku2Var.mo3977K(hz5VarM4804e2));
                                            try {
                                                s01 s01Var2 = ue7VarM10902m2.f35567j;
                                                s01Var2.m9465Y(ue7VarM10902m2.f35566i);
                                                bArrM9480t = s01Var2.m9480t(s01Var2.f31374j);
                                                try {
                                                    ue7VarM10902m2.close();
                                                    th2 = null;
                                                } catch (Throwable th6) {
                                                    th2 = th6;
                                                }
                                            } catch (Throwable th7) {
                                                try {
                                                    ue7VarM10902m2.close();
                                                } catch (Throwable th8) {
                                                    kf2.m6228h(th7, th8);
                                                }
                                                th2 = th7;
                                                bArrM9480t = null;
                                                break;
                                            }
                                            if (th2 != null) {
                                                throw th2;
                                            }
                                            k41 k41Var = k41.f17258l;
                                            if (z14.m12812k(C0769up.m10781y(bArrM9480t).mo1485c("SHA-256").mo1487e(), g51Var.f10508c)) {
                                                C0765ul c0765ulM7851V = o99.m7851V(bArrM9480t, 0, 0);
                                                for (String str3 : g51Var.f10506a) {
                                                    if (linkedHashMap.put(str3, c0765ulM7851V) == null) {
                                                        linkedHashMap2.put(str3, g51Var.f10507b);
                                                    }
                                                }
                                                eo1Var = this;
                                                i2 = i3;
                                            }
                                        }
                                    }
                                }
                            }
                            oi8 oi8Var = new oi8(linkedHashMap, linkedHashMap2, 28);
                            boolean z13 = h70Var.f12293a;
                            this.f8060n = true;
                            so1 so1Var = gj2.f11203a;
                            objM2782O = e65.m2782O(p92.f26968a, new C0515nv(z13, oi8Var, null), this);
                            if (objM2782O == ap1Var) {
                                return ap1Var;
                            }
                        }
                        return null;
                    }
                    if (!z12) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM2782O = obj;
                    return (oi8) objM2782O;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                }
                break;
            case 12:
                Context context = (Context) obj2;
                y47 y47Var = (y47) ((nn1) eo1Var.f8061o);
                boolean z14 = eo1Var.f8060n;
                if (z14) {
                    if (z14) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                C0427lh c0427lh = new C0427lh(y47Var, (byte) 3);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.TIME_SET");
                intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                if (Build.VERSION.SDK_INT >= 33) {
                    context.registerReceiver(c0427lh, intentFilter, 4);
                } else {
                    context.registerReceiver(c0427lh, intentFilter);
                }
                y47Var.mo3253d(dc9Var);
                ee1 ee1Var = new ee1(context, c0427lh, (byte) 10);
                eo1Var.f8061o = null;
                eo1Var.f8060n = true;
                return qu4.m8950f(y47Var, ee1Var, eo1Var) == ap1Var ? ap1Var : dc9Var;
            case 13:
                boolean z15 = eo1Var.f8060n;
                if (z15) {
                    if (z15) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                bi2 bi2Var = (bi2) eo1Var.f8061o;
                se7 se7Var3 = bi2Var.f2677b;
                se7 se7Var4 = bi2Var.f2678c;
                se7 se7Var5 = bi2Var.f2679d;
                zh2 zh2Var = new zh2(4, null);
                ex2[] ex2VarArr = {se7Var3, se7Var4, se7Var5};
                C0005a4 c0005a6 = new C0005a4((ai2) obj2, (byte) 15);
                eo1Var.f8060n = true;
                Object objM342k = AbstractC0021ak.m342k(eo1Var, c0005a6, new by2((byte) 1, (nn1) null, zh2Var), ex2VarArr);
                if (objM342k != ap1Var) {
                    objM342k = dc9Var;
                }
                return objM342k == ap1Var ? ap1Var : dc9Var;
            case 14:
                boolean z16 = eo1Var.f8060n;
                if (!z16) {
                    yy4.m12769w(obj);
                    eo1Var.f8060n = true;
                    return ((el2) eo1Var.f8061o).m2991B((t07) obj2, eo1Var) == ap1Var ? ap1Var : dc9Var;
                }
                if (z16) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 15:
                boolean z17 = eo1Var.f8060n;
                if (z17) {
                    if (z17) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var6 = ((id0) eo1Var.f8061o).f14322p;
                C0005a4 c0005a7 = new C0005a4((hm2) obj2, (byte) 16);
                eo1Var.f8060n = true;
                se7Var6.f32186i.mo418a(c0005a7, eo1Var);
                return ap1Var;
            case 16:
                y47 y47Var2 = (y47) ((nn1) eo1Var.f8061o);
                boolean z18 = eo1Var.f8060n;
                if (z18) {
                    if (z18) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0005a4 c0005a8 = new C0005a4(y47Var2, (byte) 17);
                eo1Var.f8061o = null;
                eo1Var.f8060n = true;
                return ((da2) obj2).mo418a(c0005a8, eo1Var) == ap1Var ? ap1Var : dc9Var;
            case 17:
                boolean z19 = eo1Var.f8060n;
                if (!z19) {
                    yy4.m12769w(obj);
                    eo1Var.f8060n = true;
                    Object objM5728b = ((C0356jl) eo1Var.f8061o).m5728b((C0206fh) obj2, eo1Var);
                    return objM5728b == ap1Var ? ap1Var : objM5728b;
                }
                if (z19) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 18:
                boolean z20 = eo1Var.f8060n;
                if (z20) {
                    if (z20) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var7 = (se7) eo1Var.f8061o;
                vd0 vd0Var = new vd0((eh6) obj2, (byte) 2);
                eo1Var.f8060n = true;
                se7Var7.mo418a(vd0Var, eo1Var);
                return ap1Var;
            case 19:
                ch6 ch6Var2 = (ch6) eo1Var.f8061o;
                boolean z21 = eo1Var.f8060n;
                if (!z21) {
                    yy4.m12769w(obj);
                    if (ch6Var2 == null) {
                        return dc9Var;
                    }
                    eo1Var.f8061o = ch6Var2;
                    eo1Var.f8060n = true;
                    if (C0860x5.m11865s(2000L, eo1Var) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z21) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                eh6 eh6Var = (eh6) obj2;
                long j2 = ch6Var2.f4317a;
                dh6 dh6VarM2900d = eh6Var.m2900d();
                ky5 ky5Var = eh6Var.f7698c;
                if (dh6VarM2900d == null || dh6VarM2900d.f6165a != j2 || (ch6Var = (ch6) ky5Var.getValue()) == null || ch6Var.f4317a != j2) {
                    return dc9Var;
                }
                eh6Var.f7697b.setValue(null);
                ky5Var.setValue(null);
                return dc9Var;
            case 20:
                boolean z22 = eo1Var.f8060n;
                if (z22) {
                    if (z22) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var8 = ((id0) eo1Var.f8061o).f14322p;
                j73 j73Var = new j73((u73) obj2, (byte) 0);
                eo1Var.f8060n = true;
                se7Var8.mo418a(new s10(new ak7(), j73Var, (byte) 3), eo1Var);
                return ap1Var;
            case 21:
                String str4 = (String) eo1Var.f8061o;
                boolean z23 = eo1Var.f8060n;
                if (z23) {
                    if (z23) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = ((fh3) obj2).f9424a;
                eo1Var.f8061o = null;
                eo1Var.f8060n = true;
                Object objM10448F0 = tx9Var.m10448F0(8, eo1Var, str4);
                return objM10448F0 == ap1Var ? ap1Var : objM10448F0;
            case 22:
                boolean z24 = eo1Var.f8060n;
                if (z24) {
                    if (z24) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ex2 ex2VarM5373w = iz1.m5373w(new iw1(s05.m9492G(new C0128dc((yi4) eo1Var.f8061o, (byte) 10)), (byte) 7));
                C0942zd c0942zd = new C0942zd((ef5) obj2, (byte) 4);
                eo1Var.f8060n = true;
                return ex2VarM5373w.mo418a(c0942zd, eo1Var) == ap1Var ? ap1Var : dc9Var;
            case 23:
                boolean z25 = eo1Var.f8060n;
                if (z25) {
                    if (z25) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                iw1 iw1VarM5375y = iz1.m5375y(((C0133dh) eo1Var.f8061o).f6153c);
                ij3 ij3Var = new ij3((nj3) obj2, (byte) 1);
                eo1Var.f8060n = true;
                return iw1VarM5375y.mo418a(ij3Var, eo1Var) == ap1Var ? ap1Var : dc9Var;
            case 24:
                ek3 ek3Var = (ek3) eo1Var.f8061o;
                boolean z26 = eo1Var.f8060n;
                if (z26) {
                    if (z26) {
                        yy4.m12769w(obj);
                        objMo37c = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                w52 w52Var = (w52) ek3Var.f7872e;
                eo1Var.f8060n = true;
                objMo37c = w52Var.mo37c(eo1Var);
                if (objMo37c == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objMo37c;
                if (!z14.m12812k(((se7) ek3Var.f7869b).f32186i.getValue(), (t07) obj2)) {
                    return dc9Var;
                }
                mg8 mg8Var = (mg8) ek3Var.f7868a;
                if (qq7Var instanceof pq7) {
                    dk3Var = new dk3(((ai7) ((pq7) qq7Var).f27693a).f869e, 28);
                } else {
                    if (!(qq7Var instanceof nq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    dk3Var = new dk3(null, 21);
                }
                mg8Var.getClass();
                mg8Var.m7181m(null, dk3Var);
                return dc9Var;
            case 25:
                tm3 tm3Var = (tm3) eo1Var.f8061o;
                boolean z27 = eo1Var.f8060n;
                if (z27) {
                    if (z27) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                p34 p34Var = (p34) tm3Var.mo672f().mo89O(ko3.f18367w);
                if (!(p34Var != null ? p34Var.mo892g() : false)) {
                    throw new ia1("Client already closed", (byte) 0);
                }
                eo1Var.f8060n = true;
                Object objMo5247g = tm3Var.mo5247g((xg1) obj2, eo1Var);
                return objMo5247g == ap1Var ? ap1Var : objMo5247g;
            case 26:
                boolean z28 = eo1Var.f8060n;
                if (!z28) {
                    yy4.m12769w(obj);
                    eo1Var.f8060n = true;
                    Object objMo5o2 = ((m83) eo1Var.f8061o).mo5o((v02) obj2, eo1Var);
                    return objMo5o2 == ap1Var ? ap1Var : objMo5o2;
                }
                if (z28) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 27:
                boolean z29 = eo1Var.f8060n;
                if (z29) {
                    if (!z29) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj);
                    }
                    return null;
                }
                yy4.m12769w(obj);
                hu3 hu3Var = (hu3) eo1Var.f8061o;
                se7 se7Var9 = hu3Var.f13332c;
                x42 x42Var = new x42((ex2) obj2, hu3Var, null, (byte) 10);
                se7Var9.getClass();
                eo1Var.f8060n = true;
                if (jo7.m5810q(se7Var9, x42Var, eo1Var) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3619r("SharedFlow never completes, this call should never return.");
                return null;
            case 28:
                aw3 aw3Var = (aw3) obj2;
                LinkedHashSet linkedHashSet = aw3Var.f1760p;
                t07 t07Var = (t07) eo1Var.f8061o;
                boolean z30 = eo1Var.f8060n;
                if (z30) {
                    if (z30) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                aw3Var.f1763s++;
                Iterator it = xb1.m12040T0(linkedHashSet).iterator();
                while (it.hasNext()) {
                    ((p34) it.next()).mo895i(null);
                }
                linkedHashSet.clear();
                aw3Var.f1762r = t07Var;
                aw3Var.f1764t = null;
                aw3Var.f1765u = null;
                aw3Var.f1766v = null;
                aw3Var.f1767w = null;
                aw3Var.f1768x = null;
                aw3Var.f1769y = null;
                aw3Var.f1770z = null;
                aw3Var.f1743A++;
                aw3Var.f1744B = 0L;
                aw3Var.f1745C = null;
                aw3Var.f1755k.m7181m(null, new pv3(null, t07Var != null, false, 16777199));
                if (t07Var == null) {
                    return dc9Var;
                }
                C0572pe c0572pe = new C0572pe(aw3Var, t07Var, aw3Var.f1763s, (nn1) null, (byte) 5);
                eo1Var.f8061o = null;
                eo1Var.f8060n = true;
                return iz1.m5370t(c0572pe, eo1Var) == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z31 = eo1Var.f8060n;
                if (z31) {
                    if (z31) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var10 = ((id0) eo1Var.f8061o).f14322p;
                sw3 sw3Var = new sw3((vw3) obj2, (byte) 0);
                eo1Var.f8060n = true;
                se7Var10.f32186i.mo418a(sw3Var, eo1Var);
                return ap1Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo1(rt6 rt6Var, yu8 yu8Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f8059m = (byte) 1;
        this.f8062p = rt6Var;
        this.f8061o = yu8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eo1(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f8059m = b;
        this.f8062p = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eo1(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f8059m = b;
        this.f8061o = obj;
        this.f8062p = obj2;
    }
}
