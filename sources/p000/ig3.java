package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ig3 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14523i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f14524j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f14525k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f14526l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f14527m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f14528n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f14529o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f14530p;

    public /* synthetic */ ig3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.f14523i = b;
        this.f14524j = obj;
        this.f14525k = obj2;
        this.f14526l = obj3;
        this.f14527m = obj4;
        this.f14528n = obj5;
        this.f14529o = obj6;
        this.f14530p = obj7;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m5061b(pq7 pq7Var, j39 j39Var) {
        cl6 cl6Var = (cl6) pq7Var.f27693a;
        return !cl6Var.f4620d || cl6Var.f4621e.contains(lq4.m6950j(j39Var));
    }

    /* JADX WARN: Code duplicated, block: B:64:0x013e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0158  */
    /* JADX WARN: Code duplicated, block: B:70:0x015c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0181  */
    /* JADX WARN: Code duplicated, block: B:78:0x018e  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final Object m5062a(ak6 ak6Var, nn1 nn1Var) {
        vp6 vp6Var;
        List list;
        int i;
        ArrayList arrayList;
        zj6 zj6Var;
        Long l;
        boolean z;
        String strM11686e;
        Object f96Var;
        Long l2;
        ak6 ak6Var2 = ak6Var;
        l86 l86Var = (l86) this.f14526l;
        ef5 ef5Var = (ef5) this.f14527m;
        ms6 ms6Var = (ms6) this.f14524j;
        if (nn1Var instanceof vp6) {
            vp6Var = (vp6) nn1Var;
            int i2 = vp6Var.f37421q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vp6Var.f37421q = i2 - Integer.MIN_VALUE;
            } else {
                vp6Var = new vp6(this, nn1Var);
            }
        } else {
            vp6Var = new vp6(this, nn1Var);
        }
        vp6 vp6Var2 = vp6Var;
        Object objM11625u = vp6Var2.f37419o;
        int i3 = vp6Var2.f37421q;
        dc9 dc9Var = dc9.f5870a;
        if (i3 == 0) {
            yy4.m12769w(objM11625u);
            if (ak6Var2 instanceof yj6) {
                yj6 yj6Var = (yj6) ak6Var2;
                String str = yj6Var.f41969a;
                float f = hq6.f13223c;
                if (z14.m12812k(str, (String) ef5Var.getValue())) {
                    id0 id0Var = ms6Var.f22709b;
                    if (z14.m12812k(id0Var.m5004m(), yj6Var.f41970b) && id0Var.m5005n() == yj6Var.f41971c) {
                        ((w73) ((ef5) this.f14528n).getValue()).mo240b();
                        return dc9Var;
                    }
                }
            } else {
                if (!(ak6Var2 instanceof zj6)) {
                    fr2.m3615n();
                    return null;
                }
                zj6 zj6Var2 = (zj6) ak6Var2;
                String str2 = zj6Var2.f43464a;
                float f2 = hq6.f13223c;
                if (z14.m12812k(str2, (String) ef5Var.getValue())) {
                    list = zj6Var2.f43465b;
                    i = zj6Var2.f43466c;
                    if (zj6Var2.f43471h) {
                        wo6 wo6Var = (wo6) this.f14525k;
                        String str3 = zj6Var2.f43464a;
                        String str4 = zj6Var2.f43470g;
                        es6 es6Var = zj6Var2.f43472i;
                        vp6Var2.f37416l = zj6Var2;
                        vp6Var2.f37417m = list;
                        vp6Var2.f37418n = i;
                        vp6Var2.f37421q = 1;
                        objM11625u = wo6.m11625u(wo6Var, str3, 0, 0, false, str4, es6Var, vp6Var2, 78);
                        ap1 ap1Var = ap1.f1423i;
                        if (objM11625u == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        arrayList = list;
                    }
                    zj6Var = (zj6) ak6Var2;
                    if (zj6Var.f43469f) {
                        l = zj6Var.f43473j;
                        if (l != null) {
                        }
                        ef5 ef5Var2 = (ef5) this.f14530p;
                        float f3 = hq6.f13223c;
                        q83 q83Var = (q83) ef5Var2.getValue();
                        Object num = new Integer(i);
                        z = zj6Var.f43471h;
                        strM11686e = zj6Var.f43464a;
                        if (z) {
                            strM11686e = wv8.m11686e("downloaded:playlist:", strM11686e);
                        }
                        Object obj = strM11686e;
                        if (zj6Var.f43467d <= zj6Var.f43468e) {
                            f96Var = new f96(zj6Var.f43464a, zj6Var.f43467d, zj6Var.f43468e, false, null, zj6Var.f43470g, 20, zj6Var.f43472i);
                        } else {
                            f96Var = null;
                        }
                        q83Var.mo1172s(arrayList, num, obj, f96Var, zj6Var.f43472i, zj6Var.f43470g);
                        return dc9Var;
                    }
                    ef5 ef5Var3 = (ef5) this.f14529o;
                    float f4 = hq6.f13223c;
                    l2 = (Long) ef5Var3.getValue();
                    long jM6665w = l86Var.m6665w();
                    if (l2 != null && l2.longValue() == jM6665w) {
                        l = zj6Var.f43473j;
                        if (l != null || l.longValue() == l86Var.m6665w()) {
                            ef5 ef5Var4 = (ef5) this.f14530p;
                            float f5 = hq6.f13223c;
                            q83 q83Var2 = (q83) ef5Var4.getValue();
                            Object num2 = new Integer(i);
                            z = zj6Var.f43471h;
                            strM11686e = zj6Var.f43464a;
                            if (z) {
                                strM11686e = wv8.m11686e("downloaded:playlist:", strM11686e);
                            }
                            Object obj2 = strM11686e;
                            if (zj6Var.f43467d <= zj6Var.f43468e) {
                                f96Var = new f96(zj6Var.f43464a, zj6Var.f43467d, zj6Var.f43468e, false, null, zj6Var.f43470g, 20, zj6Var.f43472i);
                            } else {
                                f96Var = null;
                            }
                            q83Var2.mo1172s(arrayList, num2, obj2, f96Var, zj6Var.f43472i, zj6Var.f43470g);
                            return dc9Var;
                        }
                    }
                }
            }
            return dc9Var;
        }
        if (i3 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i4 = vp6Var2.f37418n;
        list = vp6Var2.f37417m;
        zj6 zj6Var3 = vp6Var2.f37416l;
        yy4.m12769w(objM11625u);
        i = i4;
        ak6Var2 = zj6Var3;
        qq7 qq7Var = (qq7) objM11625u;
        if (!(qq7Var instanceof pq7)) {
            ms6Var.m7327v();
            return dc9Var;
        }
        j39 j39Var = (j39) xb1.m12061l0(i, list);
        if (j39Var != null) {
            pq7 pq7Var = (pq7) qq7Var;
            if (!m5061b(pq7Var, j39Var)) {
                ms6Var.m7327v();
                return dc9Var;
            }
            List listM12033M0 = xb1.m12033M0(list, i);
            int i5 = 0;
            if (!listM12033M0.isEmpty()) {
                Iterator it = listM12033M0.iterator();
                while (it.hasNext()) {
                    if (m5061b(pq7Var, (j39) it.next()) && (i5 = i5 + 1) < 0) {
                        zl5.m13017Q();
                        throw null;
                    }
                }
            }
            i = i5;
            arrayList = new ArrayList();
            for (Object obj3 : list) {
                if (m5061b(pq7Var, (j39) obj3)) {
                    arrayList.add(obj3);
                }
            }
            zj6Var = (zj6) ak6Var2;
            if (zj6Var.f43469f) {
                l = zj6Var.f43473j;
                if (l != null) {
                }
                ef5 ef5Var5 = (ef5) this.f14530p;
                float f6 = hq6.f13223c;
                q83 q83Var3 = (q83) ef5Var5.getValue();
                Object num3 = new Integer(i);
                z = zj6Var.f43471h;
                strM11686e = zj6Var.f43464a;
                if (z) {
                    strM11686e = wv8.m11686e("downloaded:playlist:", strM11686e);
                }
                Object obj4 = strM11686e;
                if (zj6Var.f43467d <= zj6Var.f43468e) {
                    f96Var = new f96(zj6Var.f43464a, zj6Var.f43467d, zj6Var.f43468e, false, null, zj6Var.f43470g, 20, zj6Var.f43472i);
                } else {
                    f96Var = null;
                }
                q83Var3.mo1172s(arrayList, num3, obj4, f96Var, zj6Var.f43472i, zj6Var.f43470g);
                return dc9Var;
            }
            ef5 ef5Var6 = (ef5) this.f14529o;
            float f7 = hq6.f13223c;
            l2 = (Long) ef5Var6.getValue();
            long jM6665w2 = l86Var.m6665w();
            if (l2 != null) {
                l = zj6Var.f43473j;
                if (l != null) {
                }
                ef5 ef5Var7 = (ef5) this.f14530p;
                float f8 = hq6.f13223c;
                q83 q83Var4 = (q83) ef5Var7.getValue();
                Object num4 = new Integer(i);
                z = zj6Var.f43471h;
                strM11686e = zj6Var.f43464a;
                if (z) {
                    strM11686e = wv8.m11686e("downloaded:playlist:", strM11686e);
                }
                Object obj5 = strM11686e;
                if (zj6Var.f43467d <= zj6Var.f43468e) {
                    f96Var = new f96(zj6Var.f43464a, zj6Var.f43467d, zj6Var.f43468e, false, null, zj6Var.f43470g, 20, zj6Var.f43472i);
                } else {
                    f96Var = null;
                }
                q83Var4.mo1172s(arrayList, num4, obj5, f96Var, zj6Var.f43472i, zj6Var.f43470g);
                return dc9Var;
            }
        }
        return dc9Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        Object obj2;
        int i;
        Iterable<dg3> iterableM12033M0;
        LinkedHashSet linkedHashSet;
        p34 p34Var;
        String str;
        byte b = this.f14523i;
        Object obj3 = this.f14530p;
        Object obj4 = this.f14529o;
        Object obj5 = this.f14528n;
        Object obj6 = this.f14527m;
        Object obj7 = this.f14526l;
        dc9 dc9Var = dc9.f5870a;
        Object obj8 = this.f14525k;
        Object obj9 = this.f14524j;
        switch (b) {
            case 0:
                eg3 eg3Var = (eg3) obj;
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj9;
                if (eg3Var.f7640c) {
                    List list = eg3Var.f7638a;
                    Set set = eg3Var.f7639b;
                    list.getClass();
                    Set set2 = set;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        yi3 yi3Var = (yi3) xb1.m12061l0(((Number) it.next()).intValue(), list);
                        if (yi3Var != null) {
                            arrayList.add(yi3Var);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj10 = arrayList.get(i2);
                        i2++;
                        yi3 yi3Var2 = (yi3) obj10;
                        ug3 ug3Var = yi3Var2.f41909a.f16240e;
                        List listM13007G = zl5.m13007G(ug3Var != null ? ug3Var.f35641d : null);
                        List list2 = yi3Var2.f41909a.f16239d;
                        Set set3 = set2;
                        Object obj11 = obj3;
                        ArrayList arrayList3 = new ArrayList(yb1.m12566V(list2, 10));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(((rg3) it2.next()).f30437d);
                        }
                        xb1.m12045Y(arrayList2, xb1.m12073x0(listM13007G, arrayList3));
                        set2 = set3;
                        obj3 = obj11;
                    }
                    Set set4 = set2;
                    obj2 = obj3;
                    Set setM12046Y0 = xb1.m12046Y0(arrayList2);
                    Integer num = (Integer) xb1.m12069t0(set4);
                    int iIntValue = num != null ? num.intValue() : -1;
                    int i3 = iIntValue + 1;
                    bp4 bp4VarM13037p = zl5.m13037p();
                    int iMin = Math.min(iIntValue + 4, list.size());
                    while (i3 < iMin) {
                        yi3 yi3Var3 = (yi3) list.get(i3);
                        for (rg3 rg3Var : xb1.m12033M0(yi3Var3.f41909a.f16239d, 3)) {
                            List list3 = list;
                            boolean zM12812k = z14.m12812k(rg3Var.f30435b, "banner");
                            String str2 = rg3Var.f30437d;
                            bp4VarM13037p.add(zM12812k ? new dg3(272, str2, 184) : new dg3(164, str2, 164));
                            iMin = iMin;
                            list = list3;
                        }
                        List list4 = list;
                        int i4 = iMin;
                        ug3 ug3Var2 = yi3Var3.f41909a.f16240e;
                        if (ug3Var2 != null) {
                            bp4VarM13037p.add(new dg3(32, ug3Var2.f35641d, 32));
                        }
                        i3++;
                        iMin = i4;
                        list = list4;
                    }
                    bp4 bp4VarM13034m = zl5.m13034m(bp4VarM13037p);
                    ArrayList arrayList4 = new ArrayList();
                    i = 0;
                    ListIterator listIterator = bp4VarM13034m.listIterator(0);
                    while (true) {
                        ag3 ag3Var = (ag3) listIterator;
                        if (ag3Var.hasNext()) {
                            Object next = ag3Var.next();
                            dg3 dg3Var = (dg3) next;
                            if (!nl8.m7654p0(dg3Var.f6104a) && !setM12046Y0.contains(dg3Var.f6104a)) {
                                arrayList4.add(next);
                            }
                        } else {
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList5 = new ArrayList();
                            int size2 = arrayList4.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj12 = arrayList4.get(i5);
                                i5++;
                                if (hashSet.add(((dg3) obj12).f6104a)) {
                                    arrayList5.add(obj12);
                                }
                            }
                            iterableM12033M0 = xb1.m12033M0(arrayList5, 12);
                        }
                    }
                } else {
                    obj2 = obj3;
                    i = 0;
                    iterableM12033M0 = wn2.f38991i;
                }
                Set setM12046Y1 = xb1.m12046Y0(iterableM12033M0);
                Set setKeySet = linkedHashMap.keySet();
                ArrayList arrayList6 = new ArrayList();
                for (Object obj13 : setKeySet) {
                    if (!setM12046Y1.contains((dg3) obj13)) {
                        arrayList6.add(obj13);
                    }
                }
                int size3 = arrayList6.size();
                int i6 = i;
                while (i6 < size3) {
                    Object obj14 = arrayList6.get(i6);
                    i6++;
                    p34 p34Var2 = (p34) linkedHashMap.remove((dg3) obj14);
                    if (p34Var2 != null) {
                        p34Var2.mo895i(null);
                    }
                }
                LinkedHashSet linkedHashSet2 = (LinkedHashSet) obj8;
                zo1 zo1Var = (zo1) obj7;
                t38 t38Var = (t38) obj6;
                Context context = (Context) obj5;
                e42 e42Var = (e42) obj4;
                ff7 ff7Var = (ff7) obj2;
                for (dg3 dg3Var2 : iterableM12033M0) {
                    if (linkedHashSet2.contains(dg3Var2) || ((p34Var = (p34) linkedHashMap.get(dg3Var2)) != null && p34Var.mo892g())) {
                        linkedHashSet = linkedHashSet2;
                    } else {
                        linkedHashSet = linkedHashSet2;
                        linkedHashMap.put(dg3Var2, e65.m2776G(zo1Var, null, null, new hg3(t38Var, context, dg3Var2, e42Var, ff7Var, linkedHashSet, null), 3));
                    }
                    linkedHashSet2 = linkedHashSet;
                }
                return dc9Var;
            case 1:
                return m5062a((ak6) obj, nn1Var);
            default:
                id4 id4Var = (id4) obj8;
                bg7 bg7Var = (bg7) obj;
                if (bg7Var.f2621c && bg7Var.f2622d.equals((t07) obj9)) {
                    int iOrdinal = bg7Var.f2619a.ordinal();
                    if (iOrdinal == 0) {
                        str = (String) ((ef5) obj6).getValue();
                    } else {
                        if (iOrdinal != 1) {
                            fr2.m3615n();
                            return null;
                        }
                        str = (String) ((ef5) obj7).getValue();
                    }
                    id4Var.m5024a(new hd4((t07) obj9, str, (String) null, new d65((String) ((ef5) obj5).getValue(), new C0897y5(obj4, (Object) bg7Var, (Object) id4Var, obj9, obj3, (nn1) null, (byte) 3)), 12));
                }
                return dc9Var;
        }
    }
}
