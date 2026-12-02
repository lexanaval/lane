package p000;

import java.util.AbstractMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j1a extends g1a {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ k1a f15553m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1a(k1a k1aVar) {
        super((byte) 1);
        this.f15553m = k1aVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        l1a l1aVar = this.f15553m.f17147n;
        return new AbstractMap.SimpleImmutableEntry(l1aVar.f18951k.f33260p.get(i), l1aVar.f18952l.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15553m.f17147n.f18952l.size();
    }
}
