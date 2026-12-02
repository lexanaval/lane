package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r89 extends AbstractC0153e1 {

    /* JADX INFO: renamed from: k */
    public int f30155k;

    /* JADX INFO: renamed from: l */
    public Object[] f30156l;

    /* JADX INFO: renamed from: m */
    public boolean f30157m;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public r89(Object[] objArr, int i, int i2, int i3) {
        super(i, i2);
        this.f30155k = i3;
        Object[] objArr2 = new Object[i3];
        this.f30156l = objArr2;
        ?? r5 = i == i2 ? 1 : 0;
        this.f30157m = r5;
        objArr2[0] = objArr;
        m9210c(i - r5, 1);
    }

    /* JADX INFO: renamed from: a */
    public final Object m9209a() {
        int i = this.f6998i & 31;
        Object obj = this.f30156l[this.f30155k - 1];
        obj.getClass();
        return ((Object[]) obj)[i];
    }

    /* JADX INFO: renamed from: c */
    public final void m9210c(int i, int i2) {
        int i3 = (this.f30155k - i2) * 5;
        while (i2 < this.f30155k) {
            Object[] objArr = this.f30156l;
            Object obj = objArr[i2 - 1];
            obj.getClass();
            objArr[i2] = ((Object[]) obj)[m15.m7060u(i, i3)];
            i3 -= 5;
            i2++;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m9211d(int i) {
        int i2 = 0;
        while (m15.m7060u(this.f6998i, i2) == i) {
            i2 += 5;
        }
        if (i2 > 0) {
            m9210c(this.f6998i, ((this.f30155k - 1) - (i2 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            bf2.m1136e();
            return null;
        }
        Object objM9209a = m9209a();
        int i = this.f6998i + 1;
        this.f6998i = i;
        if (i == this.f6999j) {
            this.f30157m = true;
            return objM9209a;
        }
        m9211d(0);
        return objM9209a;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            bf2.m1136e();
            return null;
        }
        this.f6998i--;
        if (this.f30157m) {
            this.f30157m = false;
            return m9209a();
        }
        m9211d(31);
        return m9209a();
    }
}
