package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a26 extends AbstractC0153e1 {

    /* JADX INFO: renamed from: k */
    public final Object[] f80k;

    /* JADX INFO: renamed from: l */
    public final r89 f81l;

    public a26(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(i, i2);
        this.f80k = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.f81l = new r89(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            bf2.m1136e();
            return null;
        }
        r89 r89Var = this.f81l;
        if (r89Var.hasNext()) {
            this.f6998i++;
            return r89Var.next();
        }
        int i = this.f6998i;
        this.f6998i = i + 1;
        return this.f80k[i - r89Var.f6999j];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            bf2.m1136e();
            return null;
        }
        int i = this.f6998i;
        r89 r89Var = this.f81l;
        int i2 = r89Var.f6999j;
        if (i <= i2) {
            this.f6998i = i - 1;
            return r89Var.previous();
        }
        int i3 = i - 1;
        this.f6998i = i3;
        return this.f80k[i3 - i2];
    }
}
