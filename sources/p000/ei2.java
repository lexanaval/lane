package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ei2 {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f7731j = 0;

    /* JADX INFO: renamed from: a */
    public final fh2 f7732a;

    /* JADX INFO: renamed from: b */
    public final sh2 f7733b;

    /* JADX INFO: renamed from: c */
    public final jj2 f7734c;

    /* JADX INFO: renamed from: d */
    public final ci2 f7735d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f7736e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f7737f;

    /* JADX INFO: renamed from: g */
    public final LinkedHashMap f7738g;

    /* JADX INFO: renamed from: h */
    public final String f7739h;

    /* JADX INFO: renamed from: i */
    public final ih2 f7740i;

    static {
        hh2 hh2Var = ih2.Companion;
        byte b = ci2.f4332g;
        int i = jj2.f16291r;
        rh2 rh2Var = sh2.Companion;
    }

    public ei2(fh2 fh2Var, List list) {
        fh2Var.getClass();
        list.getClass();
        this.f7732a = fh2Var;
        sh2 sh2Var = fh2Var.f9421a;
        this.f7733b = sh2Var;
        ak2 ak2Var = fh2Var.f9422b;
        jj2 jj2Var = new jj2(sh2Var, ak2Var.f959a, ak2Var.f964f);
        this.f7734c = jj2Var;
        this.f7735d = new ci2(jj2Var);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!nl8.m7654p0(((vh2) obj).f37080b)) {
                arrayList.add(obj);
            }
        }
        int iM9521t = s05.m9521t(yb1.m12566V(arrayList, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t < 16 ? 16 : iM9521t);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            linkedHashMap.put(((vh2) obj2).f37079a, obj2);
        }
        this.f7736e = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj3 : list) {
            String str = ((vh2) obj3).f37080b;
            Object arrayList2 = linkedHashMap2.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap2.put(str, arrayList2);
            }
            ((List) arrayList2).add(obj3);
        }
        this.f7737f = linkedHashMap2;
        List<vk2> list2 = this.f7733b.f32282l;
        int iM9521t2 = s05.m9521t(yb1.m12566V(list2, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iM9521t2 >= 16 ? iM9521t2 : 16);
        for (vk2 vk2Var : list2) {
            linkedHashMap3.put(vk2Var.f37210a, vk2Var.f37212c);
        }
        this.f7738g = linkedHashMap3;
        if2 if2Var = (if2) xb1.m12060k0(this.f7734c.f16298g);
        this.f7739h = if2Var != null ? if2Var.f14471a : null;
        ih2 ih2Var = this.f7732a.f9423c;
        if (ih2Var == null) {
            List listM12033M0 = xb1.m12033M0(this.f7733b.f32282l, 5);
            ff2 ff2Var = (ff2) xb1.m12060k0(this.f7734c.f16299h);
            String str2 = ff2Var != null ? ff2Var.f9300a : null;
            ArrayList arrayList3 = new ArrayList(yb1.m12566V(listM12033M0, 10));
            Iterator it = listM12033M0.iterator();
            while (it.hasNext()) {
                arrayList3.add(((vk2) it.next()).f37210a);
            }
            List listM2919d = m2919d(this, "Intro", arrayList3);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : listM12033M0) {
                vk2 vk2Var2 = (vk2) obj4;
                if (str2 != null && z14.m12812k(vk2Var2.f37214e, str2)) {
                    arrayList4.add(obj4);
                }
            }
            ArrayList arrayList5 = new ArrayList(yb1.m12566V(arrayList4, 10));
            int size2 = arrayList4.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj5 = arrayList4.get(i3);
                i3++;
                arrayList5.add(((vk2) obj5).f37210a);
            }
            List listM2919d2 = m2919d(this, "Album", arrayList5);
            ArrayList arrayList6 = new ArrayList();
            for (Object obj6 : listM12033M0) {
                if (xb1.m12051b0(((vk2) obj6).f37212c, this.f7739h)) {
                    arrayList6.add(obj6);
                }
            }
            ArrayList arrayList7 = new ArrayList(yb1.m12566V(arrayList6, 10));
            int size3 = arrayList6.size();
            while (i < size3) {
                Object obj7 = arrayList6.get(i);
                i++;
                arrayList7.add(((vk2) obj7).f37210a);
            }
            ih2Var = new ih2(listM2919d, listM2919d2, m2919d(this, "Artist", arrayList7));
        }
        this.f7740i = ih2Var;
    }

    /* JADX INFO: renamed from: d */
    public static final List m2919d(ei2 ei2Var, String str, ArrayList arrayList) {
        vh2 vh2Var = (vh2) ei2Var.f7736e.get(str);
        return vh2Var == null ? wn2.f38991i : xb1.m12040T0(xb1.m12044X0(xb1.m12073x0(zl5.m13004D(vh2Var.f37080b), arrayList)));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: f */
    public static final List m2920f(List list, ei2 ei2Var, List list2, List list3, String str) {
        switch (str.hashCode()) {
            case -1993889503:
                if (str.equals("Memory") && m2921g(ei2Var, "Memory")) {
                    return list3;
                }
                break;
            case -1984620013:
                if (str.equals("Months")) {
                    return list2;
                }
                break;
            case 63344207:
                if (str.equals("Album")) {
                    return ei2Var.f7740i.f14578b;
                }
                break;
            case 70809164:
                if (str.equals("Intro")) {
                    return list;
                }
                break;
            case 1969736551:
                if (str.equals("Artist")) {
                    return ei2Var.f7740i.f14579c;
                }
                break;
        }
        return wn2.f38991i;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m2921g(ei2 ei2Var, String str) {
        return ei2Var.f7732a.f9423c != null || ei2Var.f7736e.containsKey(str);
    }

    /* JADX INFO: renamed from: h */
    public static final Set m2922h(List list, LinkedHashMap linkedHashMap, ei2 ei2Var, String str) {
        String str2;
        String str3;
        if (!str.equals("Intro") && !str.equals("Months") && !str.equals("Memory")) {
            return co2.f4694i;
        }
        int iIndexOf = list.indexOf(str);
        Iterator it = new z05(xb1.m12033M0(list, iIndexOf)).iterator();
        do {
            ListIterator listIterator = (ListIterator) ((cr7) it).f5006j;
            str2 = null;
            if (!listIterator.hasPrevious()) {
                str3 = null;
                break;
            }
            str3 = (String) linkedHashMap.get((String) listIterator.previous());
        } while (str3 == null);
        Iterator it2 = xb1.m12053d0(list, iIndexOf + 1).iterator();
        while (it2.hasNext()) {
            String str4 = (String) linkedHashMap.get((String) it2.next());
            if (str4 != null) {
                str2 = str4;
                break;
            }
        }
        return i15.m4848r(ei2Var.m2927a(str3), ei2Var.m2927a(str2));
    }

    /* JADX INFO: renamed from: i */
    public static final String m2923i(ei2 ei2Var, Set set, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, List list, long j, Set set2, boolean z) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            String str = (String) obj2;
            if (!nl8.m7654p0(str) && !set.contains(str) && !linkedHashSet.contains(str) && !linkedHashSet2.contains(str)) {
                Long lM2929c = ei2Var.m2929c(str);
                if ((lM2929c != null ? lM2929c.longValue() : Long.MAX_VALUE) >= j) {
                    arrayList.add(obj2);
                }
            }
        }
        int i = 0;
        if (z && ei2Var.f7739h != null) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                if (!ei2Var.m2927a((String) obj3).f7224i.containsKey(ei2Var.f7739h)) {
                    arrayList2.add(obj3);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        int size2 = arrayList.size();
        loop2: while (true) {
            if (i >= size2) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            e68 e68VarM2927a = ei2Var.m2927a((String) obj);
            if (e68VarM2927a != null && e68VarM2927a.f7224i.isEmpty()) {
                break;
            }
            Object it = e68VarM2927a.iterator();
            do {
                if (!((f05) it).hasNext()) {
                    break loop2;
                }
            } while (!set2.contains((String) ((d05) it).next()));
        }
        String str2 = (String) obj;
        return str2 == null ? (String) xb1.m12060k0(arrayList) : str2;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ String m2924j(ei2 ei2Var, Set set, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, List list, long j) {
        return m2923i(ei2Var, set, linkedHashSet, linkedHashSet2, list, j, co2.f4694i, false);
    }

    /* JADX INFO: renamed from: k */
    public static final void m2925k(List list, LinkedHashMap linkedHashMap, LinkedHashSet linkedHashSet, ei2 ei2Var, Set set, LinkedHashSet linkedHashSet2, String str, List list2) {
        String strM2924j;
        if (!list.contains(str) || (strM2924j = m2924j(ei2Var, set, linkedHashSet, linkedHashSet2, list2, m2926l(list, ei2Var, str))) == null) {
            return;
        }
        linkedHashMap.put(str, strM2924j);
        linkedHashSet.add(strM2924j);
    }

    /* JADX INFO: renamed from: l */
    public static final long m2926l(List list, ei2 ei2Var, String str) {
        String str2 = (String) xb1.m12061l0(list.indexOf(str) + 1, list);
        ci2 ci2Var = ei2Var.f7735d;
        g05 g05Var = ci2Var.f4337e;
        long j = ci2Var.f4335c;
        if (str2 != null) {
            long jLongValue = ((Number) s05.m9516o(str2, g05Var)).longValue() + 2000;
            if (jLongValue <= j) {
                j = jLongValue;
            }
        }
        return j - ((Number) s05.m9516o(str, g05Var)).longValue();
    }

    /* JADX INFO: renamed from: a */
    public final e68 m2927a(String str) {
        e68 e68Var = new e68();
        Collection collection = (List) this.f7738g.get(str);
        if (collection == null) {
            collection = wn2.f38991i;
        }
        e68Var.addAll(collection);
        String str2 = this.f7739h;
        if (str2 != null && xb1.m12051b0(this.f7740i.f14579c, str)) {
            e68Var.add(str2);
        }
        return i15.m4836f(e68Var);
    }

    /* JADX INFO: renamed from: b */
    public final vh2 m2928b(String str, String str2) {
        Object next;
        String str3;
        List list = (List) this.f7737f.get(str2);
        if (list == null) {
            list = wn2.f38991i;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            vh2 vh2Var = (vh2) next;
            if (vh2Var.f37081c != null && (str3 = vh2Var.f37083e) != null && !nl8.m7654p0(str3)) {
                break;
            }
        }
        vh2 vh2Var2 = (vh2) next;
        if (vh2Var2 == null) {
            vh2Var2 = (vh2) xb1.m12060k0(list);
        }
        if (vh2Var2 == null) {
            return new vh2(str, str2, null, m2929c(str2), null);
        }
        Long lM2929c = m2929c(str2);
        String str4 = vh2Var2.f37080b;
        Long l = vh2Var2.f37081c;
        String str5 = vh2Var2.f37083e;
        str.getClass();
        str4.getClass();
        return new vh2(str, str4, l, lM2929c, str5);
    }

    /* JADX INFO: renamed from: c */
    public final Long m2929c(String str) {
        Long l;
        List list = (List) this.f7737f.get(str);
        if (list != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    l = null;
                    break;
                }
                l = ((vh2) it.next()).f37082d;
                if (l == null || l.longValue() <= 0) {
                    l = null;
                }
            } while (l == null);
            if (l != null) {
                return l;
            }
        }
        Long l2 = (Long) this.f7740i.f14581e.get(str);
        if (l2 == null || l2.longValue() <= 0) {
            return null;
        }
        return l2;
    }

    /* JADX INFO: renamed from: e */
    public final List m2930e(Set set) {
        ih2 ih2Var;
        String str;
        String str2;
        List list;
        String str3;
        String str4;
        List list2;
        ci2 ci2Var;
        String str5;
        String str6;
        LinkedHashMap linkedHashMap;
        String str7;
        String str8;
        set.getClass();
        ci2 ci2Var2 = this.f7735d;
        List list3 = ci2Var2.f4338f;
        fh2 fh2Var = this.f7732a;
        ih2 ih2Var2 = fh2Var.f9423c;
        wn2 wn2Var = wn2.f38991i;
        if (ih2Var2 == null && this.f7736e.isEmpty()) {
            return wn2Var;
        }
        List list4 = fh2Var.f9422b.f962d;
        int iM9521t = s05.m9521t(yb1.m12566V(list4, 10));
        if (iM9521t < 16) {
            iM9521t = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM9521t);
        for (Object obj : list4) {
            linkedHashMap2.put(Integer.valueOf(((xg2) obj).f40270a), obj);
        }
        List listM12032L0 = xb1.m12032L0(this.f7734c.f16300i, new j70(new di2(new j70(this, (byte) 1), linkedHashMap2), (byte) 2));
        ArrayList arrayList = new ArrayList();
        Iterator it = listM12032L0.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ih2Var = this.f7740i;
            if (!zHasNext) {
                break;
            }
            List list5 = (List) ih2Var.f14580d.get(String.valueOf(((ah2) it.next()).f774a));
            if (list5 == null) {
                list5 = wn2Var;
            }
            xb1.m12045Y(arrayList, list5);
        }
        List listM12040T0 = xb1.m12040T0(xb1.m12044X0(arrayList));
        sh2 sh2Var = this.f7733b;
        vk2 vk2Var = (vk2) xb1.m12060k0(sh2Var.f32282l);
        String str9 = (vk2Var == null || (str8 = vk2Var.f37210a) == null || !m2921g(this, "Tracks")) ? null : str8;
        ug2 ug2Var = sh2Var.f32287q;
        String str10 = (ug2Var == null || (str7 = ug2Var.f35636a) == null || !m2921g(this, "Memory")) ? null : str7;
        List listM12033M0 = xb1.m12033M0(ih2Var.f14577a, 20);
        List listM12040T1 = xb1.m12040T0(xb1.m12044X0(xb1.m12073x0(xb1.m12073x0(xb1.m12073x0(listM12033M0, listM12040T0), ih2Var.f14578b), ih2Var.f14579c)));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Object obj2 = "Memory";
        m2925k(list3, linkedHashMap3, linkedHashSet, this, set, linkedHashSet2, "Tracks", zl5.m13007G(str9));
        m2925k(list3, linkedHashMap3, linkedHashSet, this, set, linkedHashSet2, "Album", ih2Var.f14578b);
        m2925k(list3, linkedHashMap3, linkedHashSet, this, set, linkedHashSet2, "Artist", ih2Var.f14579c);
        m2925k(list3, linkedHashMap3, linkedHashSet, this, set, linkedHashSet2, "Memory", zl5.m13007G(str10));
        List list6 = list3;
        LinkedHashMap linkedHashMap4 = linkedHashMap3;
        ei2 ei2Var = this;
        if (list6.contains("Months")) {
            long jM2926l = m2926l(list6, ei2Var, "Months");
            String strM2924j = m2924j(ei2Var, set, linkedHashSet, linkedHashSet2, listM12040T0, jM2926l);
            if (strM2924j != null) {
                List list7 = listM12040T0;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list7) {
                    List list8 = list7;
                    if (!z14.m12812k((String) obj3, strM2924j)) {
                        arrayList2.add(obj3);
                    }
                    list7 = list8;
                }
                listM12040T0 = list7;
                ei2Var = this;
                str = m2924j(ei2Var, set, linkedHashSet, linkedHashSet2, arrayList2, jM2926l) == null ? strM2924j : null;
            } else {
                ei2Var = this;
                listM12040T0 = listM12040T0;
            }
        }
        Iterator it2 = list6.iterator();
        while (true) {
            str2 = "Intro";
            if (!it2.hasNext()) {
                break;
            }
            String str11 = (String) it2.next();
            List listM2920f = m2920f(listM12033M0, ei2Var, listM12040T0, listM12040T1, str11);
            long jM2926l2 = m2926l(list6, ei2Var, str11);
            List list9 = list6;
            Set setM2922h = m2922h(list9, linkedHashMap4, ei2Var, str11);
            boolean zEquals = str11.equals("Intro");
            String strM2923i = (String) linkedHashMap4.get(str11);
            if (strM2923i != null) {
                str4 = str;
                list2 = list9;
                ci2Var = ci2Var2;
                str5 = str9;
                str6 = str11;
                linkedHashMap = linkedHashMap4;
            } else if (!zEquals || str == null) {
                list2 = list9;
                ci2Var = ci2Var2;
                str6 = str11;
                str4 = str;
                str5 = str9;
                linkedHashMap = linkedHashMap4;
                ei2Var = this;
                strM2923i = m2923i(ei2Var, set, linkedHashSet, linkedHashSet2, listM2920f, jM2926l2, setM2922h, zEquals);
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : listM2920f) {
                    LinkedHashSet linkedHashSet3 = linkedHashSet;
                    if (!z14.m12812k((String) obj4, str)) {
                        arrayList3.add(obj4);
                    }
                    linkedHashSet = linkedHashSet3;
                }
                list2 = list9;
                str4 = str;
                ci2Var = ci2Var2;
                str5 = str9;
                str6 = str11;
                linkedHashMap = linkedHashMap4;
                strM2923i = m2923i(this, set, linkedHashSet, linkedHashSet2, arrayList3, jM2926l2, setM2922h, true);
                if (strM2923i == null) {
                    ei2Var = this;
                    strM2923i = m2923i(ei2Var, set, linkedHashSet, linkedHashSet2, listM2920f, jM2926l2, setM2922h, true);
                } else {
                    ei2Var = this;
                }
            }
            String str12 = strM2923i;
            if (str12 != null) {
                linkedHashMap.put(str6, str12);
                linkedHashSet2.add(str12);
            }
            linkedHashMap4 = linkedHashMap;
            str9 = str5;
            str = str4;
            ci2Var2 = ci2Var;
            list6 = list2;
        }
        List list10 = list6;
        ci2 ci2Var3 = ci2Var2;
        String str13 = str9;
        LinkedHashMap linkedHashMap5 = linkedHashMap4;
        if (linkedHashMap5.isEmpty()) {
            List listM13004D = zl5.m13004D("Tracks");
            ArrayList arrayList4 = new ArrayList();
            for (Object obj5 : list10) {
                if (!z14.m12812k((String) obj5, "Tracks")) {
                    arrayList4.add(obj5);
                }
            }
            ArrayList arrayListM12073x0 = xb1.m12073x0(listM13004D, arrayList4);
            int size = arrayListM12073x0.size();
            int i = 0;
            while (i < size) {
                i++;
                String str14 = (String) arrayListM12073x0.get(i);
                List list11 = list10;
                if (list11.contains(str14)) {
                    List listM13007G = z14.m12812k(str14, "Tracks") ? zl5.m13007G(str13) : z14.m12812k(str14, obj2) ? xb1.m12073x0(zl5.m13007G(str10), m2920f(listM12033M0, ei2Var, listM12040T0, listM12040T1, str14)) : m2920f(listM12033M0, ei2Var, listM12040T0, listM12040T1, str14);
                    ArrayList arrayList5 = arrayListM12073x0;
                    Object obj6 = obj2;
                    String str15 = str2;
                    String strM2924j2 = m2924j(ei2Var, set, linkedHashSet, linkedHashSet2, listM13007G, 1L);
                    if (strM2924j2 != null) {
                        return zl5.m13004D(ei2Var.m2928b(str14, strM2924j2));
                    }
                    list10 = list11;
                    str2 = str15;
                    arrayListM12073x0 = arrayList5;
                    obj2 = obj6;
                } else {
                    list10 = list11;
                }
            }
        }
        String str16 = str2;
        List list12 = list10;
        ArrayList<String> arrayList6 = new ArrayList();
        for (Object obj7 : list12) {
            if (linkedHashMap5.containsKey((String) obj7)) {
                arrayList6.add(obj7);
            }
        }
        int i2 = 0;
        for (String str17 : arrayList6) {
            int i3 = i2 + 1;
            String str18 = (String) s05.m9516o(str17, linkedHashMap5);
            String str19 = (String) xb1.m12061l0(i3, arrayList6);
            ci2 ci2Var4 = ci2Var3;
            g05 g05Var = ci2Var4.f4337e;
            str17.getClass();
            LinkedHashSet linkedHashSet4 = linkedHashSet;
            long j = ci2Var4.f4335c;
            if (str19 != null) {
                long jLongValue = ((Number) s05.m9516o(str19, g05Var)).longValue() + 2000;
                if (jLongValue <= j) {
                    j = jLongValue;
                }
            }
            long jLongValue2 = j - ((Number) s05.m9516o(str17, g05Var)).longValue();
            Long lM2929c = ei2Var.m2929c(str18);
            if ((lM2929c != null ? lM2929c.longValue() : Long.MAX_VALUE) < jLongValue2) {
                list = list12;
                linkedHashSet = linkedHashSet4;
                ci2Var3 = ci2Var4;
                str3 = str16;
                String strM2923i2 = m2923i(ei2Var, set, linkedHashSet, linkedHashSet2, m2920f(listM12033M0, ei2Var, listM12040T0, listM12040T1, str17), jLongValue2, m2922h(list12, linkedHashMap5, ei2Var, str17), str17.equals(str16));
                if (strM2923i2 != null) {
                    linkedHashSet.remove(str18);
                    linkedHashSet2.remove(str18);
                    linkedHashMap5.put(str17, strM2923i2);
                    linkedHashSet2.add(strM2923i2);
                }
            } else {
                list = list12;
                str3 = str16;
                linkedHashSet = linkedHashSet4;
                ci2Var3 = ci2Var4;
            }
            i2 = i3;
            str16 = str3;
            list12 = list;
        }
        ArrayList arrayList7 = new ArrayList(yb1.m12566V(arrayList6, 10));
        int size2 = arrayList6.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj8 = arrayList6.get(i4);
            i4++;
            String str20 = (String) obj8;
            arrayList7.add(ei2Var.m2928b(str20, (String) s05.m9516o(str20, linkedHashMap5)));
        }
        return arrayList7;
    }
}
