package p000;

/* JADX INFO: renamed from: kl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0394kl implements w46 {

    /* JADX INFO: renamed from: i */
    public final int f18226i;

    public C0394kl(int i) {
        this.f18226i = i;
    }

    /* JADX INFO: renamed from: a */
    public final p13 m6325a(p13 p13Var) {
        int i = this.f18226i;
        return (i == 0 || i == Integer.MAX_VALUE) ? p13Var : new p13(nv4.m7752k(p13Var.f26607i + i, 1, 1000));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0394kl) && this.f18226i == ((C0394kl) obj).f18226i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f18226i);
    }

    public final String toString() {
        return tc5.m10168k(this.f18226i, "AndroidFontResolveInterceptor(fontWeightAdjustment=", ")");
    }
}
