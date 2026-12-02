package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r04 extends l04 {

    /* JADX INFO: renamed from: i */
    public final int f29675i;

    /* JADX INFO: renamed from: j */
    public final int f29676j;

    /* JADX INFO: renamed from: k */
    public boolean f29677k;

    /* JADX INFO: renamed from: l */
    public int f29678l;

    public r04(int i, int i2, int i3) {
        this.f29675i = i3;
        this.f29676j = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.f29677k = z;
        this.f29678l = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f29677k;
    }

    @Override // p000.l04
    public final int nextInt() {
        int i = this.f29678l;
        if (i != this.f29676j) {
            this.f29678l = this.f29675i + i;
            return i;
        }
        if (this.f29677k) {
            this.f29677k = false;
            return i;
        }
        bf2.m1136e();
        return 0;
    }
}
