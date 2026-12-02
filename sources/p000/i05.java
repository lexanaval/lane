package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class i05 implements Map.Entry, s64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13579i;

    /* JADX INFO: renamed from: j */
    public final Object f13580j;

    /* JADX INFO: renamed from: k */
    public final Object f13581k;

    public i05(String str, List list) {
        this.f13579i = (byte) 2;
        str.getClass();
        list.getClass();
        this.f13580j = str;
        this.f13581k = list;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        byte b = this.f13579i;
        Object obj2 = this.f13580j;
        switch (b) {
            case 0:
                Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && z14.m12812k(entry.getKey(), obj2) && z14.m12812k(entry.getValue(), getValue());
            case 1:
            default:
                return super.equals(obj);
            case 2:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry2 = (Map.Entry) obj;
                return z14.m12812k(entry2.getKey(), (String) obj2) && z14.m12812k(entry2.getValue(), (List) this.f13581k);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.f13579i) {
            case 0:
                return this.f13580j;
            case 1:
                return this.f13580j;
            default:
                return (String) this.f13580j;
        }
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.f13579i) {
            case 0:
                return this.f13581k;
            case 1:
                return this.f13581k;
            default:
                return (List) this.f13581k;
        }
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        byte b = this.f13579i;
        Object obj = this.f13580j;
        switch (b) {
            case 0:
                int iHashCode = obj != null ? obj.hashCode() : 0;
                Object value = getValue();
                return iHashCode ^ (value != null ? value.hashCode() : 0);
            case 1:
            default:
                return super.hashCode();
            case 2:
                return ((String) obj).hashCode() ^ ((List) this.f13581k).hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.f13579i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public final String toString() {
        byte b = this.f13579i;
        Object obj = this.f13580j;
        switch (b) {
            case 0:
                return obj + "=" + getValue();
            case 1:
            default:
                return super.toString();
            case 2:
                return ((String) obj) + '=' + ((List) this.f13581k);
        }
    }

    public /* synthetic */ i05(Object obj, Object obj2, byte b) {
        this.f13579i = b;
        this.f13580j = obj;
        this.f13581k = obj2;
    }
}
