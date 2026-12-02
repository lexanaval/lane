package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g34 extends kc9 {

    /* JADX INFO: renamed from: j */
    public final Object f10442j;

    /* JADX INFO: renamed from: k */
    public boolean f10443k;

    public g34(Object obj) {
        super((byte) 0);
        this.f10442j = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f10443k;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f10443k) {
            bf2.m1136e();
            return null;
        }
        this.f10443k = true;
        return this.f10442j;
    }
}
