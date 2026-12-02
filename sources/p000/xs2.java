package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xs2 implements wq5 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40829i;

    /* JADX INFO: renamed from: j */
    public int f40830j;

    /* JADX INFO: renamed from: k */
    public int f40831k;

    public /* synthetic */ xs2(int i, int i2, byte b) {
        this.f40829i = b;
        this.f40830j = i;
        this.f40831k = i2;
    }

    @Override // p000.wq5
    /* JADX INFO: renamed from: c */
    public final int mo10782c(int i) {
        if (i >= 0 && i <= this.f40831k) {
            kf2.m6220E(i, this.f40830j, i);
        }
        return i;
    }

    @Override // p000.wq5
    /* JADX INFO: renamed from: l */
    public final int mo10783l(int i) {
        if (i >= 0 && i <= this.f40830j) {
            kf2.m6219D(i, this.f40831k, i);
        }
        return i;
    }

    public final String toString() {
        switch (this.f40829i) {
            case 1:
                return "MutableRange(start=" + this.f40830j + ", end=" + this.f40831k + ')';
            default:
                return super.toString();
        }
    }
}
