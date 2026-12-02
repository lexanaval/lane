package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jf2 {

    /* JADX INFO: renamed from: a */
    public final long f16153a;

    /* JADX INFO: renamed from: b */
    public final boolean f16154b;

    /* JADX INFO: renamed from: c */
    public final long f16155c;

    /* JADX INFO: renamed from: d */
    public final boolean f16156d;

    public jf2(long j, boolean z, long j2, boolean z2) {
        this.f16153a = j;
        this.f16154b = z;
        this.f16155c = j2;
        this.f16156d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jf2)) {
            return false;
        }
        jf2 jf2Var = (jf2) obj;
        return this.f16153a == jf2Var.f16153a && this.f16154b == jf2Var.f16154b && this.f16155c == jf2Var.f16155c && this.f16156d == jf2Var.f16156d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f16156d) + tc5.m10161d(wv8.m11683b(Long.hashCode(this.f16153a) * 31, 31, this.f16154b), 31, this.f16155c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EchoAudioFrame(positionMs=");
        sb.append(this.f16153a);
        sb.append(", playing=");
        sb.append(this.f16154b);
        tc5.m10182y(sb, ", seekGeneration=", this.f16155c, ", muted=");
        return tc5.m10174q(sb, this.f16156d, ")");
    }
}
