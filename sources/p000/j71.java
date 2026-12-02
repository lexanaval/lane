package p000;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j71 implements Map.Entry, v64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15798i = 0;

    /* JADX INFO: renamed from: j */
    public Object f15799j;

    /* JADX INFO: renamed from: k */
    public Object f15800k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ s64 f15801l;

    public j71(rg8 rg8Var) {
        this.f15801l = rg8Var;
        Map.Entry entry = (Map.Entry) rg8Var.f39490m;
        entry.getClass();
        this.f15799j = entry.getKey();
        Map.Entry entry2 = (Map.Entry) rg8Var.f39490m;
        entry2.getClass();
        this.f15800k = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        switch (this.f15798i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (((String) this.f15800k).equals(entry.getKey()) && this.f15799j.equals(entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.f15798i) {
            case 0:
                return (String) this.f15800k;
            default:
                return this.f15799j;
        }
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        switch (this.f15798i) {
            case 0:
                return this.f15799j;
            default:
                return this.f15800k;
        }
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        switch (this.f15798i) {
            case 0:
                return ((String) this.f15800k).hashCode() ^ this.f15799j.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        byte b = this.f15798i;
        s64 s64Var = this.f15801l;
        switch (b) {
            case 0:
                obj.getClass();
                Object obj2 = this.f15799j;
                this.f15799j = obj;
                l71 l71Var = (l71) s64Var;
                int iM6582a = l71Var.m6582a((String) this.f15800k);
                if (iM6582a >= 0) {
                    l71Var.f19245j[iM6582a] = obj;
                }
                return obj2;
            default:
                rg8 rg8Var = (rg8) s64Var;
                fe8 fe8Var = (fe8) rg8Var.f39488k;
                if (fe8Var.m3484e().f7597d != rg8Var.f39487j) {
                    throw new ConcurrentModificationException();
                }
                Object obj3 = this.f15800k;
                fe8Var.put(this.f15799j, obj);
                this.f15800k = obj;
                return obj3;
        }
    }

    public final String toString() {
        switch (this.f15798i) {
            case 0:
                return ((String) this.f15800k) + '=' + this.f15799j;
            default:
                return super.toString();
        }
    }

    public j71(l71 l71Var, String str, Object obj) {
        this.f15801l = l71Var;
        this.f15800k = str;
        this.f15799j = obj;
    }
}
