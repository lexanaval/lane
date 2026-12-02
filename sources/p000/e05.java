package p000;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e05 implements Map.Entry, v64 {

    /* JADX INFO: renamed from: i */
    public final g05 f6969i;

    /* JADX INFO: renamed from: j */
    public final int f6970j;

    /* JADX INFO: renamed from: k */
    public final int f6971k;

    public e05(g05 g05Var, int i) {
        g05Var.getClass();
        this.f6969i = g05Var;
        this.f6970j = i;
        this.f6971k = g05Var.f10311p;
    }

    /* JADX INFO: renamed from: a */
    public final void m2718a() {
        if (this.f6969i.f10311p != this.f6971k) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return z14.m12812k(entry.getKey(), getKey()) && z14.m12812k(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        m2718a();
        return this.f6969i.f10304i[this.f6970j];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        m2718a();
        Object[] objArr = this.f6969i.f10305j;
        objArr.getClass();
        return objArr[this.f6970j];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        m2718a();
        g05 g05Var = this.f6969i;
        g05Var.m3888d();
        Object[] objArr = g05Var.f10305j;
        if (objArr == null) {
            int length = g05Var.f10304i.length;
            if (length < 0) {
                fr2.m3618q("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            g05Var.f10305j = objArr;
        }
        int i = this.f6970j;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
