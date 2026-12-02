package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jj2 {

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ int f16291r = 0;

    /* JADX INFO: renamed from: a */
    public final sh2 f16292a;

    /* JADX INFO: renamed from: b */
    public final Map f16293b;

    /* JADX INFO: renamed from: c */
    public final int f16294c;

    /* JADX INFO: renamed from: d */
    public final Long f16295d;

    /* JADX INFO: renamed from: e */
    public final boolean f16296e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f16297f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f16298g;

    /* JADX INFO: renamed from: h */
    public final List f16299h;

    /* JADX INFO: renamed from: i */
    public final List f16300i;

    /* JADX INFO: renamed from: j */
    public final LinkedHashMap f16301j;

    /* JADX INFO: renamed from: k */
    public final ac5 f16302k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f16303l;

    /* JADX INFO: renamed from: m */
    public final ArrayList f16304m;

    /* JADX INFO: renamed from: n */
    public final wj2 f16305n;

    /* JADX INFO: renamed from: o */
    public final LinkedHashSet f16306o;

    /* JADX INFO: renamed from: p */
    public final List f16307p;

    /* JADX INFO: renamed from: q */
    public final g05 f16308q;

    static {
        rh2 rh2Var = sh2.Companion;
    }

    public jj2(sh2 sh2Var, Long l, Map map) {
        Object obj;
        ng2 ng2Var;
        String str;
        ug2 ug2Var;
        sh2Var.getClass();
        map.getClass();
        this.f16292a = sh2Var;
        this.f16293b = map;
        this.f16294c = sh2Var.f32274d;
        Long l2 = sh2Var.f32277g;
        this.f16295d = l2 == null ? l : l2;
        int i = 0;
        this.f16296e = l2 == null && l != null;
        List list = sh2Var.f32280j;
        int iM9521t = s05.m9521t(yb1.m12566V(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t < 16 ? 16 : iM9521t);
        for (Object obj2 : list) {
            linkedHashMap.put(((if2) obj2).f14471a, obj2);
        }
        this.f16297f = linkedHashMap;
        List listM12033M0 = xb1.m12033M0(this.f16292a.f32283m, 5);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM12033M0.iterator();
        while (it.hasNext()) {
            if2 if2Var = (if2) linkedHashMap.get((String) it.next());
            if (if2Var != null) {
                arrayList.add(if2Var);
            }
        }
        this.f16298g = arrayList;
        this.f16299h = xb1.m12033M0(this.f16292a.f32281k, 3);
        List list2 = this.f16292a.f32284n;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list2) {
            ah2 ah2Var = (ah2) obj3;
            tf2 tf2Var = this.f16292a.f32276f;
            int i2 = tf2Var.f33882a;
            int i3 = tf2Var.f33883b;
            int i4 = ah2Var.f774a;
            if (i2 <= i4 && i4 <= i3 && this.f16297f.containsKey(ah2Var.f775b)) {
                arrayList2.add(obj3);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj4 = arrayList2.get(i5);
            i5++;
            if (hashSet.add(Integer.valueOf(((ah2) obj4).f774a))) {
                arrayList3.add(obj4);
            }
        }
        List listM12032L0 = xb1.m12032L0(arrayList3, new c03((byte) 22));
        this.f16300i = listM12032L0;
        int iM9521t2 = s05.m9521t(yb1.m12566V(listM12032L0, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM9521t2 >= 16 ? iM9521t2 : 16);
        for (Object obj5 : listM12032L0) {
            linkedHashMap2.put(Integer.valueOf(((ah2) obj5).f774a), obj5);
        }
        this.f16301j = linkedHashMap2;
        this.f16302k = new ac5(this.f16300i.size());
        List list3 = this.f16292a.f32285o;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj6 : list3) {
            xf2 xf2Var = (xf2) obj6;
            if (this.f16297f.containsKey(xf2Var.f40225a) && xf2Var.f40226b == this.f16294c) {
                arrayList4.add(obj6);
            }
        }
        this.f16303l = arrayList4;
        List listM12033M1 = xb1.m12033M0(this.f16292a.f32282l, 5);
        ArrayList arrayList5 = new ArrayList(yb1.m12566V(listM12033M1, 10));
        Iterator it2 = listM12033M1.iterator();
        int i6 = 0;
        while (true) {
            String strM11686e = null;
            if (!it2.hasNext()) {
                this.f16304m = arrayList5;
                int size2 = arrayList5.size();
                int i7 = 0;
                do {
                    if (i7 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList5.get(i7);
                    i7++;
                    str = ((wj2) obj).f38836a;
                    ug2Var = this.f16292a.f32287q;
                } while (!z14.m12812k(str, ug2Var != null ? ug2Var.f35636a : null));
                this.f16305n = (wj2) obj;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                cq2 cq2Var = mf2.f22145r;
                cq2Var.getClass();
                C0002a1 c0002a1 = new C0002a1(cq2Var, (byte) 0);
                while (c0002a1.hasNext()) {
                    Object next = c0002a1.next();
                    mf2 mf2Var = (mf2) next;
                    if (!this.f16292a.f32288r.contains(mf2Var.name())) {
                        switch (mf2Var.ordinal()) {
                            case 0:
                                if (this.f16295d != null) {
                                    linkedHashSet.add(next);
                                }
                                break;
                            case 1:
                                if (!this.f16299h.isEmpty()) {
                                    linkedHashSet.add(next);
                                }
                                break;
                            case 2:
                                if (!this.f16304m.isEmpty()) {
                                    linkedHashSet.add(next);
                                }
                                break;
                            case 3:
                                if (!this.f16298g.isEmpty()) {
                                    linkedHashSet.add(next);
                                }
                                break;
                            case 4:
                                if (!this.f16300i.isEmpty()) {
                                    linkedHashSet.add(next);
                                }
                                break;
                            case pv6.STRING_FIELD_NUMBER /* 5 */:
                                if (this.f16292a.f32286p && !this.f16303l.isEmpty()) {
                                    linkedHashSet.add(next);
                                }
                                break;
                            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                if (this.f16305n != null) {
                                    linkedHashSet.add(next);
                                }
                                break;
                            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                                linkedHashSet.add(next);
                                break;
                            default:
                                fr2.m3615n();
                                throw null;
                        }
                    }
                }
                this.f16306o = linkedHashSet;
                mf2 mf2Var2 = mf2.f22138k;
                this.f16307p = linkedHashSet.contains(mf2Var2) ? this.f16304m : wn2.f38991i;
                g05 g05Var = new g05();
                if (linkedHashSet.contains(mf2.f22137j)) {
                    for (ff2 ff2Var : this.f16299h) {
                        ng2 ng2Var2 = ff2Var.f9303d;
                        if (ng2Var2 != null) {
                            g05Var.put("album:" + ff2Var.f9300a, ng2Var2);
                        }
                    }
                }
                for (vk2 vk2Var : xb1.m12033M0(this.f16292a.f32282l, 5)) {
                    if (!this.f16306o.contains(mf2Var2)) {
                        if (this.f16306o.contains(mf2.f22142o)) {
                            String str2 = vk2Var.f37210a;
                            wj2 wj2Var = this.f16305n;
                            if (z14.m12812k(str2, wj2Var != null ? wj2Var.f38836a : null)) {
                            }
                        }
                    }
                    ng2 ng2Var3 = vk2Var.f37213d;
                    if (ng2Var3 != null) {
                        g05Var.put("track:" + vk2Var.f37210a, ng2Var3);
                    }
                }
                e68 e68Var = new e68();
                if (this.f16306o.contains(mf2.f22139l)) {
                    ArrayList arrayList6 = this.f16298g;
                    ArrayList arrayList7 = new ArrayList(yb1.m12566V(arrayList6, 10));
                    int size3 = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        Object obj7 = arrayList6.get(i8);
                        i8++;
                        arrayList7.add(((if2) obj7).f14471a);
                    }
                    e68Var.addAll(arrayList7);
                }
                if (this.f16306o.contains(mf2.f22140m)) {
                    List list4 = this.f16300i;
                    ArrayList arrayList8 = new ArrayList(yb1.m12566V(list4, 10));
                    Iterator it3 = list4.iterator();
                    while (it3.hasNext()) {
                        arrayList8.add(((ah2) it3.next()).f775b);
                    }
                    e68Var.addAll(arrayList8);
                }
                if (this.f16306o.contains(mf2.f22141n)) {
                    ArrayList arrayList9 = this.f16303l;
                    ArrayList arrayList10 = new ArrayList(yb1.m12566V(arrayList9, 10));
                    int size4 = arrayList9.size();
                    while (i < size4) {
                        Object obj8 = arrayList9.get(i);
                        i++;
                        arrayList10.add(((xf2) obj8).f40225a);
                    }
                    e68Var.addAll(arrayList10);
                }
                Object it4 = i15.m4836f(e68Var).iterator();
                while (((f05) it4).hasNext()) {
                    String str3 = (String) ((d05) it4).next();
                    if2 if2Var2 = (if2) this.f16297f.get(str3);
                    if (if2Var2 != null && (ng2Var = if2Var2.f14473c) != null) {
                        g05Var.put(str3, ng2Var);
                    }
                }
                this.f16308q = g05Var.m3887c();
                return;
            }
            Object next2 = it2.next();
            int i9 = i6 + 1;
            if (i6 < 0) {
                zl5.m13018R();
                throw null;
            }
            vk2 vk2Var2 = (vk2) next2;
            String str4 = vk2Var2.f37210a;
            String str5 = vk2Var2.f37211b;
            List list5 = vk2Var2.f37212c;
            ArrayList arrayList11 = new ArrayList();
            Iterator it5 = list5.iterator();
            while (it5.hasNext()) {
                if2 if2Var3 = (if2) this.f16297f.get((String) it5.next());
                String str6 = if2Var3 != null ? if2Var3.f14472b : null;
                if (str6 != null) {
                    arrayList11.add(str6);
                }
            }
            String strM12066q0 = xb1.m12066q0(arrayList11, ", ", null, null, null, 62);
            Long l3 = vk2Var2.f37215f;
            if (vk2Var2.f37213d != null) {
                strM11686e = wv8.m11686e("track:", vk2Var2.f37210a);
            }
            arrayList5.add(new wj2(i9, l3, str4, str5, strM12066q0, strM11686e));
            i6 = i9;
        }
    }
}
