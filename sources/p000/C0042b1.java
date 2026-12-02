package p000;

import java.util.ListIterator;

/* JADX INFO: renamed from: b1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0042b1 extends C0002a1 implements ListIterator {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ AbstractC0117d1 f1945l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0042b1(AbstractC0117d1 abstractC0117d1, int i) {
        super(abstractC0117d1, (byte) 0);
        this.f1945l = abstractC0117d1;
        int iMo34a = abstractC0117d1.mo34a();
        if (i < 0 || i > iMo34a) {
            fr2.m3616o(tc5.m10167j(i, iMo34a, "index: ", ", size: "));
            throw null;
        }
        this.f26j = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f26j > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f26j;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            bf2.m1136e();
            return null;
        }
        int i = this.f26j - 1;
        this.f26j = i;
        return this.f1945l.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f26j - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
