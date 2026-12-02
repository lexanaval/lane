package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l1a extends h1a implements NavigableMap {

    /* JADX INFO: renamed from: n */
    public static final l1a f18950n;

    /* JADX INFO: renamed from: k */
    public final transient t1a f18951k;

    /* JADX INFO: renamed from: l */
    public final transient g1a f18952l;

    /* JADX INFO: renamed from: m */
    public final transient l1a f18953m;

    static {
        t1a t1aVarM7069o = m1a.m7069o(p1a.f26653j);
        x0a x0aVar = g1a.f10361l;
        f18950n = new l1a(t1aVarM7069o, r1a.f29790o, null);
    }

    public l1a(t1a t1aVar, g1a g1aVar, l1a l1aVar) {
        this.f18951k = t1aVar;
        this.f18952l = g1aVar;
        this.f18953m = l1aVar;
    }

    /* JADX INFO: renamed from: c */
    public static l1a m6489c(TreeMap treeMap) {
        p1a p1aVar = p1a.f26653j;
        Comparator comparator = treeMap.comparator();
        int i = 1;
        int i2 = 0;
        boolean z = comparator == null || p1aVar == comparator;
        Collection collectionEntrySet = treeMap.entrySet();
        if (!(collectionEntrySet instanceof Collection)) {
            Iterator it = collectionEntrySet.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            collectionEntrySet = arrayList;
        }
        Map.Entry[] entryArr = (Map.Entry[]) collectionEntrySet.toArray(h1a.f12058j);
        int length = entryArr.length;
        if (length == 0) {
            return m6490d(p1aVar);
        }
        if (length == 1) {
            Map.Entry entry = entryArr[0];
            Objects.requireNonNull(entry);
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object[] objArr = {key};
            for (int i3 = 0; i3 < 1; i3++) {
                if (objArr[i3] == null) {
                    fr2.m3614m(ov6.m8185m(i3, "at index "));
                    return null;
                }
            }
            t1a t1aVar = new t1a(g1a.m3906m(1, objArr), p1aVar);
            Object[] objArr2 = {value};
            while (i2 < 1) {
                if (objArr2[i2] == null) {
                    fr2.m3614m(ov6.m8185m(i2, "at index "));
                    return null;
                }
                i2++;
            }
            return new l1a(t1aVar, g1a.m3906m(1, objArr2), null);
        }
        Object[] objArr3 = new Object[length];
        Object[] objArr4 = new Object[length];
        if (z) {
            while (i2 < length) {
                Map.Entry entry2 = entryArr[i2];
                Objects.requireNonNull(entry2);
                Object key2 = entry2.getKey();
                Object value2 = entry2.getValue();
                du4.m2540K(key2, value2);
                objArr3[i2] = key2;
                objArr4[i2] = value2;
                i2++;
            }
        } else {
            Arrays.sort(entryArr, 0, length, new vk4((byte) 26));
            Map.Entry entry3 = entryArr[0];
            Objects.requireNonNull(entry3);
            Object key3 = entry3.getKey();
            objArr3[0] = key3;
            Object value3 = entry3.getValue();
            objArr4[0] = value3;
            du4.m2540K(objArr3[0], value3);
            while (i < length) {
                Map.Entry entry4 = entryArr[i - 1];
                Objects.requireNonNull(entry4);
                Map.Entry entry5 = entryArr[i];
                Objects.requireNonNull(entry5);
                Object key4 = entry5.getKey();
                Object value4 = entry5.getValue();
                du4.m2540K(key4, value4);
                objArr3[i] = key4;
                objArr4[i] = value4;
                if (p1aVar.compare(key3, key4) == 0) {
                    fr2.m3618q(wv8.m11687f("Multiple entries with same key: ", String.valueOf(entry4), " and ", String.valueOf(entry5)));
                    return null;
                }
                i++;
                key3 = key4;
            }
        }
        return new l1a(new t1a(g1a.m3906m(length, objArr3), p1aVar), g1a.m3906m(length, objArr4), null);
    }

    /* JADX INFO: renamed from: d */
    public static l1a m6490d(Comparator comparator) {
        if (p1a.f26653j == comparator) {
            return f18950n;
        }
        t1a t1aVarM7069o = m1a.m7069o(comparator);
        x0a x0aVar = g1a.f10361l;
        return new l1a(t1aVarM7069o, r1a.f29790o, null);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        Map.Entry entryCeilingEntry = ceilingEntry(obj);
        if (entryCeilingEntry == null) {
            return null;
        }
        return entryCeilingEntry.getKey();
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return this.f18951k.f20688n;
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet descendingKeySet() {
        return this.f18951k.descendingSet();
    }

    @Override // java.util.NavigableMap
    public final /* bridge */ /* synthetic */ NavigableMap descendingMap() {
        l1a l1aVar = this.f18953m;
        if (l1aVar != null) {
            return l1aVar;
        }
        boolean zIsEmpty = isEmpty();
        t1a t1aVar = this.f18951k;
        if (!zIsEmpty) {
            return new l1a((t1a) t1aVar.descendingSet(), this.f18952l.mo2732k(), this);
        }
        Comparator comparator = t1aVar.f20688n;
        return m6490d((comparator instanceof q1a ? (q1a) comparator : new w0a(comparator)).mo8260a());
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: e */
    public final l1a headMap(Object obj, boolean z) {
        obj.getClass();
        return m6494h(0, this.f18951k.m10016p(obj, z));
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: f */
    public final l1a subMap(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.f18951k.f20688n.compare(obj, obj2) <= 0) {
            return headMap(obj2, z2).tailMap(obj, z);
        }
        fr2.m3618q(tt4.m10374I("expected fromKey <= toKey but %s > %s", obj, obj2));
        return null;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().mo4858k().get(0);
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.f18951k.first();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        Map.Entry entryFloorEntry = floorEntry(obj);
        if (entryFloorEntry == null) {
            return null;
        }
        return entryFloorEntry.getKey();
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: g */
    public final l1a tailMap(Object obj, boolean z) {
        obj.getClass();
        return m6494h(this.f18951k.m10017q(obj, z), this.f18952l.size());
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    @Override // p000.h1a, java.util.Map
    public final Object get(Object obj) {
        int iBinarySearch;
        t1a t1aVar = this.f18951k;
        if (obj != null) {
            try {
                iBinarySearch = Collections.binarySearch(t1aVar.f33260p, obj, t1aVar.f20688n);
                if (iBinarySearch < 0) {
                    iBinarySearch = -1;
                }
            } catch (ClassCastException unused) {
            }
        } else {
            iBinarySearch = -1;
        }
        if (iBinarySearch == -1) {
            return null;
        }
        return this.f18952l.get(iBinarySearch);
    }

    /* JADX INFO: renamed from: h */
    public final l1a m6494h(int i, int i2) {
        g1a g1aVar = this.f18952l;
        if (i == 0) {
            if (i2 == g1aVar.size()) {
                return this;
            }
            i = 0;
        }
        t1a t1aVar = this.f18951k;
        return i == i2 ? m6490d(t1aVar.f20688n) : new l1a(t1aVar.m10018r(i, i2), g1aVar.subList(i, i2), null);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        Map.Entry entryHigherEntry = higherEntry(obj);
        if (entryHigherEntry == null) {
            return null;
        }
        return entryHigherEntry.getKey();
    }

    @Override // java.util.Map, java.util.SortedMap
    public final /* synthetic */ Set keySet() {
        return this.f18951k;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().mo4858k().get(this.f18952l.size() - 1);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.f18951k.last();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        Map.Entry entryLowerEntry = lowerEntry(obj);
        if (entryLowerEntry == null) {
            return null;
        }
        return entryLowerEntry.getKey();
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet navigableKeySet() {
        return this.f18951k;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f18952l.size();
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* bridge */ /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // java.util.Map, java.util.SortedMap
    public final /* synthetic */ Collection values() {
        return this.f18952l;
    }
}
