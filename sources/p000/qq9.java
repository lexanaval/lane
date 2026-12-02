package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qq9 extends ce7 implements Serializable {

    /* JADX INFO: renamed from: k */
    public int f29239k;

    /* JADX INFO: renamed from: l */
    public int f29240l;

    /* JADX INFO: renamed from: m */
    public int f29241m;

    /* JADX INFO: renamed from: n */
    public int f29242n;

    /* JADX INFO: renamed from: o */
    public int f29243o;

    /* JADX INFO: renamed from: p */
    public int f29244p;

    public qq9(int i, int i2) {
        int i3 = ~i;
        this.f29239k = i;
        this.f29240l = i2;
        this.f29241m = 0;
        this.f29242n = 0;
        this.f29243o = i3;
        this.f29244p = (i << 10) ^ (i2 >>> 4);
        if ((i | i2 | i3) == 0) {
            fr2.m3618q("Initial state must have at least one non-zero element.");
            throw null;
        }
        for (int i4 = 0; i4 < 64; i4++) {
            mo1687c();
        }
    }

    @Override // p000.ce7
    /* JADX INFO: renamed from: a */
    public final int mo1686a(int i) {
        return (mo1687c() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // p000.ce7
    /* JADX INFO: renamed from: c */
    public final int mo1687c() {
        int i = this.f29239k;
        int i2 = i ^ (i >>> 2);
        this.f29239k = this.f29240l;
        this.f29240l = this.f29241m;
        this.f29241m = this.f29242n;
        int i3 = this.f29243o;
        this.f29242n = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.f29243o = i4;
        int i5 = this.f29244p + 362437;
        this.f29244p = i5;
        return i4 + i5;
    }
}
