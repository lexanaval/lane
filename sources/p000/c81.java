package p000;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c81 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3830i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f3831j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f3832k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f3833l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f3834m;

    public c81(fx2 fx2Var, Charset charset, n99 n99Var, n31 n31Var) {
        this.f3830i = (byte) 1;
        this.f3831j = fx2Var;
        this.f3832k = charset;
        this.f3833l = n99Var;
        this.f3834m = n31Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX INFO: renamed from: a */
    public final Object m1598a(a14 a14Var, nn1 nn1Var) {
        hf5 hf5Var;
        a14 a14Var2;
        Iterator it;
        b14 b14Var = (b14) this.f3831j;
        b14 b14Var2 = (b14) this.f3834m;
        b14 b14Var3 = (b14) this.f3832k;
        if5 if5Var = (if5) this.f3833l;
        if (nn1Var instanceof hf5) {
            hf5Var = (hf5) nn1Var;
            int i = hf5Var.f12709q;
            if ((i & Integer.MIN_VALUE) != 0) {
                hf5Var.f12709q = i - Integer.MIN_VALUE;
            } else {
                hf5Var = new hf5(this, nn1Var);
            }
        } else {
            hf5Var = new hf5(this, nn1Var);
        }
        Object obj = hf5Var.f12707o;
        int i2 = hf5Var.f12709q;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (a14Var instanceof d37) {
                b14Var3.m820a(a14Var);
                if5Var.f14480c.m4085b(1, true);
            } else {
                if (a14Var instanceof e37) {
                    b14Var3.m821b(((e37) a14Var).f7079a);
                    if5Var.f14480c.m4085b(1, b14Var3.f1949a != null);
                } else if (a14Var instanceof c37) {
                    b14Var3.m821b(((c37) a14Var).f3626a);
                    if5Var.f14480c.m4085b(1, b14Var3.f1949a != null);
                } else if (a14Var instanceof sk3) {
                    b14Var2.m820a(a14Var);
                    if5Var.f14480c.m4085b(2, true);
                } else if (a14Var instanceof tk3) {
                    b14Var2.m821b(((tk3) a14Var).f34214a);
                    if5Var.f14480c.m4085b(2, b14Var2.f1949a != null);
                } else if (a14Var instanceof fz2) {
                    b14Var.m820a(a14Var);
                    if5Var.f14480c.m4085b(4, true);
                } else if (a14Var instanceof gz2) {
                    b14Var.m821b(((gz2) a14Var).f11969a);
                    if5Var.f14480c.m4085b(4, b14Var.f1949a != null);
                } else {
                    a14Var2 = a14Var;
                    it = if5Var.f14479b.f9289j.iterator();
                }
            }
            return dc9.f5870a;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        it = hf5Var.f12706n;
        if5Var = hf5Var.f12705m;
        a14Var2 = hf5Var.f12704l;
        yy4.m12769w(obj);
        if (it.hasNext()) {
            if (((Map.Entry) it.next()).getKey() != null) {
                px7.m8567c();
                return null;
            }
            hf5Var.f12704l = a14Var2;
            hf5Var.f12705m = if5Var;
            hf5Var.f12706n = it;
            hf5Var.f12709q = 1;
            throw null;
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m1599b(List list, nn1 nn1Var) {
        pr4 pr4Var;
        if (nn1Var instanceof pr4) {
            pr4Var = (pr4) nn1Var;
            int i = pr4Var.f27736o;
            if ((i & Integer.MIN_VALUE) != 0) {
                pr4Var.f27736o = i - Integer.MIN_VALUE;
            } else {
                pr4Var = new pr4(this, nn1Var);
            }
        } else {
            pr4Var = new pr4(this, nn1Var);
        }
        Object objM2782O = pr4Var.f27734m;
        int i2 = pr4Var.f27736o;
        boolean zM12812k = true;
        if (i2 == 0) {
            yy4.m12769w(objM2782O);
            oa1 oa1Var = (oa1) this.f3832k;
            pr4Var.f27733l = list;
            pr4Var.f27736o = 1;
            oa1Var.getClass();
            objM2782O = e65.m2782O(p92.f26968a, new h60(list, oa1Var, null), pr4Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM2782O == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = pr4Var.f27733l;
            yy4.m12769w(objM2782O);
        }
        za5 za5Var = (za5) objM2782O;
        if (za5Var != null) {
            List list2 = (List) ((ef5) this.f3833l).getValue();
            list2.getClass();
            Set setKeySet = za5Var.f43087b.keySet();
            if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    if (!list2.contains((String) it.next())) {
                        zM12812k = false;
                        break;
                    }
                }
            }
        } else {
            zM12812k = z14.m12812k(list, (List) ((ef5) this.f3834m).getValue());
        }
        if (zM12812k) {
            ((ef5) this.f3831j).setValue(za5Var);
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:122:0x0242  */
    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) throws n44 {
        b81 b81Var;
        zl1 zl1Var;
        fx2 fx2Var;
        Object obj2 = obj;
        byte b = this.f3830i;
        ap1 ap1Var = ap1.f1423i;
        int i = 0;
        int i2 = 1;
        nn1 nn1Var2 = null;
        Object obj3 = this.f3831j;
        Object obj4 = this.f3834m;
        Object obj5 = this.f3833l;
        Object obj6 = this.f3832k;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ck7 ck7Var = (ck7) obj6;
                if (nn1Var instanceof b81) {
                    b81Var = (b81) nn1Var;
                    int i3 = b81Var.f2240o;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        b81Var.f2240o = i3 - Integer.MIN_VALUE;
                    } else {
                        b81Var = new b81(this, nn1Var);
                    }
                } else {
                    b81Var = new b81(this, nn1Var);
                }
                Object obj7 = b81Var.f2238m;
                int i4 = b81Var.f2240o;
                if (i4 == 0) {
                    yy4.m12769w(obj7);
                    p34 p34Var = (p34) ck7Var.f4584i;
                    if (p34Var != null) {
                        p34Var.mo895i(new f91("Child of the scoped flow was cancelled"));
                        b81Var.f2237l = obj2;
                        b81Var.f2240o = 1;
                        if (p34Var.mo906t(b81Var) == ap1Var) {
                            return ap1Var;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = b81Var.f2237l;
                    yy4.m12769w(obj7);
                }
                ck7Var.f4584i = e65.m2776G((zo1) obj5, null, cp1.f4897l, new a81((d81) obj4, (fx2) obj3, obj2, null), 1);
                return dc9Var;
            case 1:
                if (nn1Var instanceof zl1) {
                    zl1Var = (zl1) nn1Var;
                    int i5 = zl1Var.f43528m;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        zl1Var.f43528m = i5 - Integer.MIN_VALUE;
                    } else {
                        zl1Var = new zl1(this, nn1Var);
                    }
                } else {
                    zl1Var = new zl1(this, nn1Var);
                }
                Object obj8 = zl1Var.f43527l;
                int i6 = zl1Var.f43528m;
                if (i6 != 0) {
                    if (i6 == 1) {
                        fx2Var = zl1Var.f43529n;
                        yy4.m12769w(obj8);
                    } else {
                        if (i6 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj8);
                    }
                    return dc9Var;
                }
                yy4.m12769w(obj8);
                fx2 fx2Var2 = (fx2) obj3;
                zl1Var.f43529n = fx2Var2;
                zl1Var.f43528m = 1;
                Object objM11399a = ((w94) obj2).m11399a((Charset) obj6, (n99) obj5, (n31) obj4, zl1Var);
                if (objM11399a == ap1Var) {
                    return ap1Var;
                }
                fx2Var = fx2Var2;
                obj8 = objM11399a;
                zl1Var.f43529n = null;
                zl1Var.f43528m = 2;
                if (fx2Var.mo104j(obj8, zl1Var) == ap1Var) {
                    return ap1Var;
                }
                return dc9Var;
            case 2:
                yu8 yu8Var = (yu8) obj4;
                sj4 sj4Var = (sj4) obj6;
                if (((Boolean) obj2).booleanValue() && sj4Var.m9869b()) {
                    dz0.m2651f0((iw8) obj5, sj4Var, yu8Var.m12732l(), (zr3) obj3, yu8Var.f42382b);
                } else {
                    dz0.m2639T(sj4Var);
                }
                return dc9Var;
            case 3:
                a14 a14Var = (a14) obj2;
                ak7 ak7Var = (ak7) obj4;
                ak7 ak7Var2 = (ak7) obj5;
                ak7 ak7Var3 = (ak7) obj6;
                if (a14Var instanceof d37) {
                    ak7Var3.f987i++;
                } else if ((a14Var instanceof e37) || (a14Var instanceof c37)) {
                    ak7Var3.f987i--;
                } else if (a14Var instanceof sk3) {
                    ak7Var2.f987i++;
                } else if (a14Var instanceof tk3) {
                    ak7Var2.f987i--;
                } else if (a14Var instanceof fz2) {
                    ak7Var.f987i++;
                } else if (a14Var instanceof gz2) {
                    ak7Var.f987i--;
                }
                boolean z = ak7Var3.f987i > 0;
                boolean z2 = ak7Var2.f987i > 0;
                boolean z3 = ak7Var.f987i > 0;
                g02 g02Var = (g02) obj3;
                if (g02Var.f10297x != z) {
                    g02Var.f10297x = z;
                    i = 1;
                }
                if (g02Var.f10298y != z2) {
                    g02Var.f10298y = z2;
                    i = 1;
                }
                if (g02Var.f10299z != z3) {
                    g02Var.f10299z = z3;
                } else {
                    i2 = i;
                }
                if (i2 != 0) {
                    x11.m11768C(g02Var);
                }
                return dc9Var;
            case 4:
                return m1599b((List) obj2, nn1Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                Map map = (Map) obj2;
                String str = (String) obj3;
                if (z14.m12812k(((se7) obj6).f32186i.getValue(), (t07) obj5)) {
                    mg8 mg8Var = (mg8) ((ep3) obj4).f8166j;
                    mg8Var.m7180l(og0.m8006b(str, (ng0) mg8Var.getValue(), (e57) map.get(str)));
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                m1598a((a14) obj2, nn1Var);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                va6 va6Var = (va6) obj2;
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj4;
                ck7 ck7Var2 = (ck7) obj6;
                Object obj9 = ck7Var2.f4584i;
                Object obj10 = va6Var.f36807a;
                List<String> list = va6Var.f36808b;
                if (!z14.m12812k(obj9, obj10)) {
                    Iterator it = linkedHashMap.values().iterator();
                    while (it.hasNext()) {
                        ((p34) it.next()).mo895i(null);
                    }
                    linkedHashMap.clear();
                    ck7Var2.f4584i = va6Var.f36807a;
                }
                Set setKeySet = linkedHashMap.keySet();
                ArrayList arrayList = new ArrayList();
                for (Object obj11 : setKeySet) {
                    if (!list.contains((String) obj11)) {
                        arrayList.add(obj11);
                    }
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj12 = arrayList.get(i);
                    i++;
                    p34 p34Var2 = (p34) linkedHashMap.remove((String) obj12);
                    if (p34Var2 != null) {
                        p34Var2.mo895i(null);
                    }
                }
                zo1 zo1Var = (zo1) obj5;
                ct7 ct7Var = (ct7) obj3;
                for (String str2 : list) {
                    if (!linkedHashMap.containsKey(str2)) {
                        linkedHashMap.put(str2, e65.m2776G(zo1Var, null, null, new h86((Object) ct7Var, (Object) str2, nn1Var2, (byte) 3), 3));
                    }
                }
                return dc9Var;
            default:
                sz6 sz6Var = (sz6) obj2;
                fz6 fz6Var = (fz6) obj6;
                if (((jz6) ((ef5) obj5).getValue()) != null && sz6Var != null) {
                    sz6 sz6VarM13190C = fz6Var.f10273i.m13190C(sz6Var.f33125a);
                    fz6Var.m3868v();
                    if (sz6VarM13190C != null) {
                        ((m83) ((ef5) obj4).getValue()).mo5o(sz6VarM13190C.f33128d, new kf3((Object) fz6Var, (Object) sz6VarM13190C, obj3, (byte) 27));
                    }
                }
                return dc9Var;
        }
    }

    public c81(ck7 ck7Var, LinkedHashMap linkedHashMap, zo1 zo1Var, ct7 ct7Var) {
        this.f3830i = (byte) 7;
        this.f3832k = ck7Var;
        this.f3834m = linkedHashMap;
        this.f3833l = zo1Var;
        this.f3831j = ct7Var;
    }

    public /* synthetic */ c81(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f3830i = b;
        this.f3832k = obj;
        this.f3833l = obj2;
        this.f3834m = obj3;
        this.f3831j = obj4;
    }
}
