package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kk2 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18112i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f18113j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f18114k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f18115l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f18116m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f18117n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f18118o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f18119p;

    public /* synthetic */ kk2(boolean z, Object obj, Object obj2, Object obj3, Object obj4, w73 w73Var, Object obj5, byte b) {
        this.f18112i = b;
        this.f18113j = z;
        this.f18115l = obj;
        this.f18116m = obj2;
        this.f18117n = obj3;
        this.f18118o = obj4;
        this.f18114k = w73Var;
        this.f18119p = obj5;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        dc9 dc9Var;
        if2 if2Var;
        final byte b;
        final Map map;
        final ak2 ak2Var;
        boolean z;
        byte b2 = this.f18112i;
        dc9 dc9Var2 = dc9.f5870a;
        byte b3 = 21;
        Object obj2 = this.f18119p;
        w73 w73Var = this.f18114k;
        Object obj3 = this.f18118o;
        Object obj4 = this.f18117n;
        Object obj5 = this.f18116m;
        Object obj6 = this.f18115l;
        switch (b2) {
            case 0:
                sh2 sh2Var = (sh2) obj6;
                jj2 jj2Var = (jj2) obj5;
                final fh2 fh2Var = (fh2) obj4;
                oi8 oi8Var = (oi8) obj3;
                ef5 ef5Var = (ef5) obj2;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                final byte b4 = 1;
                mi4.m7188S(mi4Var, "intro", new bh1(1322793253, true, new C0645rc((Object) sh2Var, (Object) w73Var, (Object) oi8Var, (byte) 12)), 2);
                final byte b5 = 0;
                boolean z2 = this.f18113j;
                if (z2) {
                    mi4.m7188S(mi4Var, "listening", new bh1(1636009920, true, new n83() { // from class: hk2
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj7, Object obj8, Object obj9) {
                            byte b6 = b5;
                            dc9 dc9Var3 = dc9.f5870a;
                            fh2 fh2Var2 = fh2Var;
                            k93 k93Var = (k93) obj8;
                            int iIntValue = ((Integer) obj9).intValue();
                            ((pg4) obj7).getClass();
                            int i = iIntValue & 17;
                            switch (b6) {
                                case 0:
                                    if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                                        k93Var.m6056W();
                                    } else {
                                        sk2.m9876b(fh2Var2, ni0.m7533T(ob8.m7962f(lb5.f19503i, 1.0f), 0.0f, 30.0f, 0.0f, 22.0f, 5), k93Var, 48);
                                    }
                                    break;
                                case 1:
                                    if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                                        k93Var.m6056W();
                                    } else {
                                        ak2 ak2Var2 = fh2Var2.f9422b;
                                        zj2 zj2Var = ak2.Companion;
                                        sk2.m9877c(ak2Var2, k93Var, 0);
                                    }
                                    break;
                                default:
                                    if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                                        k93Var.m6056W();
                                    } else {
                                        sk2.m9879e(fh2Var2, null, k93Var, 0);
                                    }
                                    break;
                            }
                            return dc9Var3;
                        }
                    }), 2);
                } else if (!sh2Var.f32276f.f33884c) {
                    mi4.m7188S(mi4Var, "period", new bh1(-1090309335, true, new n83() { // from class: hk2
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj7, Object obj8, Object obj9) {
                            byte b6 = b4;
                            dc9 dc9Var3 = dc9.f5870a;
                            fh2 fh2Var2 = fh2Var;
                            k93 k93Var = (k93) obj8;
                            int iIntValue = ((Integer) obj9).intValue();
                            ((pg4) obj7).getClass();
                            int i = iIntValue & 17;
                            switch (b6) {
                                case 0:
                                    if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                                        k93Var.m6056W();
                                    } else {
                                        sk2.m9876b(fh2Var2, ni0.m7533T(ob8.m7962f(lb5.f19503i, 1.0f), 0.0f, 30.0f, 0.0f, 22.0f, 5), k93Var, 48);
                                    }
                                    break;
                                case 1:
                                    if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                                        k93Var.m6056W();
                                    } else {
                                        ak2 ak2Var2 = fh2Var2.f9422b;
                                        zj2 zj2Var = ak2.Companion;
                                        sk2.m9877c(ak2Var2, k93Var, 0);
                                    }
                                    break;
                                default:
                                    if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                                        k93Var.m6056W();
                                    } else {
                                        sk2.m9879e(fh2Var2, null, k93Var, 0);
                                    }
                                    break;
                            }
                            return dc9Var3;
                        }
                    }), 2);
                }
                boolean zBooleanValue = ((Boolean) ef5Var.getValue()).booleanValue();
                zq0 zq0Var = new zq0(ef5Var, (byte) 17);
                List<xg2> list = fh2Var.f9422b.f962d;
                LinkedHashSet linkedHashSet = jj2Var.f16306o;
                sh2 sh2Var2 = jj2Var.f16292a;
                LinkedHashMap linkedHashMap = jj2Var.f16297f;
                Map map2 = linkedHashSet.contains(mf2.f22140m) ? jj2Var.f16301j : xn2.f40641i;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            xg2 xg2Var = (xg2) it.next();
                            if (z2 || map2.containsKey(Integer.valueOf(xg2Var.f40270a))) {
                                dc9Var = dc9Var2;
                                mi4.m7188S(mi4Var, "months", new bh1(-1822907166, true, new C0423ld(zq0Var, zBooleanValue, (byte) 4)), 2);
                                if (zBooleanValue) {
                                    for (xg2 xg2Var2 : list) {
                                        ah2 ah2Var = (ah2) map2.get(Integer.valueOf(xg2Var2.f40270a));
                                        String str = (ah2Var == null || (if2Var = (if2) linkedHashMap.get(ah2Var.f775b)) == null) ? null : if2Var.f14472b;
                                        if (z2 || str != null) {
                                            mi4Var.m7190R(ov6.m8185m(xg2Var2.f40270a, "month:"), "echo-month", new bh1(-268702635, true, new v20(xg2Var2, str, z2, fh2Var)));
                                        }
                                    }
                                }
                            }
                        } else {
                            dc9Var = dc9Var2;
                        }
                    }
                } else {
                    dc9Var = dc9Var2;
                }
                ak2 ak2Var2 = fh2Var.f9422b;
                Map map3 = oi8Var.f25509a;
                int i = gk2.f11321e;
                ak2Var2.getClass();
                map3.getClass();
                if (linkedHashSet.contains(mf2.f22139l)) {
                    mi4.m7188S(mi4Var, "artists", ni0.f23860u, 2);
                    final int i2 = 0;
                    for (Object obj7 : xb1.m12033M0(sh2Var2.f32283m, 5)) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            zl5.m13018R();
                            throw null;
                        }
                        final String str2 = (String) obj7;
                        final if2 if2Var2 = (if2) linkedHashMap.get(str2);
                        if (if2Var2 == null) {
                            z = z2;
                            map = map3;
                            ak2Var = ak2Var2;
                        } else {
                            final boolean z3 = z2;
                            map = map3;
                            ak2Var = ak2Var2;
                            z = z3;
                            mi4Var.m7190R(wv8.m11686e("artist:", str2), i2 == 0 ? "artist-spotlight" : "ranked-artist", new bh1(-701417476, true, new n83() { // from class: ck2
                                @Override // p000.n83
                                /* JADX INFO: renamed from: g */
                                public final Object mo25g(Object obj8, Object obj9, Object obj10) {
                                    Long l;
                                    k93 k93Var = (k93) obj9;
                                    int iIntValue = ((Integer) obj10).intValue();
                                    ((pg4) obj8).getClass();
                                    if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        boolean z4 = z3;
                                        if2 if2Var3 = if2Var2;
                                        Long lValueOf = null;
                                        if (z4) {
                                            l = if2Var3.f14475e;
                                            if (l == null) {
                                                l = (Long) ak2Var.f963e.get(if2Var3.f14471a);
                                            }
                                        } else {
                                            l = null;
                                        }
                                        if (l != null) {
                                            if (l.longValue() < 0) {
                                                l = null;
                                            }
                                            if (l != null) {
                                                lValueOf = Long.valueOf(l.longValue() / 60);
                                            }
                                        }
                                        Long l2 = lValueOf;
                                        int i4 = i2;
                                        Map map4 = map;
                                        String str3 = str2;
                                        if (i4 == 0) {
                                            k93Var.m6065c0(247678702);
                                            gk2.m4121b(if2Var3, l2, (C0765ul) map4.get(str3), k93Var, 0);
                                            k93Var.m6090p(false);
                                        } else {
                                            k93Var.m6065c0(247681017);
                                            gk2.m4122c(1 + i4, if2Var3, l2, (C0765ul) map4.get(str3), k93Var, 0);
                                            k93Var.m6090p(false);
                                        }
                                    } else {
                                        k93Var.m6056W();
                                    }
                                    return dc9.f5870a;
                                }
                            }));
                        }
                        i2 = i3;
                        z2 = z;
                        ak2Var2 = ak2Var;
                        map3 = map;
                    }
                }
                boolean z4 = z2;
                Map map4 = map3;
                ak2 ak2Var3 = ak2Var2;
                boolean z5 = true;
                if (linkedHashSet.contains(mf2.f22137j)) {
                    mi4.m7188S(mi4Var, "albums", ni0.f23861v, 2);
                    ArrayList arrayListM12049a0 = xb1.m12049a0(jj2Var.f16299h, 2);
                    int size = arrayListM12049a0.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj8 = arrayListM12049a0.get(i4);
                        i4++;
                        List list2 = (List) obj8;
                        ArrayList arrayList = arrayListM12049a0;
                        boolean z6 = z5;
                        mi4Var.m7190R(wv8.m11686e("album-row:", ((ff2) xb1.m12058i0(list2)).f9300a), "ranked-albums", new bh1(1322486704, z6, new dk2((byte) 0, (Object) list2, (Object) ak2Var3, (Object) map4, (Object) jj2Var, z4)));
                        z5 = z6;
                        linkedHashSet = linkedHashSet;
                        arrayListM12049a0 = arrayList;
                    }
                }
                boolean z7 = z5;
                LinkedHashSet linkedHashSet2 = linkedHashSet;
                Map map5 = oi8Var.f25509a;
                ug2 ug2Var = sh2Var2.f32287q;
                if (ug2Var == null || !linkedHashSet2.contains(mf2.f22142o)) {
                    ug2Var = null;
                }
                wj2 wj2Var = jj2Var.f16305n;
                byte b6 = 11;
                if (linkedHashSet2.contains(mf2.f22138k)) {
                    mi4.m7188S(mi4Var, "tracks", dz0.f6918d, 2);
                    List list3 = jj2Var.f16307p;
                    mi4Var.m7191T(list3.size(), new C0236ga(new yf2((byte) 11), list3, (byte) 20), new C0236ga(new yf2((byte) 12), list3, (byte) 21), new bh1(802480018, z7, new am0(list3, map5, ug2Var, z7 ? (byte) 1 : (byte) 0)));
                } else if (ug2Var != null && wj2Var != null) {
                    mi4.m7188S(mi4Var, "memory", new bh1(1991661976, z7, new C0645rc(wj2Var, map5, ug2Var, b6)), 2);
                }
                byte b7 = 13;
                if (linkedHashSet2.contains(mf2.f22141n)) {
                    mi4.m7188S(mi4Var, "discoveries", new bh1(-1131464474, z7, new C0867xc((Object) jj2Var, (byte) 14)), 2);
                    ArrayList arrayList2 = jj2Var.f16303l;
                    b = 2;
                    mi4Var.m7191T(arrayList2.size(), new C0236ga(new yf2((byte) 13), arrayList2, (byte) 22), new C0236ga(new yf2((byte) 14), arrayList2, (byte) 23), new bh1(802480018, z7, new am0(arrayList2, jj2Var, map5, b)));
                } else {
                    b = 2;
                }
                mi4.m7188S(mi4Var, "figures", new bh1(-821664100, z7, new n83() { // from class: hk2
                    @Override // p000.n83
                    /* JADX INFO: renamed from: g */
                    public final Object mo25g(Object obj9, Object obj10, Object obj11) {
                        byte b8 = b;
                        dc9 dc9Var3 = dc9.f5870a;
                        fh2 fh2Var2 = fh2Var;
                        k93 k93Var = (k93) obj10;
                        int iIntValue = ((Integer) obj11).intValue();
                        ((pg4) obj9).getClass();
                        int i5 = iIntValue & 17;
                        switch (b8) {
                            case 0:
                                if (!k93Var.m6053T(iIntValue & 1, i5 != 16)) {
                                    k93Var.m6056W();
                                } else {
                                    sk2.m9876b(fh2Var2, ni0.m7533T(ob8.m7962f(lb5.f19503i, 1.0f), 0.0f, 30.0f, 0.0f, 22.0f, 5), k93Var, 48);
                                }
                                break;
                            case 1:
                                if (!k93Var.m6053T(iIntValue & 1, i5 != 16)) {
                                    k93Var.m6056W();
                                } else {
                                    ak2 ak2Var4 = fh2Var2.f9422b;
                                    zj2 zj2Var = ak2.Companion;
                                    sk2.m9877c(ak2Var4, k93Var, 0);
                                }
                                break;
                            default:
                                if (!k93Var.m6053T(iIntValue & 1, i5 != 16)) {
                                    k93Var.m6056W();
                                } else {
                                    sk2.m9879e(fh2Var2, null, k93Var, 0);
                                }
                                break;
                        }
                        return dc9Var3;
                    }
                }), b);
                mi4.m7188S(mi4Var, "farewell", new bh1(1726285405, z7, new C0867xc(sh2Var, b7)), b);
                return dc9Var;
            default:
                c98 c98Var = (c98) obj6;
                String str3 = (String) obj5;
                String str4 = (String) obj4;
                String str5 = (String) obj3;
                zo1 zo1Var = (zo1) obj2;
                o38 o38Var = (o38) obj;
                if (this.f18113j) {
                    e97 e97Var = new e97(w73Var, (byte) 3);
                    z64[] z64VarArr = m38.f20786a;
                    o38Var.mo1515a(b38.f2036v, new C0191f2(str3, e97Var));
                    d98 d98VarM1635c = c98Var.m1635c();
                    d98 d98Var = d98.f5744k;
                    if (d98VarM1635c == d98Var) {
                        o38Var.mo1515a(b38.f2034t, new C0191f2(str4, new qw4(c98Var, zo1Var, c98Var, b3)));
                    } else if (c98Var.f3937e.m10299c().m4810c(d98Var)) {
                        o38Var.mo1515a(b38.f2035u, new C0191f2(str5, new my6((Object) c98Var, (Object) zo1Var, (byte) 19)));
                    }
                }
                return dc9Var2;
        }
    }
}
