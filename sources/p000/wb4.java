package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public abstract class wb4 {
    public static final sb4 Companion = new sb4();

    /* JADX INFO: renamed from: a */
    public static final kf4 f38467a = o99.m7840K(hj4.f12910j, new v44((byte) 29));

    /* JADX INFO: renamed from: a */
    public final String m11450a() {
        if (this instanceof rb4) {
            return wv8.m11686e("artist:", ((rb4) this).f30268b.f9151b);
        }
        if (this instanceof ob4) {
            return wv8.m11686e("album:", ((ob4) this).f25141b.f38438b);
        }
        if (this instanceof vb4) {
            return wv8.m11686e("track:", ((vb4) this).f36830b.f15651a);
        }
        fr2.m3615n();
        return null;
    }
}
