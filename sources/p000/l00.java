package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l00 implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: i */
    public int f18879i;

    /* JADX INFO: renamed from: j */
    public int f18880j = -1;

    /* JADX INFO: renamed from: k */
    public boolean f18881k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ n00 f18882l;

    public l00(n00 n00Var) {
        this.f18882l = n00Var;
        this.f18879i = n00Var.f9090k - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f18881k) {
            fr2.m3619r("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i = this.f18880j;
            n00 n00Var = this.f18882l;
            if (z14.m12812k(key, n00Var.m3377f(i)) && z14.m12812k(entry.getValue(), n00Var.m3380i(this.f18880j))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f18881k) {
            return this.f18882l.m3377f(this.f18880j);
        }
        fr2.m3619r("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f18881k) {
            return this.f18882l.m3380i(this.f18880j);
        }
        fr2.m3619r("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18880j < this.f18879i;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f18881k) {
            fr2.m3619r("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i = this.f18880j;
        n00 n00Var = this.f18882l;
        Object objM3377f = n00Var.m3377f(i);
        Object objM3380i = n00Var.m3380i(this.f18880j);
        return (objM3377f == null ? 0 : objM3377f.hashCode()) ^ (objM3380i != null ? objM3380i.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            bf2.m1136e();
            return null;
        }
        this.f18880j++;
        this.f18881k = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f18881k) {
            throw new IllegalStateException();
        }
        this.f18882l.m3378g(this.f18880j);
        this.f18880j--;
        this.f18879i--;
        this.f18881k = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f18881k) {
            return this.f18882l.m3379h(this.f18880j, obj);
        }
        fr2.m3619r("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
