package p000;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lc8 extends AbstractMap {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f19538n = 0;

    /* JADX INFO: renamed from: i */
    public List f19539i;

    /* JADX INFO: renamed from: j */
    public Map f19540j;

    /* JADX INFO: renamed from: k */
    public boolean f19541k;

    /* JADX INFO: renamed from: l */
    public volatile i00 f19542l;

    /* JADX INFO: renamed from: m */
    public Map f19543m;

    /* JADX INFO: renamed from: g */
    public static lc8 m6727g() {
        lc8 lc8Var = new lc8();
        lc8Var.f19539i = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        lc8Var.f19540j = map;
        lc8Var.f19543m = map;
        return lc8Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final int m6728a(Comparable comparable) {
        int i;
        int i2;
        int i3;
        int iCompareTo;
        int size = this.f19539i.size();
        int i4 = size - 1;
        if (i4 < 0) {
            i = 0;
            while (i <= i4) {
                i3 = (i + i4) / 2;
                iCompareTo = comparable.compareTo(((mc8) this.f19539i.get(i3)).f22011i);
                if (iCompareTo < 0) {
                    i4 = i3 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i3;
                    }
                    i = i3 + 1;
                }
            }
            i2 = i + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((mc8) this.f19539i.get(i4)).f22011i);
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i4;
                }
                i = 0;
                while (i <= i4) {
                    i3 = (i + i4) / 2;
                    iCompareTo = comparable.compareTo(((mc8) this.f19539i.get(i3)).f22011i);
                    if (iCompareTo < 0) {
                        i4 = i3 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i3;
                        }
                        i = i3 + 1;
                    }
                }
                i2 = i + 1;
            }
        }
        return -i2;
    }

    /* JADX INFO: renamed from: c */
    public final void m6729c() {
        if (this.f19541k) {
            fr2.m3607c();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m6729c();
        if (!this.f19539i.isEmpty()) {
            this.f19539i.clear();
        }
        if (this.f19540j.isEmpty()) {
            return;
        }
        this.f19540j.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m6728a(comparable) >= 0 || this.f19540j.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Map.Entry m6730d(int i) {
        return (Map.Entry) this.f19539i.get(i);
    }

    /* JADX INFO: renamed from: e */
    public final Set m6731e() {
        return this.f19540j.isEmpty() ? Collections.EMPTY_SET : this.f19540j.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f19542l == null) {
            this.f19542l = new i00(this, (byte) 1);
        }
        return this.f19542l;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lc8)) {
            return super.equals(obj);
        }
        lc8 lc8Var = (lc8) obj;
        int size = size();
        if (size == lc8Var.size()) {
            int size2 = this.f19539i.size();
            if (size2 != lc8Var.f19539i.size()) {
                return ((AbstractSet) entrySet()).equals(lc8Var.entrySet());
            }
            for (int i = 0; i < size2; i++) {
                if (m6730d(i).equals(lc8Var.m6730d(i))) {
                }
            }
            if (size2 != size) {
                return this.f19540j.equals(lc8Var.f19540j);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final SortedMap m6732f() {
        m6729c();
        if (this.f19540j.isEmpty() && !(this.f19540j instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f19540j = treeMap;
            this.f19543m = treeMap.descendingMap();
        }
        return (SortedMap) this.f19540j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM6728a = m6728a(comparable);
        return iM6728a >= 0 ? ((mc8) this.f19539i.get(iM6728a)).f22012j : this.f19540j.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m6729c();
        int iM6728a = m6728a(comparable);
        if (iM6728a >= 0) {
            return ((mc8) this.f19539i.get(iM6728a)).setValue(obj);
        }
        m6729c();
        if (this.f19539i.isEmpty() && !(this.f19539i instanceof ArrayList)) {
            this.f19539i = new ArrayList(16);
        }
        int i = -(iM6728a + 1);
        if (i >= 16) {
            return m6732f().put(comparable, obj);
        }
        if (this.f19539i.size() == 16) {
            mc8 mc8Var = (mc8) this.f19539i.remove(15);
            m6732f().put(mc8Var.f22011i, mc8Var.f22012j);
        }
        this.f19539i.add(i, new mc8(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f19539i.size();
        int iHashCode = 0;
        for (int i = 0; i < size; i++) {
            iHashCode += ((mc8) this.f19539i.get(i)).hashCode();
        }
        return this.f19540j.size() > 0 ? this.f19540j.hashCode() + iHashCode : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final Object m6734i(int i) {
        m6729c();
        Object obj = ((mc8) this.f19539i.remove(i)).f22012j;
        if (!this.f19540j.isEmpty()) {
            Iterator it = m6732f().entrySet().iterator();
            List list = this.f19539i;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new mc8(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m6729c();
        Comparable comparable = (Comparable) obj;
        int iM6728a = m6728a(comparable);
        if (iM6728a >= 0) {
            return m6734i(iM6728a);
        }
        if (this.f19540j.isEmpty()) {
            return null;
        }
        return this.f19540j.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f19540j.size() + this.f19539i.size();
    }
}
