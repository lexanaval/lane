package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kf7 extends gq7 {

    /* JADX INFO: renamed from: j */
    public final String f17782j;

    /* JADX INFO: renamed from: k */
    public final long f17783k;

    /* JADX INFO: renamed from: l */
    public final ue7 f17784l;

    public kf7(String str, long j, ue7 ue7Var) {
        this.f17782j = str;
        this.f17783k = j;
        this.f17784l = ue7Var;
    }

    @Override // p000.gq7
    /* JADX INFO: renamed from: T */
    public final j11 mo3605T() {
        return this.f17784l;
    }

    @Override // p000.gq7
    /* JADX INFO: renamed from: f */
    public final long mo3606f() {
        return this.f17783k;
    }

    @Override // p000.gq7
    /* JADX INFO: renamed from: g */
    public final t85 mo4258g() {
        String str = this.f17782j;
        if (str != null) {
            xk7 xk7Var = t85.f33531b;
            try {
                return s85.m9667n(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
