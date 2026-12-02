package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s14 {

    /* JADX INFO: renamed from: a */
    public final int f31423a;

    /* JADX INFO: renamed from: b */
    public final int f31424b;

    /* JADX INFO: renamed from: c */
    public final yg4 f31425c;

    public s14(int i, int i2, yg4 yg4Var) {
        this.f31423a = i;
        this.f31424b = i2;
        this.f31425c = yg4Var;
        if (i < 0) {
            vy3.m11157a("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        vy3.m11157a("size should be > 0");
    }
}
