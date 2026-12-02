package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vp1 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37405i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f37406j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f37407k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f37408l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f37409m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f37410n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f37411o;

    public /* synthetic */ vp1(w73 w73Var, w73 w73Var2, y73 y73Var, ef5 ef5Var, ef5 ef5Var2, y73 y73Var2) {
        this.f37405i = (byte) 10;
        this.f37406j = w73Var;
        this.f37408l = w73Var2;
        this.f37411o = y73Var;
        this.f37407k = ef5Var;
        this.f37409m = ef5Var2;
        this.f37410n = y73Var2;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        boolean z;
        byte b = this.f37405i;
        boolean z2 = true;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f37410n;
        Object obj2 = this.f37409m;
        Object obj3 = this.f37407k;
        Object obj4 = this.f37411o;
        Object obj5 = this.f37406j;
        Object obj6 = this.f37408l;
        switch (b) {
            case 0:
                eq1 eq1Var = (eq1) obj6;
                ox5 ox5Var = (ox5) obj2;
                id0 id0Var = (id0) obj;
                y73 y73Var = (y73) obj4;
                w73 w73Var = (w73) obj5;
                String str = (String) ((ef5) obj3).getValue();
                if (str != null) {
                    eq1Var.f8193b.m2050f();
                    if (z14.m12812k(ox5Var, new ox5(id0Var.m5004m(), Long.valueOf(id0Var.m5005n())))) {
                        y73Var.mo37c(str);
                    } else {
                        w73Var.mo240b();
                    }
                }
                return dc9Var;
            case 1:
                ((w73) obj5).mo240b();
                ((y73) ((ef5) obj3).getValue()).mo37c(((vv8) obj6).m11142b().f37527k.toString());
                ((y73) ((ef5) obj4).getValue()).mo37c(((vv8) obj2).m11142b().f37527k.toString());
                ((w73) obj).mo240b();
                return dc9Var;
            case 2:
                e65.m2776G((zo1) obj6, null, null, new C0280hh((dk4) obj2, (um4) obj, (y73) obj4, (String) obj5, (ef5) obj3, (nn1) null, (byte) 11), 3);
                return dc9Var;
            case 3:
                hu3 hu3Var = (hu3) obj2;
                aw3 aw3Var = (aw3) obj;
                ef5 ef5Var = (ef5) obj3;
                ef5 ef5Var2 = (ef5) obj4;
                ef5 ef5Var3 = (ef5) obj5;
                if (((bu3) obj6) != null) {
                    hu3Var.m4711v();
                } else {
                    fy4.m3726L(aw3Var, ef5Var, ef5Var2, ef5Var3);
                }
                return dc9Var;
            case 4:
                s05.m9504c((hq5) obj3, (id0) obj, (jq5) obj6, (zo1) obj2, (rp5) obj4, (l86) obj5, null);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                l12 l12Var = (l12) obj6;
                zo1 zo1Var = (zo1) obj2;
                ef5 ef5Var4 = (ef5) obj3;
                ef5 ef5Var5 = (ef5) obj;
                m83 m83Var = (m83) obj4;
                w73 w73Var2 = (w73) obj5;
                if (!((Boolean) ef5Var4.getValue()).booleanValue() && !l12Var.f6847k.mo2590a()) {
                    cc6 cc6Var = (cc6) gc6.f10851a.get(((Number) l12Var.f6855s.getValue()).intValue());
                    ef5Var4.setValue(Boolean.TRUE);
                    ef5Var5.setValue(Boolean.FALSE);
                    e65.m2776G(zo1Var, null, null, new C0280hh(m83Var, cc6Var, w73Var2, ef5Var5, ef5Var4, (nn1) null, (byte) 17), 3);
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                bj6 bj6Var = (bj6) obj3;
                jk4 jk4Var = (jk4) obj6;
                C0897y5 c0897y5 = new C0897y5(obj2, (String) obj, (Object) jk4Var, (String) obj4, obj5, (nn1) null, (byte) 2);
                jk4Var.getClass();
                e65.m2776G(bj6Var.f2751o, null, null, new g01(bj6Var, null, jk4Var, null, c0897y5, null, (byte) 2), 3);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                gv7 gv7Var = (gv7) obj3;
                qw7 qw7Var = (qw7) obj6;
                lv7 lv7Var = (lv7) obj2;
                String str2 = (String) obj;
                Object[] objArr = (Object[]) obj5;
                if (gv7Var.f11850j != lv7Var) {
                    gv7Var.f11850j = lv7Var;
                    z = true;
                } else {
                    z = false;
                }
                if (z14.m12812k(gv7Var.f11851k, str2)) {
                    z2 = z;
                } else {
                    gv7Var.f11851k = str2;
                }
                gv7Var.f11849i = qw7Var;
                gv7Var.f11852l = obj4;
                gv7Var.f11853m = objArr;
                kv7 kv7Var = gv7Var.f11854n;
                if (kv7Var != null && z2) {
                    ((j05) kv7Var).m5399D();
                    gv7Var.f11854n = null;
                    gv7Var.m4305d();
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                c98 c98Var = (c98) obj6;
                w73 w73Var3 = (w73) obj5;
                if (j59.m5515i((bz0) obj2, (m83) obj, (ef5) obj3, (ef5) obj4) && ((d98) c98Var.f3936d.getValue()) != d98.f5742i) {
                    w73Var3.mo240b();
                }
                return dc9Var;
            case 9:
                ff1 ff1Var = (ff1) obj6;
                try {
                    j59.m5517k((w73) obj5, (y73) obj4, (ef5) obj3, (ef5) obj2, (y73) obj);
                    return dc9Var;
                } finally {
                    ff1Var.m889d0(dc9Var);
                }
            case 10:
                j59.m5517k((w73) obj6, (y73) obj4, (ef5) obj3, (ef5) obj2, (y73) obj);
                ((w73) obj5).mo240b();
                return dc9Var;
            default:
                ((bz0) obj6).m1383c(true, new c59((w73) obj5, (y73) obj4, (ef5) obj3, (ef5) obj2, (y73) obj, (byte) 1));
                return dc9Var;
        }
    }

    public /* synthetic */ vp1(l12 l12Var, zo1 zo1Var, ef5 ef5Var, ef5 ef5Var2, m83 m83Var, w73 w73Var) {
        this.f37405i = (byte) 5;
        this.f37408l = l12Var;
        this.f37409m = zo1Var;
        this.f37407k = ef5Var;
        this.f37410n = ef5Var2;
        this.f37411o = m83Var;
        this.f37406j = w73Var;
    }

    public /* synthetic */ vp1(zo1 zo1Var, dk4 dk4Var, um4 um4Var, y73 y73Var, String str, ef5 ef5Var) {
        this.f37405i = (byte) 2;
        this.f37408l = zo1Var;
        this.f37409m = dk4Var;
        this.f37410n = um4Var;
        this.f37411o = y73Var;
        this.f37406j = str;
        this.f37407k = ef5Var;
    }

    public /* synthetic */ vp1(w73 w73Var, vv8 vv8Var, vv8 vv8Var2, w73 w73Var2, ef5 ef5Var, ef5 ef5Var2) {
        this.f37405i = (byte) 1;
        this.f37406j = w73Var;
        this.f37408l = vv8Var;
        this.f37409m = vv8Var2;
        this.f37410n = w73Var2;
        this.f37407k = ef5Var;
        this.f37411o = ef5Var2;
    }

    public /* synthetic */ vp1(bu3 bu3Var, hu3 hu3Var, aw3 aw3Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3) {
        this.f37405i = (byte) 3;
        this.f37408l = bu3Var;
        this.f37409m = hu3Var;
        this.f37410n = aw3Var;
        this.f37407k = ef5Var;
        this.f37411o = ef5Var2;
        this.f37406j = ef5Var3;
    }

    public /* synthetic */ vp1(hq5 hq5Var, id0 id0Var, jq5 jq5Var, zo1 zo1Var, rp5 rp5Var, l86 l86Var) {
        this.f37405i = (byte) 4;
        this.f37407k = hq5Var;
        this.f37410n = id0Var;
        this.f37408l = jq5Var;
        this.f37409m = zo1Var;
        this.f37411o = rp5Var;
        this.f37406j = l86Var;
    }

    public /* synthetic */ vp1(c98 c98Var, w73 w73Var, bz0 bz0Var, m83 m83Var, ef5 ef5Var, ef5 ef5Var2) {
        this.f37405i = (byte) 8;
        this.f37408l = c98Var;
        this.f37406j = w73Var;
        this.f37409m = bz0Var;
        this.f37410n = m83Var;
        this.f37407k = ef5Var;
        this.f37411o = ef5Var2;
    }

    public /* synthetic */ vp1(Object obj, w73 w73Var, y73 y73Var, ef5 ef5Var, ef5 ef5Var2, y73 y73Var2, byte b) {
        this.f37405i = b;
        this.f37408l = obj;
        this.f37406j = w73Var;
        this.f37411o = y73Var;
        this.f37407k = ef5Var;
        this.f37409m = ef5Var2;
        this.f37410n = y73Var2;
    }

    public /* synthetic */ vp1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.f37405i = b;
        this.f37407k = obj;
        this.f37408l = obj2;
        this.f37409m = obj3;
        this.f37410n = obj4;
        this.f37411o = obj5;
        this.f37406j = obj6;
    }
}
