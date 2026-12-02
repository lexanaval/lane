package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pn2 implements yw3 {

    /* JADX INFO: renamed from: i */
    public final boolean f27542i;

    public pn2(boolean z) {
        this.f27542i = z;
    }

    @Override // p000.yw3
    /* JADX INFO: renamed from: g */
    public final boolean mo6333g() {
        return this.f27542i;
    }

    @Override // p000.yw3
    /* JADX INFO: renamed from: h */
    public final km5 mo6334h() {
        return null;
    }

    public final String toString() {
        return tc5.m10172o(new StringBuilder("Empty{"), this.f27542i ? "Active" : "New", '}');
    }
}
