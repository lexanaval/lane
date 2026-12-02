package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ph4 implements jg8 {

    /* JADX INFO: renamed from: i */
    public final byte f27285i;

    /* JADX INFO: renamed from: j */
    public final short f27286j;

    /* JADX INFO: renamed from: k */
    public final ky5 f27287k;

    /* JADX INFO: renamed from: l */
    public int f27288l;

    /* JADX WARN: Multi-variable type inference failed */
    public ph4(int i, int i2, int i3) {
        this.f27285i = i2;
        this.f27286j = i3;
        int i4 = (i / i2) * i2;
        this.f27287k = new ky5(nv4.m7740D(Math.max(i4 - i3, 0), i4 + i2 + i3), fv7.f10100e0);
        this.f27288l = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m8430a(int i) {
        if (i != this.f27288l) {
            this.f27288l = i;
            byte b = this.f27285i;
            int i2 = (i / b) * b;
            short s = this.f27286j;
            this.f27287k.setValue(nv4.m7740D(Math.max(i2 - s, 0), i2 + b + s));
        }
    }

    @Override // p000.jg8
    public final Object getValue() {
        return (s04) this.f27287k.getValue();
    }
}
