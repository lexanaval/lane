package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uj2 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35757i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f35758j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f35759k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f35760l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f35761m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f35762n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f35763o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f35764p;

    public /* synthetic */ uj2(ke5 ke5Var, zh1 zh1Var, y73 y73Var, y73 y73Var2, y73 y73Var3, jg8 jg8Var, ef5 ef5Var) {
        this.f35757i = (byte) 3;
        this.f35758j = ke5Var;
        this.f35760l = zh1Var;
        this.f35761m = y73Var;
        this.f35762n = y73Var2;
        this.f35763o = y73Var3;
        this.f35764p = jg8Var;
        this.f35759k = ef5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        int i;
        float f;
        byte b;
        int i2;
        int i3;
        gk4 gk4Var;
        List list;
        int i4;
        byte b2 = this.f35757i;
        byte b3 = 11;
        byte b4 = 6;
        dc9 dc9Var = dc9.f5870a;
        byte b5 = 1;
        Object obj2 = this.f35764p;
        Object obj3 = this.f35763o;
        Object obj4 = this.f35759k;
        Object obj5 = this.f35762n;
        Object obj6 = this.f35761m;
        Object obj7 = this.f35760l;
        Object obj8 = this.f35758j;
        switch (b2) {
            case 0:
                rt6 rt6Var = (rt6) obj8;
                ef5 ef5Var = (ef5) obj4;
                ef5 ef5Var2 = (ef5) obj7;
                dp2 dp2Var = (dp2) obj3;
                hy5 hy5Var = (hy5) obj2;
                ef5 ef5Var3 = (ef5) obj6;
                ef5 ef5Var4 = (ef5) obj5;
                long j = ((nq5) obj).f24231a;
                int i5 = (int) (j & 4294967295L);
                if (Float.intBitsToFloat(i5) < ((int) (((fp8) rt6Var).f9783G & 4294967295L)) * 0.095f && Float.intBitsToFloat((int) (j >> 32)) > ((int) (((fp8) rt6Var).f9783G >> 32)) * 0.81f) {
                    ((w73) ef5Var.getValue()).mo240b();
                } else if (!((Boolean) ef5Var2.getValue()).booleanValue()) {
                    fp8 fp8Var = (fp8) rt6Var;
                    if (Float.intBitsToFloat(i5) > ((int) (fp8Var.f9783G & 4294967295L)) * 0.9f && Float.intBitsToFloat((int) (j >> 32)) < ((int) (fp8Var.f9783G >> 32)) * 0.25f) {
                        ef5Var3.setValue(Boolean.valueOf(!((Boolean) ef5Var3.getValue()).booleanValue()));
                    } else if (Float.intBitsToFloat((int) (j >> 32)) < ((int) (fp8Var.f9783G >> 32)) * 0.28f) {
                        r00.m9083e(dp2Var, hy5Var, ef5Var3, ef5Var4, -1);
                    } else {
                        r00.m9083e(dp2Var, hy5Var, ef5Var3, ef5Var4, 1);
                    }
                } else if (Float.intBitsToFloat((int) (j >> 32)) < ((int) (((fp8) rt6Var).f9783G >> 32)) * 0.28f) {
                    r00.m9083e(dp2Var, hy5Var, ef5Var3, ef5Var4, -1);
                }
                return dc9Var;
            case 1:
                z24 z24Var = (z24) obj8;
                ArrayList arrayList = (ArrayList) obj4;
                w73 w73Var = (w73) obj7;
                w73 w73Var2 = (w73) obj6;
                w73 w73Var3 = (w73) obj5;
                y73 y73Var = (y73) obj3;
                y73 y73Var2 = (y73) obj2;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                String str = z24Var.f42752m;
                if (str != null) {
                    i = 2;
                    mi4.m7188S(mi4Var, "error", new bh1(-1707679121, true, new C0645rc((Object) str, (Object) w73Var, (Object) z24Var, (byte) 19)), 2);
                } else {
                    i = 2;
                }
                String str2 = z24Var.f42761v;
                if (str2 != null) {
                    mi4.m7188S(mi4Var, "link-error", new bh1(-507076634, true, new um0(str2, w73Var2, (byte) 5)), i);
                }
                String str3 = z24Var.f42758s;
                if (str3 != null) {
                    mi4.m7188S(mi4Var, "cancel-error", new bh1(310818727, true, new um0(str3, w73Var3, (byte) 6)), i);
                }
                if (z24Var.f42748i) {
                    mi4.m7188S(mi4Var, "loading", a25.f66b, i);
                } else if (arrayList.isEmpty() && str == null) {
                    mi4.m7188S(mi4Var, "empty", new bh1(-1316736621, true, new r24(z24Var, (byte) 3)), i);
                }
                mi4Var.m7191T(arrayList.size(), new ov3(new cn3((byte) 29), arrayList, b5), new ov3(new q24((byte) 0), arrayList, (byte) 2), new bh1(802480018, true, new go0(arrayList, z24Var, y73Var, y73Var2, (byte) 2)));
                if (z24Var.f42749j) {
                    mi4.m7188S(mi4Var, "loading-more", a25.f67c, 2);
                }
                String str4 = z24Var.f42753n;
                if (str4 != null) {
                    if (str != null) {
                        str4 = null;
                    }
                    if (str4 != null) {
                        mi4.m7188S(mi4Var, "more-error", new bh1(1128714088, true, new um0(str4, w73Var, (byte) 4)), 2);
                    }
                }
                return dc9Var;
            case 2:
                AbstractC0704sy abstractC0704sy = (AbstractC0704sy) obj;
                abstractC0704sy.getClass();
                fy4.m3724J((xi5) obj8, (ef5) obj4, (ef5) obj7, (ef5) obj6, (ef5) obj5, (C0715t8) obj3, (ef5) obj2, abstractC0704sy);
                return dc9Var;
            case 3:
                ke5 ke5Var = (ke5) obj8;
                zh1 zh1Var = (zh1) obj7;
                y73 y73Var3 = (y73) obj6;
                y73 y73Var4 = (y73) obj5;
                y73 y73Var5 = (y73) obj3;
                ef5 ef5Var5 = (ef5) obj4;
                InterfaceC0180es interfaceC0180es = (InterfaceC0180es) obj;
                if (!((List) ((jg8) obj2).getValue()).contains(interfaceC0180es.mo6382b())) {
                    return iz1.m5348R(tp2.f34482b, ks2.f18529b);
                }
                String str5 = ((bi5) interfaceC0180es.mo6382b()).f2695n;
                int iM6212b = ke5Var.m6212b(str5);
                if (iM6212b >= 0) {
                    f = ke5Var.f17722c[iM6212b];
                } else {
                    ke5Var.m6214d(str5, 0.0f);
                    f = 0.0f;
                }
                if (!((bi5) interfaceC0180es.mo6383d()).f2695n.equals(((bi5) interfaceC0180es.mo6382b()).f2695n)) {
                    f = (((Boolean) zh1Var.f43382c.getValue()).booleanValue() || ((Boolean) ef5Var5.getValue()).booleanValue()) ? f - 1.0f : f + 1.0f;
                }
                ke5Var.m6214d(((bi5) interfaceC0180es.mo6383d()).f2695n, f);
                return new vm1((tp2) y73Var3.mo37c(interfaceC0180es), (ks2) y73Var4.mo37c(interfaceC0180es), f, (rb8) y73Var5.mo37c(interfaceC0180es));
            case 4:
                fo5 fo5Var = (fo5) obj8;
                w73 w73Var4 = (w73) obj4;
                f98 f98Var = (f98) obj7;
                w73 w73Var5 = (w73) obj6;
                y73 y73Var6 = (y73) obj5;
                y73 y73Var7 = (y73) obj3;
                y73 y73Var8 = (y73) obj2;
                mi4 mi4Var2 = (mi4) obj;
                mi4Var2.getClass();
                uk5 uk5Var = fo5Var.f9717i;
                uk5 uk5Var2 = fo5Var.f9714f;
                List list2 = fo5Var.f9710b;
                if (uk5Var != null) {
                    mi4Var2.m7190R("mark-all-error", "status", new bh1(339055364, true, new sq4(uk5Var, w73Var4, (byte) 4)));
                }
                if (!list2.isEmpty()) {
                    if (uk5Var2 != null) {
                        mi4Var2.m7190R("notifications-refresh-error", "status", new bh1(-349842976, true, new sq4(uk5Var2, w73Var5, (byte) 2)));
                    }
                    mi4Var2.m7191T(list2.size(), new ov3(new wl5((byte) 6), list2, (byte) 10), new ov3(new wl5((byte) 7), list2, b3), new bh1(802480018, true, new go0(list2, y73Var6, y73Var7, y73Var8, (byte) 4)));
                    if (fo5Var.f9712d) {
                        b = 3;
                        mi4Var2.m7190R("notifications-loading-more", "loading", new bh1(-1095955762, true, new hi3(f98Var, b)));
                    } else {
                        b = 3;
                    }
                    uk5 uk5Var3 = fo5Var.f9715g;
                    if (uk5Var3 != null) {
                        mi4Var2.m7190R("notifications-more-error", "status", new bh1(-1850180407, true, new sq4(uk5Var3, w73Var5, b)));
                    }
                } else if (fo5Var.f9711c) {
                    mi4Var2.m7190R("notifications-loading", "loading", new bh1(1683431162, true, new hi3(f98Var, (byte) 4)));
                } else if (uk5Var2 != null) {
                    mi4Var2.m7190R("notifications-error", "status", new bh1(1879925233, true, new C0821w3(fo5Var, w73Var5, (byte) 18)));
                } else {
                    mi4Var2.m7190R("notifications-empty", "status", new bh1(-2010662319, true, new C0867xc((Object) fo5Var, (byte) 18)));
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                fm6 fm6Var = (fm6) obj8;
                Boolean bool = (Boolean) obj6;
                y73 y73Var9 = (y73) obj5;
                w73 w73Var6 = (w73) obj3;
                y73 y73Var10 = (y73) obj2;
                ef5 ef5Var6 = (ef5) obj4;
                ef5 ef5Var7 = (ef5) obj7;
                mi4 mi4Var3 = (mi4) obj;
                mi4Var3.getClass();
                mi4.m7188S(mi4Var3, "heading", kf2.f17756h, 2);
                List list3 = fm6Var.f9604d;
                List list4 = fm6Var.f9612l;
                if (list3.isEmpty()) {
                    i2 = 2;
                } else {
                    i2 = 2;
                    mi4.m7188S(mi4Var3, "members-overview", new bh1(1611418757, true, new C0867xc((Object) fm6Var, (byte) 20)), 2);
                }
                if (bool != null) {
                    mi4.m7188S(mi4Var3, "invite-policy", new bh1(-913796178, true, new C0645rc((Object) bool, (Object) fm6Var, (Object) y73Var9, (byte) 24)), i2);
                }
                String str6 = fm6Var.f9608h;
                if (str6 != null) {
                    mi4.m7188S(mi4Var3, "error", new bh1(-192945696, true, new C0645rc((Object) str6, (Object) w73Var6, (Object) fm6Var, (byte) 25)), i2);
                }
                if (fm6Var.f9605e && list3.isEmpty()) {
                    mi4.m7188S(mi4Var3, "loading", kf2.f17757i, i2);
                }
                if (!list3.isEmpty()) {
                    mi4.m7188S(mi4Var3, "divider", kf2.f17758j, i2);
                }
                mi4Var3.m7191T(list3.size(), new ov3(new lk6((byte) 4), list3, (byte) 22), new ov3(new lk6((byte) 5), list3, (byte) 23), new bh1(802480018, true, new dm6(list3, fm6Var, y73Var10, ef5Var6, (byte) 0)));
                String str7 = fm6Var.f9614n;
                if (str7 != null) {
                    i3 = 2;
                    mi4.m7188S(mi4Var3, "pending-error", new bh1(258752073, true, new um0(str7, w73Var6, (byte) 7)), 2);
                } else {
                    i3 = 2;
                }
                if (!list4.isEmpty()) {
                    mi4.m7188S(mi4Var3, "pending-heading", kf2.f17759k, i3);
                    mi4Var3.m7191T(list4.size(), new ov3(new lk6(b4), list4, (byte) 24), new ov3(new lk6((byte) 7), list4, (byte) 25), new bh1(802480018, true, new dm6(list4, fm6Var, y73Var10, ef5Var7, (byte) 1)));
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ms6 ms6Var = (ms6) obj8;
                String str8 = (String) obj6;
                String str9 = (String) obj5;
                id0 id0Var = (id0) obj3;
                y73 y73Var11 = (y73) obj2;
                String str10 = (String) obj;
                str10.getClass();
                t07 t07Var = (t07) ((ef5) obj4).getValue();
                jk4 jk4Var = ((fs6) ((ef5) obj7).getValue()).f9923a;
                String str11 = jk4Var != null ? jk4Var.f16353c : null;
                if (str11 == null) {
                    str11 = "";
                }
                sr0 sr0Var = new sr0(t07Var, id0Var, y73Var11, nl8.m7654p0(str11) ? str9 : str11, str8, ms6Var, (byte) 12);
                vm6 vm6Var = ms6Var.f22711d;
                str8.getClass();
                fs6 fs6Var = (fs6) ms6Var.f22710c.f9882m.f32186i.getValue();
                jk4 jk4Var2 = fs6Var.f9923a;
                if (jk4Var2 != null && (gk4Var = jk4Var2.f16366p) != null && gk4Var.f11323a) {
                    ms6Var.m7328w(fs6Var);
                    hm6 hm6VarM11081d = vm6Var.m11081d(str8, str10);
                    if (hm6VarM11081d != null) {
                        qh5 qh5Var = new qh5((Object) sr0Var, (Object) hm6VarM11081d.f13012a, (byte) 26);
                        mg8 mg8Var = vm6Var.f37290e;
                        sm6 sm6VarM11080c = vm6Var.m11080c(str8);
                        if (sm6VarM11080c != null) {
                            xm6 xm6Var = (xm6) mg8Var.getValue();
                            if (!xm6Var.f40603c && xm6Var.f40605e == null && ((list = vm6Var.f37298m) == null || !list.isEmpty())) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    if (z14.m12812k(((hm6) it.next()).f13012a.f15651a, str10)) {
                                        if (!vm6Var.m11079b(str10)) {
                                            while (true) {
                                                Object value = mg8Var.getValue();
                                                String str12 = str10;
                                                if (mg8Var.m7179k(value, xm6.m12239a((xm6) value, null, false, false, str12, false, false, false, 207))) {
                                                    vm6Var.f37301p = e65.m2776G(vm6Var.f37286a, null, null, new C0349je(vm6Var, str8, str12, sm6VarM11080c, qh5Var, (nn1) null), 3);
                                                } else {
                                                    str10 = str12;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return dc9Var;
            default:
                kp9 kp9Var = (kp9) obj8;
                w73 w73Var7 = (w73) obj6;
                y73 y73Var12 = (y73) obj5;
                ef5 ef5Var8 = (ef5) obj4;
                w73 w73Var8 = (w73) obj3;
                w73 w73Var9 = (w73) obj2;
                mi4 mi4Var4 = (mi4) obj;
                mi4Var4.getClass();
                mi4.m7188S(mi4Var4, "intro", new bh1(-773314784, true, new on8(kp9Var, b4)), 2);
                mi4.m7188S(mi4Var4, "sort", new bh1(-1843834473, true, new t87(kp9Var, (y73) obj7, b3)), 2);
                boolean z = kp9Var.f18444e;
                uk5 uk5Var4 = kp9Var.f18448i;
                List list5 = kp9Var.f18440a;
                if (z) {
                    wo9 wo9Var = kp9Var.f18441b;
                    if (wo9Var != null) {
                        mi4.m7188S(mi4Var4, "my-wish", new bh1(-1674950442, true, new t87(wo9Var, w73Var7, (byte) 10)), 2);
                    }
                    mi4Var4.m7191T(list5.size(), new m67(new gp9((byte) 0), list5, (byte) 19), new m67(new gp9(b5), list5, (byte) 20), new bh1(802480018, true, new am0(list5, y73Var12, ef5Var8, (byte) 9)));
                    if (list5.isEmpty() && uk5Var4 == null) {
                        i4 = 2;
                        mi4.m7188S(mi4Var4, "empty", b04.f1917o, 2);
                    } else {
                        i4 = 2;
                    }
                } else {
                    i4 = 2;
                }
                if (uk5Var4 != null) {
                    mi4.m7188S(mi4Var4, "error", new bh1(-580833678, true, new e47(kp9Var, w73Var8, w73Var9, (byte) 5)), i4);
                } else if (!kp9Var.f18444e || kp9Var.f18447h || kp9Var.f18446g) {
                    mi4.m7188S(mi4Var4, "next-page", b04.f1919q, 2);
                }
                return dc9Var;
        }
    }

    public /* synthetic */ uj2(fm6 fm6Var, Boolean bool, y73 y73Var, w73 w73Var, y73 y73Var2, ef5 ef5Var, ef5 ef5Var2) {
        this.f35757i = (byte) 5;
        this.f35758j = fm6Var;
        this.f35761m = bool;
        this.f35762n = y73Var;
        this.f35763o = w73Var;
        this.f35764p = y73Var2;
        this.f35759k = ef5Var;
        this.f35760l = ef5Var2;
    }

    public /* synthetic */ uj2(ms6 ms6Var, String str, ef5 ef5Var, ef5 ef5Var2, String str2, id0 id0Var, y73 y73Var) {
        this.f35757i = (byte) 6;
        this.f35758j = ms6Var;
        this.f35761m = str;
        this.f35759k = ef5Var;
        this.f35760l = ef5Var2;
        this.f35762n = str2;
        this.f35763o = id0Var;
        this.f35764p = y73Var;
    }

    public /* synthetic */ uj2(rt6 rt6Var, ef5 ef5Var, ef5 ef5Var2, dp2 dp2Var, hy5 hy5Var, ef5 ef5Var3, ef5 ef5Var4) {
        this.f35757i = (byte) 0;
        this.f35758j = rt6Var;
        this.f35759k = ef5Var;
        this.f35760l = ef5Var2;
        this.f35763o = dp2Var;
        this.f35764p = hy5Var;
        this.f35761m = ef5Var3;
        this.f35762n = ef5Var4;
    }

    public /* synthetic */ uj2(kp9 kp9Var, y73 y73Var, w73 w73Var, y73 y73Var2, ef5 ef5Var, w73 w73Var2, w73 w73Var3) {
        this.f35757i = (byte) 7;
        this.f35758j = kp9Var;
        this.f35760l = y73Var;
        this.f35761m = w73Var;
        this.f35762n = y73Var2;
        this.f35759k = ef5Var;
        this.f35763o = w73Var2;
        this.f35764p = w73Var3;
    }

    public /* synthetic */ uj2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.f35757i = b;
        this.f35758j = obj;
        this.f35759k = obj2;
        this.f35760l = obj3;
        this.f35761m = obj4;
        this.f35762n = obj5;
        this.f35763o = obj6;
        this.f35764p = obj7;
    }
}
