package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k1a extends i1a {

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ l1a f17147n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1a(l1a l1aVar) {
        super((byte) 1);
        this.f17147n = l1aVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.f17147n.get(entry.getKey());
        return obj2 != null && obj2.equals(entry.getValue());
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: h */
    public final kc9 mo3909h() {
        return mo4858k().listIterator(0);
    }

    @Override // p000.i1a, java.util.Collection, java.util.Set
    public final int hashCode() {
        return qu4.m8944A(this.f17147n.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return mo4858k().listIterator(0);
    }

    @Override // p000.i1a
    /* JADX INFO: renamed from: l */
    public final g1a mo4859l() {
        return new j1a(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f17147n.f18952l.size();
    }
}
