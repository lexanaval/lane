package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class te5 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f33858a;

    /* JADX INFO: renamed from: b */
    public final jl9 f33859b;

    public te5(LinkedHashMap linkedHashMap, boolean z) {
        this.f33858a = linkedHashMap;
        this.f33859b = new jl9(z);
    }

    /* JADX INFO: renamed from: a */
    public final Map m10257a() {
        ox5 ox5Var;
        Set<Map.Entry> setEntrySet = this.f33858a.entrySet();
        int iM9521t = s05.m9521t(yb1.m12566V(setEntrySet, 10));
        if (iM9521t < 16) {
            iM9521t = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                ox5Var = new ox5(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                ox5Var = new ox5(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(ox5Var.f26456i, ox5Var.f26457j);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: b */
    public final void m10258b() {
        if (((AtomicBoolean) this.f33859b.f16407j).get()) {
            fr2.m3619r("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m10259c(fv6 fv6Var) {
        fv6Var.getClass();
        Object obj = this.f33858a.get(fv6Var);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: d */
    public final void m10260d(fv6 fv6Var) {
        fv6Var.getClass();
        m10258b();
        this.f33858a.remove(fv6Var);
    }

    /* JADX INFO: renamed from: e */
    public final void m10261e(fv6 fv6Var, Object obj) {
        fv6Var.getClass();
        m10262f(fv6Var, obj);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    public final boolean equals(Object obj) {
        boolean zM12812k;
        if (obj instanceof te5) {
            LinkedHashMap linkedHashMap = ((te5) obj).f33858a;
            LinkedHashMap linkedHashMap2 = this.f33858a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    zM12812k = z14.m12812k(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    zM12812k = true;
                                } else {
                                    zM12812k = false;
                                }
                            } else {
                                zM12812k = false;
                            }
                            if (!zM12812k) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m10262f(fv6 fv6Var, Object obj) {
        fv6Var.getClass();
        m10258b();
        if (obj == null) {
            m10260d(fv6Var);
            return;
        }
        boolean z = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.f33858a;
        if (z) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(xb1.m12046Y0((Set) obj));
            setUnmodifiableSet.getClass();
            linkedHashMap.put(fv6Var, setUnmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(fv6Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(fv6Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    public final int hashCode() {
        Iterator it = this.f33858a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return xb1.m12066q0(this.f33858a.entrySet(), ",\n", "{\n", "\n}", new yx4((byte) 11), 24);
    }

    public /* synthetic */ te5(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
