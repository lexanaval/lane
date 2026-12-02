package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class td3 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final gc8 f33745i;

    /* JADX INFO: renamed from: j */
    public final int f33746j;

    /* JADX INFO: renamed from: k */
    public int f33747k;

    /* JADX INFO: renamed from: l */
    public final int f33748l;

    public td3(gc8 gc8Var, int i, int i2) {
        this.f33745i = gc8Var;
        this.f33746j = i2;
        this.f33747k = i;
        this.f33748l = gc8Var.f10869p;
        if (gc8Var.f10868o) {
            ic8.m4973e();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f33747k < this.f33746j;
    }

    @Override // java.util.Iterator
    public final Object next() {
        gc8 gc8Var = this.f33745i;
        int i = gc8Var.f10869p;
        int i2 = this.f33748l;
        if (i != i2) {
            ic8.m4973e();
        }
        int i3 = this.f33747k;
        this.f33747k = gc8Var.f10862i[(i3 * 5) + 3] + i3;
        return new hc8(gc8Var, i3, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
