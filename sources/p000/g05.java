package p000;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g05 implements Map, Serializable, w64 {

    /* JADX INFO: renamed from: v */
    public static final g05 f10303v;

    /* JADX INFO: renamed from: i */
    public Object[] f10304i;

    /* JADX INFO: renamed from: j */
    public Object[] f10305j;

    /* JADX INFO: renamed from: k */
    public int[] f10306k;

    /* JADX INFO: renamed from: l */
    public int[] f10307l;

    /* JADX INFO: renamed from: m */
    public int f10308m;

    /* JADX INFO: renamed from: n */
    public int f10309n;

    /* JADX INFO: renamed from: o */
    public int f10310o;

    /* JADX INFO: renamed from: p */
    public int f10311p;

    /* JADX INFO: renamed from: q */
    public int f10312q;

    /* JADX INFO: renamed from: r */
    public h05 f10313r;

    /* JADX INFO: renamed from: s */
    public k71 f10314s;

    /* JADX INFO: renamed from: t */
    public h05 f10315t;

    /* JADX INFO: renamed from: u */
    public boolean f10316u;

    static {
        g05 g05Var = new g05(0);
        g05Var.f10316u = true;
        f10303v = g05Var;
    }

    public g05(int i) {
        if (i < 0) {
            fr2.m3618q("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.f10304i = objArr;
        this.f10305j = null;
        this.f10306k = iArr;
        this.f10307l = new int[iHighestOneBit];
        this.f10308m = 2;
        this.f10309n = 0;
        this.f10310o = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    /* JADX INFO: renamed from: a */
    public final int m3886a(Object obj) {
        m3888d();
        while (true) {
            int iM3894j = m3894j(obj);
            int i = this.f10308m << 1;
            int length = this.f10307l.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.f10307l;
                int i3 = iArr[iM3894j];
                if (i3 == 0) {
                    int i4 = this.f10309n;
                    Object[] objArr = this.f10304i;
                    if (i4 >= objArr.length) {
                        m3891g(1);
                        break;
                    }
                    int i5 = i4 + 1;
                    this.f10309n = i5;
                    objArr[i4] = obj;
                    this.f10306k[i4] = iM3894j;
                    iArr[iM3894j] = i5;
                    this.f10312q++;
                    this.f10311p++;
                    if (i2 > this.f10308m) {
                        this.f10308m = i2;
                    }
                    return i4;
                }
                if (z14.m12812k(this.f10304i[i3 - 1], obj)) {
                    return -i3;
                }
                i2++;
                if (i2 > i) {
                    m3895k(this.f10307l.length << 1);
                    break;
                }
                iM3894j = iM3894j == 0 ? this.f10307l.length - 1 : iM3894j - 1;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final g05 m3887c() {
        m3888d();
        this.f10316u = true;
        if (this.f10312q > 0) {
            return this;
        }
        g05 g05Var = f10303v;
        g05Var.getClass();
        return g05Var;
    }

    @Override // java.util.Map
    public final void clear() {
        m3888d();
        int i = this.f10309n - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.f10306k;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.f10307l[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        cp4.m2010Q(this.f10304i, 0, this.f10309n);
        Object[] objArr = this.f10305j;
        if (objArr != null) {
            cp4.m2010Q(objArr, 0, this.f10309n);
        }
        this.f10312q = 0;
        this.f10309n = 0;
        this.f10311p++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return m3892h(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return m3893i(obj) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m3888d() {
        if (this.f10316u) {
            fr2.m3607c();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3889e(boolean z) {
        int i;
        Object[] objArr = this.f10305j;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.f10309n;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.f10306k;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.f10304i;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.f10307l[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        cp4.m2010Q(this.f10304i, i3, i);
        if (objArr != null) {
            cp4.m2010Q(objArr, i3, this.f10309n);
        }
        this.f10309n = i3;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        h05 h05Var = this.f10315t;
        if (h05Var != null) {
            return h05Var;
        }
        h05 h05Var2 = new h05(this, (byte) 0);
        this.f10315t = h05Var2;
        return h05Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.f10312q == map.size() && m3890f(map.entrySet());
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3890f(Collection collection) {
        boolean zM12812k;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iM3892h = m3892h(entry.getKey());
                    if (iM3892h < 0) {
                        zM12812k = false;
                    } else {
                        Object[] objArr = this.f10305j;
                        objArr.getClass();
                        zM12812k = z14.m12812k(objArr[iM3892h], entry.getValue());
                    }
                    if (!zM12812k) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m3891g(int i) {
        Object[] objArr = this.f10304i;
        int length = objArr.length;
        int i2 = this.f10309n;
        int i3 = length - i2;
        int i4 = i2 - this.f10312q;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            m3889e(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.f10304i = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.f10305j;
            this.f10305j = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.f10306k = Arrays.copyOf(this.f10306k, i6);
            int iHighestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (iHighestOneBit > this.f10307l.length) {
                m3895k(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iM3892h = m3892h(obj);
        if (iM3892h < 0) {
            return null;
        }
        Object[] objArr = this.f10305j;
        objArr.getClass();
        return objArr[iM3892h];
    }

    /* JADX INFO: renamed from: h */
    public final int m3892h(Object obj) {
        int iM3894j = m3894j(obj);
        int i = this.f10308m;
        while (true) {
            int i2 = this.f10307l[iM3894j];
            if (i2 == 0) {
                return -1;
            }
            int i3 = i2 - 1;
            if (z14.m12812k(this.f10304i[i3], obj)) {
                return i3;
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iM3894j = iM3894j == 0 ? this.f10307l.length - 1 : iM3894j - 1;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        d05 d05Var = new d05(this, (byte) 0);
        int i = 0;
        while (d05Var.hasNext()) {
            int i2 = d05Var.f8663i;
            g05 g05Var = (g05) d05Var.f8666l;
            if (i2 >= g05Var.f10309n) {
                bf2.m1136e();
                return 0;
            }
            d05Var.f8663i = i2 + 1;
            d05Var.f8664j = i2;
            Object obj = g05Var.f10304i[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = g05Var.f10305j;
            objArr.getClass();
            Object obj2 = objArr[d05Var.f8664j];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            d05Var.m3229d();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    /* JADX INFO: renamed from: i */
    public final int m3893i(Object obj) {
        int i = this.f10309n;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.f10306k[i] >= 0) {
                Object[] objArr = this.f10305j;
                objArr.getClass();
                if (z14.m12812k(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f10312q == 0;
    }

    /* JADX INFO: renamed from: j */
    public final int m3894j(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f10310o;
    }

    /* JADX INFO: renamed from: k */
    public final void m3895k(int i) {
        int[] iArr;
        this.f10311p++;
        int i2 = 0;
        if (this.f10309n > this.f10312q) {
            m3889e(false);
        }
        this.f10307l = new int[i];
        this.f10310o = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.f10309n) {
            int i3 = i2 + 1;
            int iM3894j = m3894j(this.f10304i[i2]);
            int i4 = this.f10308m;
            while (true) {
                iArr = this.f10307l;
                if (iArr[iM3894j] == 0) {
                    break;
                }
                i4--;
                if (i4 < 0) {
                    fr2.m3619r("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                iM3894j = iM3894j == 0 ? iArr.length - 1 : iM3894j - 1;
            }
            iArr[iM3894j] = i3;
            this.f10306k[i2] = iM3894j;
            i2 = i3;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        h05 h05Var = this.f10313r;
        if (h05Var != null) {
            return h05Var;
        }
        h05 h05Var2 = new h05(this, (byte) 1);
        this.f10313r = h05Var2;
        return h05Var2;
    }

    /* JADX INFO: renamed from: l */
    public final void m3896l(int i) {
        int i2;
        int i3;
        int iM3894j;
        int[] iArr;
        Object[] objArr = this.f10304i;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.f10305j;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int length = this.f10306k[i];
        loop0: while (true) {
            int i4 = length;
            int i5 = 0;
            do {
                length = length == 0 ? this.f10307l.length - 1 : length - 1;
                int[] iArr2 = this.f10307l;
                i2 = iArr2[length];
                i5++;
                if (i5 > this.f10308m) {
                    iArr2[i4] = 0;
                    break loop0;
                } else if (i2 == 0) {
                    iArr2[i4] = 0;
                    break loop0;
                } else {
                    i3 = i2 - 1;
                    iM3894j = m3894j(this.f10304i[i3]) - length;
                    iArr = this.f10307l;
                }
            } while ((iM3894j & (iArr.length - 1)) < i5);
            iArr[i4] = i2;
            this.f10306k[i3] = i4;
        }
        this.f10306k[i] = -1;
        this.f10312q--;
        this.f10311p++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        m3888d();
        int iM3886a = m3886a(obj);
        Object[] objArr = this.f10305j;
        if (objArr == null) {
            int length = this.f10304i.length;
            if (length < 0) {
                fr2.m3618q("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.f10305j = objArr;
        }
        if (iM3886a >= 0) {
            objArr[iM3886a] = obj2;
            return null;
        }
        int i = (-iM3886a) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        m3888d();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        m3891g(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iM3886a = m3886a(entry.getKey());
            Object[] objArr = this.f10305j;
            if (objArr == null) {
                int length = this.f10304i.length;
                if (length < 0) {
                    fr2.m3618q("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.f10305j = objArr;
                }
            }
            if (iM3886a >= 0) {
                objArr[iM3886a] = entry.getValue();
            } else {
                int i = (-iM3886a) - 1;
                if (!z14.m12812k(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        m3888d();
        int iM3892h = m3892h(obj);
        if (iM3892h < 0) {
            return null;
        }
        Object[] objArr = this.f10305j;
        objArr.getClass();
        Object obj2 = objArr[iM3892h];
        m3896l(iM3892h);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f10312q;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f10312q * 3) + 2);
        sb.append("{");
        int i = 0;
        d05 d05Var = new d05(this, (byte) 0);
        while (d05Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = d05Var.f8663i;
            g05 g05Var = (g05) d05Var.f8666l;
            if (i2 >= g05Var.f10309n) {
                bf2.m1136e();
                return null;
            }
            d05Var.f8663i = i2 + 1;
            d05Var.f8664j = i2;
            Object obj = g05Var.f10304i[i2];
            if (obj == g05Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = g05Var.f10305j;
            objArr.getClass();
            Object obj2 = objArr[d05Var.f8664j];
            if (obj2 == g05Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            d05Var.m3229d();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        k71 k71Var = this.f10314s;
        if (k71Var != null) {
            return k71Var;
        }
        k71 k71Var2 = new k71(this, (byte) 1);
        this.f10314s = k71Var2;
        return k71Var2;
    }

    public g05() {
        this(8);
    }
}
