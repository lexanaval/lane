package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ab7 implements zh9 {

    /* JADX INFO: renamed from: a */
    public boolean f469a = false;

    /* JADX INFO: renamed from: b */
    public boolean f470b = false;

    /* JADX INFO: renamed from: c */
    public pt2 f471c;

    /* JADX INFO: renamed from: d */
    public final za7 f472d;

    public ab7(za7 za7Var) {
        this.f472d = za7Var;
    }

    @Override // p000.zh9
    /* JADX INFO: renamed from: b */
    public final zh9 mo215b(String str) {
        if (this.f469a) {
            throw new io2("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f469a = true;
        this.f472d.m12912f(this.f471c, str, this.f470b);
        return this;
    }

    @Override // p000.zh9
    /* JADX INFO: renamed from: c */
    public final zh9 mo216c(boolean z) {
        if (this.f469a) {
            throw new io2("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f469a = true;
        this.f472d.m12910b(this.f471c, z ? 1 : 0, this.f470b);
        return this;
    }
}
