package p000;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l71 implements Map, w64 {

    /* JADX INFO: renamed from: q */
    public static final String[] f19241q = new String[0];

    /* JADX INFO: renamed from: r */
    public static final Object[] f19242r = new Object[0];

    /* JADX INFO: renamed from: s */
    public static final int[] f19243s = new int[0];

    /* JADX INFO: renamed from: i */
    public String[] f19244i;

    /* JADX INFO: renamed from: j */
    public Object[] f19245j;

    /* JADX INFO: renamed from: k */
    public int f19246k;

    /* JADX INFO: renamed from: l */
    public int[] f19247l;

    /* JADX INFO: renamed from: m */
    public int f19248m;

    /* JADX INFO: renamed from: n */
    public i71 f19249n;

    /* JADX INFO: renamed from: o */
    public i71 f19250o;

    /* JADX INFO: renamed from: p */
    public k71 f19251p;

    /* JADX INFO: renamed from: a */
    public final int m6582a(String str) {
        if (this.f19246k == 0) {
            return -1;
        }
        int iM55i = a25.m55i(str);
        int length = this.f19244i.length;
        while (true) {
            int i = iM55i & (length - 1);
            String str2 = this.f19244i[i];
            if (str2 == null) {
                return -1;
            }
            if (str2.equalsIgnoreCase(str)) {
                return i;
            }
            iM55i = i + 1;
            length = this.f19244i.length;
        }
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: c */
    public final Object put(Object obj, String str) {
        int i;
        int[] iArr;
        String str2;
        str.getClass();
        obj.getClass();
        int i2 = 0;
        if (this.f19244i == f19241q) {
            this.f19244i = new String[8];
            this.f19245j = new Object[8];
            int[] iArr2 = new int[8];
            for (int i3 = 0; i3 < 8; i3++) {
                iArr2[i3] = -1;
            }
            this.f19247l = iArr2;
        }
        int iM55i = a25.m55i(str);
        int length = (this.f19244i.length - 1) & iM55i;
        while (true) {
            String str3 = this.f19244i[length];
            if (str3 == null) {
                int i4 = this.f19246k << 2;
                String[] strArr = this.f19244i;
                if (i4 >= strArr.length * 3) {
                    int length2 = strArr.length << 1;
                    Object[] objArr = this.f19245j;
                    int[] iArr3 = this.f19247l;
                    int i5 = this.f19248m;
                    this.f19244i = new String[length2];
                    this.f19245j = new Object[length2];
                    int[] iArr4 = new int[length2];
                    for (int i6 = 0; i6 < length2; i6++) {
                        iArr4[i6] = -1;
                    }
                    this.f19247l = iArr4;
                    this.f19246k = 0;
                    this.f19248m = 0;
                    for (int i7 = 0; i7 < i5; i7++) {
                        int i8 = iArr3[i7];
                        if (i8 >= 0 && (str2 = strArr[i8]) != null) {
                            Object obj2 = objArr[i8];
                            obj2.getClass();
                            put(obj2, str2);
                        }
                    }
                }
                int length3 = this.f19244i.length;
                while (true) {
                    i = iM55i & (length3 - 1);
                    String[] strArr2 = this.f19244i;
                    if (strArr2[i] == null) {
                        break;
                    }
                    iM55i = i + 1;
                    length3 = strArr2.length;
                }
                int i9 = this.f19248m;
                if (i9 == this.f19247l.length && i9 != 0) {
                    int i10 = 0;
                    while (true) {
                        iArr = this.f19247l;
                        if (i2 >= i9) {
                            break;
                        }
                        int i11 = iArr[i2];
                        if (i11 >= 0 && this.f19244i[i11] != null) {
                            iArr[i10] = i11;
                            i10++;
                        }
                        i2++;
                    }
                    int length4 = iArr.length;
                    for (int i12 = i10; i12 < length4; i12++) {
                        this.f19247l[i12] = -1;
                    }
                    this.f19248m = i10;
                    i9 = i10;
                }
                this.f19244i[i] = str;
                this.f19245j[i] = obj;
                int[] iArr5 = this.f19247l;
                this.f19248m = i9 + 1;
                iArr5[i9] = i;
                this.f19246k++;
                return null;
            }
            if (str3.equalsIgnoreCase(str)) {
                Object[] objArr2 = this.f19245j;
                Object obj3 = objArr2[length];
                objArr2[length] = obj;
                return obj3;
            }
            length = (length + 1) & (this.f19244i.length - 1);
        }
    }

    @Override // java.util.Map
    public final void clear() {
        if (this.f19246k > 0) {
            String[] strArr = this.f19244i;
            r00.m9052D(0, strArr.length, null, strArr);
            Object[] objArr = this.f19245j;
            r00.m9052D(0, objArr.length, null, objArr);
            int[] iArr = this.f19247l;
            int length = iArr.length;
            iArr.getClass();
            Arrays.fill(iArr, 0, length, -1);
            this.f19246k = 0;
            this.f19248m = 0;
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return (obj instanceof String) && m6582a((String) obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (obj == null || this.f19246k == 0) {
            return false;
        }
        int length = this.f19245j.length;
        for (int i = 0; i < length; i++) {
            if (this.f19244i[i] != null && z14.m12812k(this.f19245j[i], obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        i71 i71Var = this.f19250o;
        if (i71Var != null) {
            return i71Var;
        }
        i71 i71Var2 = new i71(this, (byte) 0);
        this.f19250o = i71Var2;
        return i71Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l71)) {
            return false;
        }
        l71 l71Var = (l71) obj;
        if (l71Var.f19246k != this.f19246k) {
            return false;
        }
        int length = this.f19244i.length;
        for (int i = 0; i < length; i++) {
            String str = this.f19244i[i];
            if (str != null) {
                if (!z14.m12812k(l71Var.get(str), this.f19245j[i])) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iM6582a;
        if ((obj instanceof String) && (iM6582a = m6582a((String) obj)) >= 0) {
            return this.f19245j[iM6582a];
        }
        return null;
    }

    @Override // java.util.Map
    public final int hashCode() {
        int length = this.f19244i.length;
        int iHashCode = 0;
        for (int i = 0; i < length; i++) {
            String str = this.f19244i[i];
            if (str != null) {
                int iM55i = a25.m55i(str);
                Object obj = this.f19245j[i];
                iHashCode += iM55i ^ (obj != null ? obj.hashCode() : 0);
            }
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f19246k == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        i71 i71Var = this.f19249n;
        if (i71Var != null) {
            return i71Var;
        }
        i71 i71Var2 = new i71(this, (byte) 1);
        this.f19249n = i71Var2;
        return i71Var2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getValue(), (String) entry.getKey());
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        int iM6582a;
        int i;
        if (!(obj instanceof String) || (iM6582a = m6582a((String) obj)) < 0) {
            return null;
        }
        Object obj2 = this.f19245j[iM6582a];
        int i2 = this.f19248m;
        for (int i3 = 0; i3 < i2; i3++) {
            int[] iArr = this.f19247l;
            if (iArr[i3] == iM6582a) {
                iArr[i3] = -1;
                break;
            }
        }
        String[] strArr = this.f19244i;
        strArr[iM6582a] = null;
        this.f19245j[iM6582a] = null;
        this.f19246k--;
        int i4 = iM6582a + 1;
        int length = strArr.length;
        while (true) {
            int i5 = i4 & (length - 1);
            String[] strArr2 = this.f19244i;
            String str = strArr2[i5];
            if (str == null) {
                return obj2;
            }
            Object[] objArr = this.f19245j;
            Object obj3 = objArr[i5];
            strArr2[i5] = null;
            objArr[i5] = null;
            this.f19246k--;
            obj3.getClass();
            int iM55i = a25.m55i(str);
            int length2 = this.f19244i.length;
            while (true) {
                i = iM55i & (length2 - 1);
                String[] strArr3 = this.f19244i;
                String str2 = strArr3[i];
                if (str2 == null) {
                    strArr3[i] = str;
                    this.f19245j[i] = obj3;
                    this.f19246k++;
                    break;
                }
                if (str2.equalsIgnoreCase(str)) {
                    this.f19245j[i] = obj3;
                    break;
                }
                iM55i = i + 1;
                length2 = this.f19244i.length;
            }
            int i6 = this.f19248m;
            for (int i7 = 0; i7 < i6; i7++) {
                int[] iArr2 = this.f19247l;
                if (iArr2[i7] == i5) {
                    iArr2[i7] = i;
                    break;
                }
            }
            i4 = i5 + 1;
            length = this.f19244i.length;
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.f19246k;
    }

    @Override // java.util.Map
    public final Collection values() {
        k71 k71Var = this.f19251p;
        if (k71Var != null) {
            return k71Var;
        }
        k71 k71Var2 = new k71(this);
        this.f19251p = k71Var2;
        return k71Var2;
    }
}
