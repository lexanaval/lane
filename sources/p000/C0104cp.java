package p000;

/* JADX INFO: renamed from: cp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0104cp {

    /* JADX INFO: renamed from: a */
    public final String f4888a;

    /* JADX INFO: renamed from: b */
    public final boolean f4889b;

    public C0104cp(String str, boolean z) {
        this.f4888a = str;
        this.f4889b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0104cp)) {
            return false;
        }
        C0104cp c0104cp = (C0104cp) obj;
        return z14.m12812k(this.f4888a, c0104cp.f4888a) && this.f4889b == c0104cp.f4889b;
    }

    public final int hashCode() {
        String str = this.f4888a;
        return Boolean.hashCode(this.f4889b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "AndroidPushOwner(key=" + this.f4888a + ", resetPending=" + this.f4889b + ")";
    }
}
