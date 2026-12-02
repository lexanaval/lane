package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i71 extends AbstractC0264h1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13934i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ l71 f13935j;

    public /* synthetic */ i71(l71 l71Var, byte b) {
        this.f13934i = b;
        this.f13935j = l71Var;
    }

    @Override // p000.AbstractC0264h1
    /* JADX INFO: renamed from: a */
    public final int mo2805a() {
        byte b = this.f13934i;
        l71 l71Var = this.f13935j;
        switch (b) {
            case 0:
                break;
        }
        return l71Var.f19246k;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f13934i) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException("CaseInsensitiveMap.entries does not support add");
            default:
                ((String) obj).getClass();
                throw new UnsupportedOperationException("CaseInsensitiveMap.keys does not support add");
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f13934i) {
            case 0:
                if (o99.m7839J(obj)) {
                    return super.contains((Map.Entry) obj);
                }
                return false;
            default:
                if (!(obj instanceof String)) {
                    return false;
                }
                return this.f13935j.containsKey((String) obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.f13934i;
        l71 l71Var = this.f13935j;
        switch (b) {
            case 0:
                return new h71(l71Var, (byte) 0);
            default:
                return new h71(l71Var, (byte) 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f13934i) {
            case 0:
                if (o99.m7839J(obj)) {
                    return super.remove((Map.Entry) obj);
                }
                return false;
            default:
                if (obj instanceof String) {
                    return this.f13935j.remove((String) obj) != null;
                }
                return false;
        }
    }
}
