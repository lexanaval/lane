package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ch6 {

    /* JADX INFO: renamed from: a */
    public final long f4317a;

    /* JADX INFO: renamed from: b */
    public final long f4318b;

    public ch6(long j, long j2) {
        this.f4317a = j;
        this.f4318b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ch6)) {
            return false;
        }
        ch6 ch6Var = (ch6) obj;
        return this.f4317a == ch6Var.f4317a && this.f4318b == ch6Var.f4318b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4318b) + (Long.hashCode(this.f4317a) * 31);
    }

    public final String toString() {
        return ml1.m7223k(this.f4318b, ")", tc5.m10176s(this.f4317a, "PlayerTimelineSeekRequest(revision=", ", positionMs="));
    }
}
