package p000;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rj2 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30630i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f30631j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f30632k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f30633l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f30634m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f30635n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f30636o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f30637p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f30638q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f30639r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f30640s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f30641t;

    public /* synthetic */ rj2(fr4 fr4Var, List list, float f, f98 f98Var, w73 w73Var, List list2, Set set, ef5 ef5Var, y73 y73Var, y73 y73Var2, w73 w73Var2) {
        this.f30633l = fr4Var;
        this.f30634m = list;
        this.f30631j = f;
        this.f30635n = f98Var;
        this.f30636o = w73Var;
        this.f30637p = list2;
        this.f30638q = set;
        this.f30632k = ef5Var;
        this.f30639r = y73Var;
        this.f30640s = y73Var2;
        this.f30641t = w73Var2;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0282 A[DONT_INVERT, PHI: r1
  0x0282: PHI (r1v7 float) = (r1v6 float), (r1v18 float) binds: [B:52:0x0244, B:63:0x0280] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0284  */
    /* JADX WARN: Code duplicated, block: B:68:0x0298  */
    /* JADX WARN: Code duplicated, block: B:70:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:76:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:79:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:82:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x02e3  */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v20 */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        double d;
        double dMax;
        Iterator it;
        lf1 lf1Var;
        boolean z;
        double dM2436b;
        float fFloatValue;
        double dFloatValue;
        double d2;
        ?? r14;
        byte b = this.f30630i;
        Object obj2 = this.f30641t;
        Object obj3 = this.f30640s;
        Object obj4 = this.f30639r;
        Object obj5 = this.f30638q;
        Object obj6 = this.f30637p;
        Object obj7 = this.f30636o;
        Object obj8 = this.f30635n;
        float f = this.f30631j;
        Object obj9 = this.f30634m;
        Object obj10 = this.f30633l;
        byte b2 = 1;
        switch (b) {
            case 0:
                bk7 bk7Var = (bk7) obj10;
                dp2 dp2Var = (dp2) obj9;
                lf1 lf1Var2 = (lf1) obj8;
                zj7 zj7Var = (zj7) obj7;
                hy5 hy5Var = (hy5) obj6;
                ef5 ef5Var = (ef5) obj5;
                ef5 ef5Var2 = (ef5) obj4;
                ef5 ef5Var3 = (ef5) obj3;
                ef5 ef5Var4 = (ef5) obj2;
                long jLongValue = ((Long) obj).longValue();
                long j = jLongValue - bk7Var.f2804i;
                if (j < 0) {
                    j = 0;
                }
                float f2 = j / 1000000.0f;
                bk7Var.f2804i = jLongValue;
                boolean zM9081d = r00.m9081d(this.f30632k);
                dp2Var.getClass();
                if (f2 < 0.0f) {
                    f2 = 0.0f;
                }
                if (dp2Var.f6482h) {
                    float fM2435a = dp2Var.m2435a() - dp2Var.f6481g;
                    float fMin = Math.min(f2, fM2435a >= 0.0f ? fM2435a : 0.0f);
                    float f3 = dp2Var.f6481g + fMin;
                    float fM2435a2 = dp2Var.m2435a();
                    if (f3 > fM2435a2) {
                        f3 = fM2435a2;
                    }
                    dp2Var.f6481g = f3;
                    f2 -= fMin;
                    if (f3 >= dp2Var.m2435a()) {
                        float f4 = dp2Var.f6480f;
                        dp2Var.f6478d = f4;
                        dp2Var.f6486l++;
                        dp2Var.f6477c = f4;
                        dp2Var.f6482h = false;
                    }
                    if (dp2Var.f6482h) {
                        z = true;
                    } else if (zM9081d) {
                        z = true;
                    } else {
                        b0a b0aVar = dp2Var.f6484j;
                        d = dp2Var.f6477c;
                        dMax = ((double) f2) + d;
                        it = ((List) b0aVar.f1944i).iterator();
                        while (it.hasNext()) {
                            d99 d99Var = (d99) it.next();
                            fFloatValue = ((Number) d99Var.f5747j).floatValue();
                            Iterator it2 = it;
                            dFloatValue = ((Number) d99Var.f5748k).floatValue();
                            if (d < dFloatValue) {
                                d2 = fFloatValue;
                                if (dMax >= d2) {
                                    dMax += dFloatValue - Math.max(d2, d);
                                }
                            }
                            it = it2;
                        }
                        lf1Var = dp2Var.f6476b;
                        if (lf1Var != null) {
                            z = true;
                            if (!lf1Var.m6794b()) {
                            }
                            dp2Var.f6477c = dMax;
                            dp2Var.f6478d = (float) dMax;
                        } else {
                            z = true;
                        }
                        dM2436b = dp2Var.m2436b();
                        if (dMax > dM2436b) {
                            dMax = dM2436b;
                        }
                        dp2Var.f6477c = dMax;
                        dp2Var.f6478d = (float) dMax;
                    }
                } else if (zM9081d) {
                    b0a b0aVar2 = dp2Var.f6484j;
                    d = dp2Var.f6477c;
                    dMax = ((double) f2) + d;
                    it = ((List) b0aVar2.f1944i).iterator();
                    while (it.hasNext()) {
                        d99 d99Var2 = (d99) it.next();
                        fFloatValue = ((Number) d99Var2.f5747j).floatValue();
                        Iterator it3 = it;
                        dFloatValue = ((Number) d99Var2.f5748k).floatValue();
                        if (d < dFloatValue) {
                            d2 = fFloatValue;
                            if (dMax >= d2) {
                                dMax += dFloatValue - Math.max(d2, d);
                            }
                        }
                        it = it3;
                    }
                    lf1Var = dp2Var.f6476b;
                    if (lf1Var != null) {
                        z = true;
                        if (!lf1Var.m6794b()) {
                        }
                        dp2Var.f6477c = dMax;
                        dp2Var.f6478d = (float) dMax;
                    } else {
                        z = true;
                    }
                    dM2436b = dp2Var.m2436b();
                    if (dMax > dM2436b) {
                        dMax = dM2436b;
                    }
                    dp2Var.f6477c = dMax;
                    dp2Var.f6478d = (float) dMax;
                } else {
                    z = true;
                }
                ef5Var.setValue(Boolean.valueOf(dp2Var.f6482h));
                ef5Var2.setValue(Boolean.valueOf(dp2Var.f6478d >= lf1Var2.f19666d ? z : false));
                boolean z2 = (((Boolean) ef5Var.getValue()).booleanValue() || dp2Var.f6478d < f) ? false : z;
                if (z2 != ((Boolean) ef5Var3.getValue()).booleanValue() || (!z2 && Math.abs(dp2Var.f6478d - zj7Var.f43474i) >= 3000.0f)) {
                    ef5Var3.setValue(Boolean.valueOf(z2));
                    r00.m9079c(dp2Var, ef5Var4, ef5Var3);
                    zj7Var.f43474i = dp2Var.f6478d;
                }
                int iM4727h = hy5Var.m4727h();
                hy5Var.m4728i(iM4727h + 1);
                return Integer.valueOf(iM4727h);
            default:
                fr4 fr4Var = (fr4) obj10;
                List list = (List) obj9;
                f98 f98Var = (f98) obj8;
                w73 w73Var = (w73) obj7;
                List list2 = (List) obj6;
                Set set = (Set) obj5;
                y73 y73Var = (y73) obj4;
                y73 y73Var2 = (y73) obj3;
                w73 w73Var2 = (w73) obj2;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                mi4Var.m7190R("history-heading", "heading", new bh1(2091147253, true, new y50(f, (byte) 2)));
                List list3 = fr4Var.f9846a;
                uk5 uk5Var = fr4Var.f9853h;
                boolean z3 = fr4Var.f9849d;
                uk5 uk5Var2 = fr4Var.f9852g;
                if (!list3.isEmpty()) {
                    if (uk5Var2 != null) {
                        mi4Var.m7190R("history-refresh-error", "status", new bh1(1894109864, true, new sq4(uk5Var2, w73Var, (byte) 0)));
                    }
                    Iterator it4 = list.iterator();
                    final int i = 0;
                    while (it4.hasNext()) {
                        Object next = it4.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            zl5.m13018R();
                            throw null;
                        }
                        final bq4 bq4Var = (bq4) next;
                        Iterator it5 = it4;
                        uk5 uk5Var3 = uk5Var2;
                        w73 w73Var3 = w73Var2;
                        mi4Var.m7190R("history-day:" + bq4Var.f3121a, "day", new bh1(-274700337, true, new n83() { // from class: tq4
                            @Override // p000.n83
                            /* JADX INFO: renamed from: g */
                            public final Object mo25g(Object obj11, Object obj12, Object obj13) {
                                k93 k93Var = (k93) obj12;
                                int iIntValue = ((Integer) obj13).intValue();
                                ((pg4) obj11).getClass();
                                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
                                    int iHashCode = Long.hashCode(k93Var.f17470T);
                                    n16 n16VarM6082l = k93Var.m6082l();
                                    lb5 lb5Var = lb5.f19503i;
                                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, lb5Var);
                                    ni1.f23866d.getClass();
                                    k93Var.m6071f0();
                                    if (k93Var.f17469S) {
                                        k93Var.m6080k(te4.f33812a0);
                                    } else {
                                        k93Var.m6089o0();
                                    }
                                    tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
                                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                                    tt4.m10369D(k93Var);
                                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                                    if (i > 0) {
                                        tc5.m10179v(k93Var, -1604535583, lb5Var, 14.0f, k93Var);
                                        fy5.m3815d(null, 0.5f, bc1.m1005c(0.09f, bc1.f2451e), k93Var, 432, 1);
                                        wv8.m11689h(lb5Var, 24.0f, k93Var, false);
                                    } else {
                                        k93Var.m6065c0(-1604262659);
                                        k93Var.m6090p(false);
                                    }
                                    String str = bq4Var.f3122b;
                                    long j2 = ar4.f1533b;
                                    q03 q03VarM1997D = cp4.m1997D(k93Var);
                                    byte b3 = 17;
                                    long jM8959o = qu4.m8959o(17);
                                    long jM8959o2 = qu4.m8959o(24);
                                    Object objM6051Q = k93Var.m6051Q();
                                    if (objM6051Q == ti1.f33974a) {
                                        objM6051Q = new ui4(b3);
                                        k93Var.m6083l0(objM6051Q);
                                    }
                                    pw8.m8565b(str, e38.m2744b(lb5Var, false, (y73) objM6051Q), j2, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                                    wv8.m11689h(lb5Var, 12.0f, k93Var, true);
                                } else {
                                    k93Var.m6056W();
                                }
                                return dc9.f5870a;
                            }
                        }));
                        Iterator it6 = ((Iterable) list2.get(i)).iterator();
                        while (it6.hasNext()) {
                            br4 br4Var = (br4) it6.next();
                            boolean zContains = set.contains(br4Var.m1311a());
                            String strM557h = ar4.m557h(br4Var.m1311a());
                            Iterator it7 = it6;
                            boolean z4 = z3;
                            uk5 uk5Var4 = uk5Var3;
                            dk2 dk2Var = new dk2((byte) 4, (Object) br4Var, (Object) this.f30632k, (Object) y73Var, (Object) y73Var2, zContains);
                            y73 y73Var3 = y73Var;
                            y73 y73Var4 = y73Var2;
                            Set set2 = set;
                            List list4 = list2;
                            mi4Var.m7190R(strM557h, "history-track", new bh1(-675215705, true, dk2Var));
                            if (zContains) {
                                List listM12053d0 = xb1.m12053d0(br4Var.f3176a, 1);
                                mi4Var.m7191T(listM12053d0.size(), new ov3(new ui4((byte) 14), listM12053d0, (byte) 8), new ov3(new ui4((byte) 15), listM12053d0, (byte) 9), new bh1(802480018, true, new ti3(listM12053d0, y73Var3, y73Var4, (byte) 1)));
                            }
                            set = set2;
                            list2 = list4;
                            y73Var = y73Var3;
                            it6 = it7;
                            y73Var2 = y73Var4;
                            z3 = z4;
                            uk5Var3 = uk5Var4;
                        }
                        i = i2;
                        it4 = it5;
                        w73Var2 = w73Var3;
                        uk5Var2 = uk5Var3;
                        z3 = z3;
                    }
                    w73 w73Var4 = w73Var2;
                    uk5 uk5Var5 = uk5Var2;
                    boolean z5 = z3;
                    if (z5) {
                        r14 = 1;
                        mi4Var.m7190R("history-loading-more", "loading", new bh1(-1788357866, true, new hi3(f98Var, (byte) 2)));
                    } else {
                        r14 = 1;
                    }
                    if (uk5Var != null) {
                        mi4Var.m7190R("history-more-error", "status", new bh1(-1388662319, r14, new sq4(uk5Var, w73Var, r14)));
                    }
                    if (fr4Var.f9850e && !z5 && uk5Var == null && uk5Var5 == null) {
                        mi4Var.m7190R("history-load-more", "status", new bh1(-1187098945, true, new C0756uc(w73Var4, (byte) 14)));
                    }
                } else if (fr4Var.f9847b) {
                    mi4Var.m7190R("history-loading", "loading", new bh1(-1617614270, true, new hi3(f98Var, b2)));
                } else if (uk5Var2 != null) {
                    mi4Var.m7190R("history-error", "status", new bh1(954429689, true, new C0821w3(fr4Var, w73Var, (byte) 16)));
                } else {
                    mi4Var.m7190R("history-empty", "status", vv6.f37656g);
                }
                return dc9.f5870a;
        }
    }

    public /* synthetic */ rj2(bk7 bk7Var, dp2 dp2Var, lf1 lf1Var, float f, zj7 zj7Var, hy5 hy5Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5) {
        this.f30633l = bk7Var;
        this.f30634m = dp2Var;
        this.f30635n = lf1Var;
        this.f30631j = f;
        this.f30636o = zj7Var;
        this.f30637p = hy5Var;
        this.f30632k = ef5Var;
        this.f30638q = ef5Var2;
        this.f30639r = ef5Var3;
        this.f30640s = ef5Var4;
        this.f30641t = ef5Var5;
    }
}
