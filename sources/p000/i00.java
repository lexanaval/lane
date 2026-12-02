package p000;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i00 extends AbstractSet {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13568i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Map f13569j;

    public /* synthetic */ i00(Map map, byte b) {
        this.f13568i = b;
        this.f13569j = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f13568i) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((lc8) this.f13569j).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f13568i) {
            case 1:
                ((lc8) this.f13569j).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f13568i) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((lc8) this.f13569j).get(entry.getKey());
                Object value = entry.getValue();
                return obj2 == value || (obj2 != null && obj2.equals(value));
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.f13568i;
        Map map = this.f13569j;
        switch (b) {
            case 0:
                return new l00((n00) map);
            default:
                return new nc8((lc8) map);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f13568i) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((lc8) this.f13569j).remove(entry.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.f13568i;
        Map map = this.f13569j;
        switch (b) {
            case 0:
                return ((n00) map).f9090k;
            default:
                return ((lc8) map).size();
        }
    }
}
