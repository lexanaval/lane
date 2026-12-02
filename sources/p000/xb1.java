package p000;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class xb1 extends ac1 {
    /* JADX INFO: renamed from: A0 */
    public static void m12021A0(Collection collection, Iterable iterable) {
        collection.getClass();
        collection.removeAll(iterable instanceof Collection ? (Collection) iterable : m12040T0(iterable));
    }

    /* JADX INFO: renamed from: B0 */
    public static boolean m12022B0(List list, y73 y73Var) {
        int i;
        list.getClass();
        y73Var.getClass();
        if (!(list instanceof RandomAccess)) {
            if (!(list instanceof s64) || (list instanceof t64)) {
                return m12055f0(list, y73Var, true);
            }
            o99.m7850U(list, "kotlin.collections.MutableIterable");
            throw null;
        }
        int iM13046y = zl5.m13046y(list);
        if (iM13046y >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                Object obj = list.get(i2);
                if (!((Boolean) y73Var.mo37c(obj)).booleanValue()) {
                    if (i != i2) {
                        list.set(i, obj);
                    }
                    i++;
                }
                if (i2 == iM13046y) {
                    break;
                }
                i2++;
            }
        } else {
            i = 0;
        }
        if (i >= list.size()) {
            return false;
        }
        int size = list.size() - 1;
        if (i <= size) {
            while (true) {
                list.remove(size);
                if (size == i) {
                    break;
                }
                size--;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: C0 */
    public static Object m12023C0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.remove(0);
        }
        px7.m8571h("List is empty.");
        return null;
    }

    /* JADX INFO: renamed from: D0 */
    public static Object m12024D0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.remove(list.size() - 1);
        }
        px7.m8571h("List is empty.");
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public static Object m12025E0(AbstractList abstractList) {
        abstractList.getClass();
        if (abstractList.isEmpty()) {
            return null;
        }
        return abstractList.remove(abstractList.size() - 1);
    }

    /* JADX INFO: renamed from: F0 */
    public static final int m12026F0(int i, List list) {
        if (i >= 0 && i <= list.size() - 1) {
            return (list.size() - 1) - i;
        }
        StringBuilder sbM10175r = tc5.m10175r(i, "Element index ", " must be in range [");
        sbM10175r.append(new s04(0, list.size() - 1, 1));
        sbM10175r.append("].");
        throw new IndexOutOfBoundsException(sbM10175r.toString());
    }

    /* JADX INFO: renamed from: G0 */
    public static final int m12027G0(int i, List list) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        StringBuilder sbM10175r = tc5.m10175r(i, "Position index ", " must be in range [");
        sbM10175r.append(new s04(0, list.size(), 1));
        sbM10175r.append("].");
        throw new IndexOutOfBoundsException(sbM10175r.toString());
    }

    /* JADX INFO: renamed from: H0 */
    public static List m12028H0(Iterable iterable) {
        iterable.getClass();
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return m12040T0(iterable);
        }
        List listM12043W0 = m12043W0(iterable);
        Collections.reverse(listM12043W0);
        return listM12043W0;
    }

    /* JADX INFO: renamed from: I0 */
    public static Object m12029I0(List list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            px7.m8571h("List is empty.");
            return null;
        }
        if (size == 1) {
            return list.get(0);
        }
        fr2.m3618q("List has more than one element.");
        return null;
    }

    /* JADX INFO: renamed from: J0 */
    public static Object m12030J0(List list) {
        list.getClass();
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: K0 */
    public static List m12031K0(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List listM12043W0 = m12043W0(iterable);
            ac1.m223W(listM12043W0);
            return listM12043W0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m12040T0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        comparableArr.getClass();
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return r00.m9087g(array);
    }

    /* JADX INFO: renamed from: L0 */
    public static List m12032L0(Iterable iterable, Comparator comparator) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List listM12043W0 = m12043W0(iterable);
            ac1.m224X(listM12043W0, comparator);
            return listM12043W0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m12040T0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        array.getClass();
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        return listAsList;
    }

    /* JADX INFO: renamed from: M0 */
    public static List m12033M0(Iterable iterable, int i) {
        iterable.getClass();
        if (i < 0) {
            fr2.m3611j(tc5.m10168k(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return wn2.f38991i;
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return m12040T0(iterable);
            }
            if (i == 1) {
                return zl5.m13004D(m12057h0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return zl5.m13013M(arrayList);
    }

    /* JADX INFO: renamed from: N0 */
    public static List m12034N0(int i, List list) {
        list.getClass();
        if (i < 0) {
            fr2.m3611j(tc5.m10168k(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return wn2.f38991i;
        }
        int size = list.size();
        if (i >= size) {
            return m12040T0(list);
        }
        if (i == 1) {
            return zl5.m13004D(m12067r0(list));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: O0 */
    public static boolean[] m12035O0(List list) {
        boolean[] zArr = new boolean[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            zArr[i] = ((Boolean) it.next()).booleanValue();
            i++;
        }
        return zArr;
    }

    /* JADX INFO: renamed from: P0 */
    public static final void m12036P0(Iterable iterable, AbstractCollection abstractCollection) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public static double[] m12037Q0(List list) {
        double[] dArr = new double[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            dArr[i] = ((Number) it.next()).doubleValue();
            i++;
        }
        return dArr;
    }

    /* JADX INFO: renamed from: R0 */
    public static float[] m12038R0(Collection collection) {
        collection.getClass();
        float[] fArr = new float[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            fArr[i] = ((Number) it.next()).floatValue();
            i++;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: S0 */
    public static int[] m12039S0(List list) {
        int[] iArr = new int[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: T0 */
    public static List m12040T0(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return zl5.m13013M(m12043W0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return wn2.f38991i;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        return zl5.m13004D(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* JADX INFO: renamed from: U0 */
    public static long[] m12041U0(List list) {
        long[] jArr = new long[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = ((Number) it.next()).longValue();
            i++;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: V0 */
    public static ArrayList m12042V0(Collection collection) {
        collection.getClass();
        return new ArrayList(collection);
    }

    /* JADX INFO: renamed from: W0 */
    public static final List m12043W0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new ArrayList((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        m12036P0(iterable, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: X0 */
    public static Set m12044X0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m12036P0(iterable, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: Y */
    public static void m12045Y(Collection collection, Iterable iterable) {
        collection.getClass();
        iterable.getClass();
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public static Set m12046Y0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return i15.m4855y(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(s05.m9521t(collection.size()));
                m12036P0(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            m12036P0(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : i15.m4855y(linkedHashSet2.iterator().next());
            }
        }
        return co2.f4694i;
    }

    /* JADX INFO: renamed from: Z */
    public static q00 m12047Z(Iterable iterable) {
        iterable.getClass();
        return new q00(iterable, (byte) 1);
    }

    /* JADX INFO: renamed from: Z0 */
    public static jx3 m12048Z0(Iterable iterable) {
        iterable.getClass();
        return new jx3(new C0083c6(iterable, (byte) 18), (byte) 0);
    }

    /* JADX INFO: renamed from: a0 */
    public static ArrayList m12049a0(Iterable iterable, int i) {
        iterable.getClass();
        nv4.m7747f(i, i);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            it.getClass();
            Iterator itM3764m0 = !it.hasNext() ? vn2.f37327i : fy4.m3764m0(new ec8(i, i, it, null));
            while (itM3764m0.hasNext()) {
                arrayList.add((List) itM3764m0.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i) + (size % i == 0 ? 0 : 1));
        int i2 = 0;
        while (i2 >= 0 && i2 < size) {
            int i3 = size - i2;
            if (i <= i3) {
                i3 = i;
            }
            ArrayList arrayList3 = new ArrayList(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList3.add(list.get(i4 + i2));
            }
            arrayList2.add(arrayList3);
            i2 += i;
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: a1 */
    public static List m12050a1(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return wn2.f38991i;
        }
        ArrayList arrayList2 = new ArrayList();
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            arrayList2.add(new ox5(next, next2));
            next = next2;
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b0 */
    public static boolean m12051b0(Iterable iterable, Object obj) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        return m12062m0(iterable, obj) >= 0;
    }

    /* JADX INFO: renamed from: c0 */
    public static List m12052c0(Iterable iterable) {
        iterable.getClass();
        return m12040T0(m12044X0(iterable));
    }

    /* JADX INFO: renamed from: d0 */
    public static List m12053d0(Iterable iterable, int i) {
        ArrayList arrayList;
        Object objM12067r0;
        iterable.getClass();
        if (i < 0) {
            fr2.m3611j(tc5.m10168k(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return m12040T0(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i;
            if (size <= 0) {
                return wn2.f38991i;
            }
            if (size == 1) {
                if (iterable instanceof List) {
                    objM12067r0 = m12067r0((List) iterable);
                } else {
                    Iterator it = iterable.iterator();
                    if (!it.hasNext()) {
                        px7.m8571h("Collection is empty.");
                        return null;
                    }
                    Object next = it.next();
                    while (it.hasNext()) {
                        next = it.next();
                    }
                    objM12067r0 = next;
                }
                return zl5.m13004D(objM12067r0);
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i < size2) {
                        arrayList.add(list.get(i));
                        i++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i2 = 0;
        for (Object obj : iterable) {
            if (i2 >= i) {
                arrayList.add(obj);
            } else {
                i2++;
            }
        }
        return zl5.m13013M(arrayList);
    }

    /* JADX INFO: renamed from: e0 */
    public static List m12054e0(List list) {
        list.getClass();
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        return m12033M0(list, size);
    }

    /* JADX INFO: renamed from: f0 */
    public static final boolean m12055f0(Iterable iterable, y73 y73Var, boolean z) {
        Iterator it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((Boolean) y73Var.mo37c(it.next())).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: g0 */
    public static ArrayList m12056g0(Collection collection) {
        collection.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h0 */
    public static Object m12057h0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return m12058i0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        px7.m8571h("Collection is empty.");
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    public static Object m12058i0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(0);
        }
        px7.m8571h("List is empty.");
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public static Object m12059j0(Iterable iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public static Object m12060k0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: l0 */
    public static Object m12061l0(int i, List list) {
        list.getClass();
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    /* JADX INFO: renamed from: m0 */
    public static int m12062m0(Iterable iterable, Object obj) {
        iterable.getClass();
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i = 0;
        for (Object obj2 : iterable) {
            if (i < 0) {
                zl5.m13018R();
                throw null;
            }
            if (z14.m12812k(obj, obj2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: n0 */
    public static LinkedHashSet m12063n0(Iterable iterable, Iterable iterable2) {
        iterable.getClass();
        iterable2.getClass();
        Collection collectionM12040T0 = iterable2 instanceof Collection ? (Collection) iterable2 : m12040T0(iterable2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : iterable) {
            if (collectionM12040T0.contains(obj)) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: o0 */
    public static final void m12064o0(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, y73 y73Var) {
        iterable.getClass();
        charSequence2.getClass();
        sb.append(charSequence2);
        int i = 0;
        for (Object obj : iterable) {
            i++;
            if (i > 1) {
                sb.append(charSequence);
            }
            s85.m9658e(sb, obj, y73Var);
        }
        sb.append(charSequence3);
    }

    /* JADX INFO: renamed from: p0 */
    public static /* synthetic */ void m12065p0(Iterable iterable, StringBuilder sb, String str, y73 y73Var, int i) {
        CharSequence charSequence = (i & 4) != 0 ? "" : "Errors: ";
        if ((i & 64) != 0) {
            y73Var = null;
        }
        m12064o0(iterable, sb, str, charSequence, "", "...", y73Var);
    }

    /* JADX INFO: renamed from: q0 */
    public static String m12066q0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, String str, y73 y73Var, int i) {
        if ((i & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence3 = charSequence;
        CharSequence charSequence4 = (i & 2) != 0 ? "" : charSequence2;
        String str2 = (i & 4) != 0 ? "" : str;
        if ((i & 32) != 0) {
            y73Var = null;
        }
        iterable.getClass();
        charSequence3.getClass();
        charSequence4.getClass();
        StringBuilder sb = new StringBuilder();
        m12064o0(iterable, sb, charSequence3, charSequence4, str2, "...", y73Var);
        return sb.toString();
    }

    /* JADX INFO: renamed from: r0 */
    public static Object m12067r0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(list.size() - 1);
        }
        px7.m8571h("List is empty.");
        return null;
    }

    /* JADX INFO: renamed from: s0 */
    public static Object m12068s0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: t0 */
    public static Comparable m12069t0(Iterable iterable) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: u0 */
    public static Comparable m12070u0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: v0 */
    public static ArrayList m12071v0(Iterable iterable, Object obj) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList(yb1.m12566V(iterable, 10));
        boolean z = false;
        for (Object obj2 : iterable) {
            boolean z2 = true;
            if (!z && z14.m12812k(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w0 */
    public static ArrayList m12072w0(u81 u81Var, u81 u81Var2) {
        if (u81Var instanceof Collection) {
            return m12073x0((Collection) u81Var, u81Var2);
        }
        ArrayList arrayList = new ArrayList();
        m12045Y(arrayList, u81Var);
        m12045Y(arrayList, u81Var2);
        return arrayList;
    }

    /* JADX INFO: renamed from: x0 */
    public static ArrayList m12073x0(Collection collection, Iterable iterable) {
        collection.getClass();
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            m12045Y(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: y0 */
    public static ArrayList m12074y0(Collection collection, Object obj) {
        collection.getClass();
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    /* JADX INFO: renamed from: z0 */
    public static void m12075z0(Iterable iterable, y73 y73Var) {
        iterable.getClass();
        m12055f0(iterable, y73Var, true);
    }
}
