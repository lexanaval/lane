package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u01 extends AbstractC0153e1 {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f34924k = 1;

    /* JADX INFO: renamed from: l */
    public final Object f34925l;

    public u01(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.f34925l = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f34924k) {
            case 0:
                if (!hasNext()) {
                    bf2.m1136e();
                    return null;
                }
                Object[] objArr = (Object[]) this.f34925l;
                int i = this.f6998i;
                this.f6998i = i + 1;
                return objArr[i];
            default:
                if (hasNext()) {
                    this.f6998i++;
                    return this.f34925l;
                }
                bf2.m1136e();
                return null;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f34924k) {
            case 0:
                if (!hasPrevious()) {
                    bf2.m1136e();
                    return null;
                }
                Object[] objArr = (Object[]) this.f34925l;
                int i = this.f6998i - 1;
                this.f6998i = i;
                return objArr[i];
            default:
                if (hasPrevious()) {
                    this.f6998i--;
                    return this.f34925l;
                }
                bf2.m1136e();
                return null;
        }
    }

    public u01(int i, Object obj) {
        super(i, 1);
        this.f34925l = obj;
    }
}
