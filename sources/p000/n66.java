package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class n66 {
    public static final m66 Companion = new m66();

    /* JADX INFO: renamed from: a */
    public final String f23364a;

    /* JADX INFO: renamed from: b */
    public final boolean f23365b;

    public /* synthetic */ n66(int i, String str, boolean z) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, l66.f19215a.mo24e());
            throw null;
        }
        this.f23364a = str;
        if ((i & 2) == 0) {
            this.f23365b = false;
        } else {
            this.f23365b = z;
        }
    }
}
