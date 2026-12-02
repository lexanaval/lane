package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eg5 {

    /* JADX INFO: renamed from: a */
    public final String f7648a;

    /* JADX INFO: renamed from: b */
    public final long f7649b;

    public eg5(long j, String str) {
        this.f7648a = str;
        this.f7649b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eg5)) {
            return false;
        }
        eg5 eg5Var = (eg5) obj;
        return this.f7648a.equals(eg5Var.f7648a) && this.f7649b == eg5Var.f7649b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7649b) + (this.f7648a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f7649b, "NativeAudioBuildInfo(id=", this.f7648a, ", tlsFeatures=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
