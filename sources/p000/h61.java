package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h61 implements nz2 {

    /* JADX INFO: renamed from: a */
    public static final h61 f12233a = new h61();

    /* JADX INFO: renamed from: b */
    public static Boolean f12234b;

    @Override // p000.nz2
    /* JADX INFO: renamed from: a */
    public final boolean mo4385a() {
        Boolean bool = f12234b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw ov6.m8177e("canFocus is read before it is written");
    }

    @Override // p000.nz2
    /* JADX INFO: renamed from: c */
    public final void mo4386c(boolean z) {
        f12234b = Boolean.valueOf(z);
    }
}
