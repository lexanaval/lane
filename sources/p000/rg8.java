package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rg8 extends AbstractC0855x0 implements Iterator, s64 {

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ byte f30460o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rg8(fe8 fe8Var, Iterator it, byte b) {
        super(fe8Var, it);
        this.f30460o = b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f30460o) {
            case 0:
                m11735a();
                if (((Map.Entry) this.f39490m) != null) {
                    return new j71(this);
                }
                throw new IllegalStateException();
            case 1:
                Map.Entry entry = (Map.Entry) this.f39491n;
                if (entry == null) {
                    throw new IllegalStateException();
                }
                m11735a();
                return entry.getKey();
            default:
                Map.Entry entry2 = (Map.Entry) this.f39491n;
                if (entry2 == null) {
                    throw new IllegalStateException();
                }
                m11735a();
                return entry2.getValue();
        }
    }
}
