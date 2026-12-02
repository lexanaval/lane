package p000;

/* JADX INFO: renamed from: sw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0702sw {

    /* JADX INFO: renamed from: a */
    public final Boolean f32949a;

    /* JADX INFO: renamed from: b */
    public final long f32950b;

    /* JADX INFO: renamed from: c */
    public final boolean f32951c;

    public C0702sw(Boolean bool, long j, boolean z) {
        this.f32949a = bool;
        this.f32950b = j;
        this.f32951c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0702sw)) {
            return false;
        }
        C0702sw c0702sw = (C0702sw) obj;
        return z14.m12812k(this.f32949a, c0702sw.f32949a) && this.f32950b == c0702sw.f32950b && this.f32951c == c0702sw.f32951c;
    }

    public final int hashCode() {
        Boolean bool = this.f32949a;
        return Boolean.hashCode(this.f32951c) + tc5.m10161d((bool == null ? 0 : bool.hashCode()) * 31, 31, this.f32950b);
    }

    public final String toString() {
        return "ApiNetworkState(online=" + this.f32949a + ", generation=" + this.f32950b + ", isWifi=" + this.f32951c + ")";
    }
}
