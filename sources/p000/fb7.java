package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fb7 {

    /* JADX INFO: renamed from: a */
    public final cb7 f9169a;

    /* JADX INFO: renamed from: b */
    public final boolean f9170b;

    /* JADX INFO: renamed from: c */
    public final zd8 f9171c;

    /* JADX INFO: renamed from: d */
    public final y73 f9172d;

    /* JADX INFO: renamed from: e */
    public final boolean f9173e;

    /* JADX INFO: renamed from: f */
    public final Object f9174f;

    /* JADX INFO: renamed from: g */
    public boolean f9175g = true;

    public fb7(cb7 cb7Var, Object obj, boolean z, zd8 zd8Var, y73 y73Var, boolean z2) {
        this.f9169a = cb7Var;
        this.f9170b = z;
        this.f9171c = zd8Var;
        this.f9172d = y73Var;
        this.f9173e = z2;
        this.f9174f = obj;
    }

    /* JADX INFO: renamed from: a */
    public final Object m3383a() {
        if (this.f9170b) {
            return null;
        }
        Object obj = this.f9174f;
        if (obj != null) {
            return obj;
        }
        xi1.m12178b("Unexpected form of a provided value");
        fr2.m3617p();
        return null;
    }
}
