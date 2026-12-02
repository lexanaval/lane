package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s68 {

    /* JADX INFO: renamed from: a */
    public int f31699a;

    /* JADX INFO: renamed from: b */
    public final int[] f31700b = new int[10];

    /* JADX INFO: renamed from: a */
    public final int m9638a() {
        if ((this.f31699a & 16) != 0) {
            return this.f31700b[4];
        }
        return 65535;
    }

    /* JADX INFO: renamed from: b */
    public final void m9639b(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f31700b;
            if (i < iArr.length) {
                this.f31699a |= 1 << i;
                iArr[i] = i2;
            }
        }
    }
}
