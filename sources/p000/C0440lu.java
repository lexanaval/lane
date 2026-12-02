package p000;

/* JADX INFO: renamed from: lu */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0440lu {

    /* JADX INFO: renamed from: a */
    public final long f20388a;

    /* JADX INFO: renamed from: b */
    public final EnumC0477mu f20389b;

    /* JADX INFO: renamed from: c */
    public final boolean f20390c;

    public C0440lu(long j, EnumC0477mu enumC0477mu, boolean z) {
        this.f20388a = j;
        this.f20389b = enumC0477mu;
        this.f20390c = z;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6992a() {
        EnumC0477mu enumC0477mu = EnumC0477mu.f22770l;
        EnumC0477mu enumC0477mu2 = this.f20389b;
        return enumC0477mu2 == enumC0477mu || enumC0477mu2 == EnumC0477mu.f22771m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0440lu)) {
            return false;
        }
        C0440lu c0440lu = (C0440lu) obj;
        return this.f20388a == c0440lu.f20388a && this.f20389b == c0440lu.f20389b && this.f20390c == c0440lu.f20390c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f20390c) + ((this.f20389b.hashCode() + (Long.hashCode(this.f20388a) * 31)) * 31);
    }

    public final String toString() {
        return "ApiConnectivityState(generation=" + this.f20388a + ", status=" + this.f20389b + ", checking=" + this.f20390c + ")";
    }
}
