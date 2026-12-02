package p000;

import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import java.io.IOException;

/* JADX INFO: renamed from: a4 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0005a4 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f131i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f132j;

    public /* synthetic */ C0005a4(Object obj, byte b) {
        this.f131i = b;
        this.f132j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m101a(t07 t07Var, nn1 nn1Var) throws Throwable {
        xg5 xg5Var;
        zg5 zg5Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        t07 t07Var2;
        if (nn1Var instanceof xg5) {
            xg5Var = (xg5) nn1Var;
            int i = xg5Var.f40281q;
            if ((i & Integer.MIN_VALUE) != 0) {
                xg5Var.f40281q = i - Integer.MIN_VALUE;
            } else {
                xg5Var = new xg5(this, nn1Var);
            }
        } else {
            xg5Var = new xg5(this, nn1Var);
        }
        Object obj = xg5Var.f40279o;
        int i2 = xg5Var.f40281q;
        nn1 nn1Var2 = null;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                zg5Var = (zg5) this.f132j;
                xf5Var = zg5Var.f43360k;
                xg5Var.f40276l = t07Var;
                xg5Var.f40277m = xf5Var;
                xg5Var.f40278n = zg5Var;
                xg5Var.f40281q = 1;
                if (xf5Var.mo11012f(xg5Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zg5Var = xg5Var.f40278n;
                xf5Var2 = xg5Var.f40277m;
                t07Var2 = xg5Var.f40276l;
                try {
                    yy4.m12769w(obj);
                    zg5Var.f43361l = t07Var2;
                    zg5Var.f43362m = zg5Var.f43353d;
                    xf5Var = xf5Var2;
                    xf5Var.mo11013g(null);
                    return dc9.f5870a;
                } catch (Throwable th) {
                    th = th;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            zg5Var = xg5Var.f40278n;
            xf5 xf5Var3 = xg5Var.f40277m;
            t07 t07Var3 = xg5Var.f40276l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            t07Var = t07Var3;
            if (!z14.m12812k(zg5Var.f43361l, t07Var)) {
                b12 b12Var = zg5Var.f43355f;
                C0935z6 c0935z6 = new C0935z6(zg5Var, nn1Var2, (byte) 16);
                xg5Var.f40276l = t07Var;
                xg5Var.f40277m = xf5Var;
                xg5Var.f40278n = zg5Var;
                xg5Var.f40281q = 2;
                if (e65.m2782O(b12Var, c0935z6, xg5Var) != ap1Var) {
                    t07Var2 = t07Var;
                    xf5Var2 = xf5Var;
                    zg5Var.f43361l = t07Var2;
                    zg5Var.f43362m = zg5Var.f43353d;
                    xf5Var = xf5Var2;
                }
                return ap1Var;
            }
            xf5Var.mo11013g(null);
            return dc9.f5870a;
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m102b(String str, nn1 nn1Var) {
        z06 z06Var;
        if (nn1Var instanceof z06) {
            z06Var = (z06) nn1Var;
            int i = z06Var.f42574n;
            if ((i & Integer.MIN_VALUE) != 0) {
                z06Var.f42574n = i - Integer.MIN_VALUE;
            } else {
                z06Var = new z06(this, nn1Var);
            }
        } else {
            z06Var = new z06(this, nn1Var);
        }
        Object obj = z06Var.f42572l;
        int i2 = z06Var.f42574n;
        nn1 nn1Var2 = null;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                a16 a16Var = (a16) this.f132j;
                ev6 ev6Var = a16Var.f40a;
                C0872xh c0872xh = new C0872xh((Object) str, (Object) a16Var, nn1Var2, (byte) 25);
                z06Var.f42574n = 1;
                Object objM3733T = fy4.m3733T(ev6Var, c0872xh, z06Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM3733T == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
            }
        } catch (IOException unused) {
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m103c(boolean z, nn1 nn1Var) {
        v90 v90Var;
        fa0 fa0Var;
        xf5 xf5Var;
        if (nn1Var instanceof v90) {
            v90Var = (v90) nn1Var;
            int i = v90Var.f36783p;
            if ((i & Integer.MIN_VALUE) != 0) {
                v90Var.f36783p = i - Integer.MIN_VALUE;
            } else {
                v90Var = new v90(this, nn1Var);
            }
        } else {
            v90Var = new v90(this, nn1Var);
        }
        Object obj = v90Var.f36781n;
        int i2 = v90Var.f36783p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            fa0Var = (fa0) this.f132j;
            xf5 xf5Var2 = fa0Var.f9058c;
            v90Var.f36779l = xf5Var2;
            v90Var.f36780m = fa0Var;
            v90Var.f36783p = 1;
            Object objMo11012f = xf5Var2.mo11012f(v90Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
            xf5Var = xf5Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fa0Var = v90Var.f36780m;
            xf5Var = v90Var.f36779l;
            yy4.m12769w(obj);
        }
        try {
            fa0Var.m3363d(((xa0) fa0Var.f9059d.getValue()).f39998a);
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x016f  */
    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        Object objM9945g;
        lx2 lx2Var;
        Integer numM5816w;
        byte b = this.f131i;
        ap1 ap1Var = ap1.f1423i;
        um4 um4Var = null;
        byte b2 = 0;
        byte b3 = 0;
        byte b4 = 0;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f132j;
        switch (b) {
            case 0:
                C0120d4 c0120d4 = (C0120d4) obj2;
                String str = c0120d4.f5478e;
                id0 id0Var = c0120d4.f5476c;
                if (!z14.m12812k(str, id0Var.m5004m()) || c0120d4.f5479f != id0Var.m5005n()) {
                    c0120d4.f5481h++;
                    xf8 xf8Var = c0120d4.f5480g;
                    if (xf8Var != null) {
                        xf8Var.mo895i(null);
                    }
                    c0120d4.f5480g = null;
                    c0120d4.f5478e = id0Var.m5004m();
                    c0120d4.f5479f = id0Var.m5005n();
                    mg8 mg8Var = c0120d4.f5482i;
                    C0932z3 c0932z3 = new C0932z3((C0561p3) (b3 == true ? 1 : 0), (uk5) (b2 == true ? 1 : 0), 5);
                    mg8Var.getClass();
                    mg8Var.m7181m(null, c0932z3);
                    if (c0120d4.f5477d) {
                        c0120d4.m2218t();
                    }
                }
                return dc9Var;
            case 1:
                dz3 dz3Var = (dz3) obj2;
                if (Build.VERSION.SDK_INT >= 34) {
                    dz3Var.m2703p().startStylusHandwriting((View) dz3Var.f6937j);
                }
                return dc9Var;
            case 2:
                ((dz3) obj2).mo2688E();
                return dc9Var;
            case 3:
                return m103c(((Boolean) obj).booleanValue(), nn1Var);
            case 4:
                t07 t07Var = (t07) obj;
                cb0 cb0Var = (cb0) obj2;
                za0 za0Var = cb0Var.f4010n;
                if (za0Var != null && (!z14.m12812k(za0Var.f43062a, t07Var))) {
                    cb0Var.m1653v();
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                t07 t07Var2 = (t07) obj;
                ck0 ck0Var = (ck0) obj2;
                if (!z14.m12812k(ck0Var.f4524g, t07Var2)) {
                    ck0Var.m1776c();
                    ck0Var.f4524g = t07Var2;
                    ck0Var.f4535r.clear();
                    ck0Var.f4536s.clear();
                    ck0Var.f4537t.clear();
                    ck0Var.f4538u.clear();
                    ck0Var.f4539v.clear();
                    mg8 mg8Var2 = ck0Var.f4525h;
                    nk0 nk0Var = new nk0(t07Var2, 0L, null, 126);
                    mg8Var2.getClass();
                    mg8Var2.m7181m(null, nk0Var);
                    ck0Var.m1782j();
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((zr0) obj2).m13096b("", false);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                v11 v11Var = (v11) obj2;
                if (!v11Var.f36394k) {
                    v11Var.m10866a();
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                a14 a14Var = (a14) obj;
                de8 de8Var = (de8) obj2;
                if (a14Var instanceof sk3) {
                    de8Var.add(a14Var);
                } else if (a14Var instanceof tk3) {
                    de8Var.remove(((tk3) a14Var).f34214a);
                } else if (a14Var instanceof fz2) {
                    de8Var.add(a14Var);
                } else if (a14Var instanceof gz2) {
                    de8Var.remove(((gz2) a14Var).f11969a);
                } else if (a14Var instanceof d37) {
                    de8Var.add(a14Var);
                } else if (a14Var instanceof e37) {
                    de8Var.remove(((e37) a14Var).f7079a);
                } else if (a14Var instanceof c37) {
                    de8Var.remove(((c37) a14Var).f3626a);
                }
                return dc9Var;
            case 9:
                ((eq1) obj2).f8193b.m2049e();
                return dc9Var;
            case 10:
                zs1 zs1Var = (zs1) obj2;
                xf8 xf8Var2 = zs1Var.f43854n;
                if (xf8Var2 != null) {
                    xf8Var2.mo895i(null);
                }
                mg8 mg8Var3 = zs1Var.f43846f;
                Float f = new Float(0.0f);
                mg8Var3.getClass();
                mg8Var3.m7181m(null, f);
                mg8 mg8Var4 = zs1Var.f43848h;
                cs1 cs1Var = zs1Var.f43842b.f11706d;
                if (cs1Var == null) {
                    cs1Var = cs1.FREE;
                }
                mg8Var4.getClass();
                mg8Var4.m7181m(null, cs1Var);
                mg8 mg8Var5 = zs1Var.f43850j;
                Boolean bool = Boolean.FALSE;
                mg8Var5.getClass();
                mg8Var5.m7181m(null, bool);
                mg8 mg8Var6 = zs1Var.f43852l;
                mg8Var6.getClass();
                mg8Var6.m7181m(null, bool);
                return dc9Var;
            case 11:
                dz3 dz3Var2 = ((fu1) obj2).f10007c;
                dz3Var2.m2686C().updateCursorAnchorInfo((View) dz3Var2.f6937j, (CursorAnchorInfo) obj);
                return dc9Var;
            case 12:
                sw1 sw1Var = (sw1) obj2;
                return ((sw1Var.f32963h.m2122n() instanceof av2) || (objM9945g = sw1Var.m9945g(true, nn1Var)) != ap1Var) ? dc9Var : objM9945g;
            case 13:
                u52 u52Var = ((x52) obj2).f39750b;
                if (!u52Var.f35119i && !z14.m12812k(u52Var.f35117g, u52Var.m10611e())) {
                    u52Var.m10613g();
                    if (u52Var.f35118h) {
                        u52Var.m10614h();
                    }
                }
                return dc9Var;
            case 14:
                t07 t07Var3 = (t07) obj;
                ya2 ya2Var = (ya2) obj2;
                t07 t07Var4 = ya2Var.f41596g;
                if (t07Var4 != null && !t07Var4.equals(t07Var3)) {
                    ya2Var.m12557c();
                }
                return dc9Var;
            case 15:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ai2 ai2Var = (ai2) obj2;
                if (!ai2Var.m313e()) {
                    ai2Var.m310b(false);
                } else if (!zBooleanValue) {
                    if (!ai2Var.f834d && ai2Var.f837g) {
                        ai2Var.f837g = false;
                        p86 p86Var = ai2Var.f835e;
                        if (p86Var != null) {
                            ((wh5) p86Var).m11521f();
                        }
                    }
                    p86 p86Var2 = ai2Var.f835e;
                    if (p86Var2 != null) {
                        ((wh5) p86Var2).m11526k(wn2.f38991i);
                    }
                }
                return dc9Var;
            case 16:
                ((hm2) obj2).f13003b.m2049e();
                return dc9Var;
            case 17:
                if (nn1Var instanceof lx2) {
                    lx2Var = (lx2) nn1Var;
                    int i = lx2Var.f20520n;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        lx2Var.f20520n = i - Integer.MIN_VALUE;
                    } else {
                        lx2Var = new lx2(this, nn1Var);
                    }
                } else {
                    lx2Var = new lx2(this, nn1Var);
                }
                Object obj3 = lx2Var.f20518l;
                int i2 = lx2Var.f20520n;
                if (i2 == 0) {
                    yy4.m12769w(obj3);
                    y47 y47Var = (y47) obj2;
                    Object obj4 = obj == null ? vv6.f37618A : obj;
                    lx2Var.f20520n = 1;
                    if (y47Var.f41303m.mo3251b(lx2Var, obj4) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (i2 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj3);
                }
                return dc9Var;
            case 18:
                z43 z43Var = (z43) obj;
                if (!z43Var.f42841d.isEmpty() || z43Var.f42842e != null || (numM5816w = jo7.m5816w(z43Var)) == null) {
                    return dc9Var;
                }
                Object objM10005d = ((e53) obj2).f7132b.m10005d(numM5816w.intValue(), false, nn1Var);
                return objM10005d == ap1Var ? objM10005d : dc9Var;
            case 19:
                ox5 ox5Var = (ox5) obj;
                ((x63) obj2).m11903c((j39) ox5Var.f26456i, (s96) ox5Var.f26457j, true);
                return dc9Var;
            case 20:
                t07 t07Var5 = (t07) obj;
                ya3 ya3Var = (ya3) obj2;
                t07 t07Var6 = ya3Var.f41605g;
                if (t07Var6 != null && !z14.m12812k(t07Var5, t07Var6)) {
                    ya3Var.m12560b();
                }
                return dc9Var;
            case 21:
                an4 an4Var = (an4) obj2;
                wm4 wm4VarM425u = an4Var.m425u();
                wm4 wm4Var = an4Var.f1102k;
                if (wm4Var != null && !wm4Var.equals(wm4VarM425u)) {
                    xf8 xf8Var3 = an4Var.f1098g;
                    if (xf8Var3 != null) {
                        xf8Var3.mo895i(null);
                    }
                    xf8 xf8Var4 = an4Var.f1099h;
                    if (xf8Var4 != null) {
                        xf8Var4.mo895i(null);
                    }
                    mg8 mg8Var7 = an4Var.f1097f;
                    xk4 xk4Var = new xk4(um4Var, b4 == true ? 1 : 0, 3);
                    mg8Var7.getClass();
                    mg8Var7.m7181m(null, xk4Var);
                    an4Var.m426v(wm4VarM425u);
                }
                return dc9Var;
            case 22:
                ((ic5) obj2).f14288k.m4325i(((Number) obj).floatValue());
                return dc9Var;
            case 23:
                return m101a((t07) obj, nn1Var);
            case 24:
                return m102b((String) obj, nn1Var);
            case 25:
                ((Boolean) obj).getClass();
                g66 g66Var = ((l86) obj2).f19321K0;
                if (g66Var != null) {
                    g66Var.m3944c();
                }
                return dc9Var;
            case 26:
                ai6 ai6Var = (ai6) obj2;
                em6 em6Var = ai6Var.f860b;
                ox5 ox5Var2 = em6Var.f7995m;
                if (ox5Var2 != null && !ox5Var2.equals(em6Var.m3027h())) {
                    em6Var.m3026g();
                }
                y24 y24Var = ai6Var.f861c;
                ox5 ox5Var3 = y24Var.f41204n;
                if (ox5Var3 != null && !ox5Var3.equals(y24Var.m12408j())) {
                    y24Var.m12407i();
                }
                return dc9Var;
            case 27:
                bj6 bj6Var = (bj6) obj2;
                bj6Var.m1208s();
                if (bj6Var.f2760x.f23882a != null) {
                    bj6Var.m1207r();
                }
                return dc9Var;
            case 28:
                t07 t07Var7 = (t07) obj;
                dw6 dw6Var = (dw6) obj2;
                if (!z14.m12812k(dw6Var.f6794i, t07Var7)) {
                    dw6Var.f6799n++;
                    xf8 xf8Var5 = dw6Var.f6800o;
                    if (xf8Var5 != null) {
                        xf8Var5.mo895i(null);
                    }
                    dw6Var.f6800o = null;
                    xf8 xf8Var6 = dw6Var.f6802q;
                    if (xf8Var6 != null) {
                        xf8Var6.mo895i(null);
                    }
                    dw6Var.f6802q = null;
                    dw6Var.f6794i = t07Var7;
                    dw6Var.f6796k = false;
                    dw6Var.f6797l = false;
                    dw6Var.f6798m = false;
                    mg8 mg8Var8 = dw6Var.f6792g;
                    wv6 wv6Var = new wv6();
                    mg8Var8.getClass();
                    mg8Var8.m7181m(null, wv6Var);
                    dw6Var.m2586e();
                }
                return dc9Var;
            default:
                t07 t07Var8 = (t07) obj;
                vx6 vx6Var = (vx6) obj2;
                sx6 sx6Var = vx6Var.f37793l;
                if (sx6Var != null && (!sx6Var.f33064a.equals(t07Var8))) {
                    vx6Var.m11154v();
                }
                return dc9Var;
        }
    }
}
