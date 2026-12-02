package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t22 extends dv5 {

    /* JADX INFO: renamed from: a */
    public final an1 f33265a;

    /* JADX INFO: renamed from: b */
    public final long f33266b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f33267c;

    public t22(an1 an1Var, Object obj) {
        this.f33267c = obj;
        if (an1Var == null) {
            an1 an1Var2 = wm1.f38959a;
            an1Var = wm1.f38960b;
        }
        this.f33265a = an1Var;
        this.f33266b = ((byte[]) obj).length;
    }

    @Override // p000.gv5
    /* JADX INFO: renamed from: a */
    public final Long mo4302a() {
        return Long.valueOf(this.f33266b);
    }

    @Override // p000.gv5
    /* JADX INFO: renamed from: b */
    public final an1 mo4303b() {
        return this.f33265a;
    }

    @Override // p000.dv5
    /* JADX INFO: renamed from: d */
    public final byte[] mo2578d() {
        return (byte[]) this.f33267c;
    }
}
