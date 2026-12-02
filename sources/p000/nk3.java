package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nk3 implements k78 {

    /* JADX INFO: renamed from: b */
    public static final nk3 f23984b = new nk3((byte) 0);

    /* JADX INFO: renamed from: c */
    public static final nk3 f23985c = new nk3((byte) 1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f23986a;

    public /* synthetic */ nk3(byte b) {
        this.f23986a = b;
    }

    @Override // p000.k78
    /* JADX INFO: renamed from: a */
    public final cr4 mo6028a(long j, ce4 ce4Var, e42 e42Var) {
        switch (this.f23986a) {
            case 0:
                float fMo849H0 = e42Var.mo849H0(30.0f);
                return new iv5(new uj7(0.0f, -fMo849H0, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)) + fMo849H0));
            case 1:
                float fMo849H1 = e42Var.mo849H0(30.0f);
                return new iv5(new uj7(-fMo849H1, 0.0f, Float.intBitsToFloat((int) (j >> 32)) + fMo849H1, Float.intBitsToFloat((int) (j & 4294967295L))));
            default:
                return new iv5(s85.m9657d(0L, j));
        }
    }

    public final String toString() {
        switch (this.f23986a) {
            case 2:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}
