package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q86 {

    /* JADX INFO: renamed from: a */
    public final vo2 f28512a;

    /* JADX INFO: renamed from: b */
    public final boolean f28513b;

    /* JADX INFO: renamed from: c */
    public final long f28514c;

    /* JADX INFO: renamed from: d */
    public final long f28515d;

    /* JADX INFO: renamed from: e */
    public final String f28516e;

    /* JADX INFO: renamed from: f */
    public final yq7 f28517f;

    /* JADX INFO: renamed from: g */
    public final boolean f28518g;

    public /* synthetic */ q86(vo2 vo2Var, long j, long j2, String str, int i) {
        this((i & 1) != 0 ? vo2.f37349i : vo2Var, false, (i & 4) != 0 ? 0L : j, (i & 8) != 0 ? 0L : j2, (i & 16) != 0 ? null : str, null, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q86)) {
            return false;
        }
        q86 q86Var = (q86) obj;
        return this.f28512a == q86Var.f28512a && this.f28513b == q86Var.f28513b && this.f28514c == q86Var.f28514c && this.f28515d == q86Var.f28515d && z14.m12812k(this.f28516e, q86Var.f28516e) && z14.m12812k(this.f28517f, q86Var.f28517f) && this.f28518g == q86Var.f28518g;
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(tc5.m10161d(wv8.m11683b(this.f28512a.hashCode() * 31, 31, this.f28513b), 31, this.f28514c), 31, this.f28515d);
        String str = this.f28516e;
        int iHashCode = (iM10161d + (str == null ? 0 : str.hashCode())) * 31;
        yq7 yq7Var = this.f28517f;
        return Boolean.hashCode(this.f28518g) + ((iHashCode + (yq7Var != null ? yq7Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackEngineState(status=");
        sb.append(this.f28512a);
        sb.append(", isPlaying=");
        sb.append(this.f28513b);
        sb.append(", positionMs=");
        sb.append(this.f28514c);
        tc5.m10182y(sb, ", durationMs=", this.f28515d, ", error=");
        sb.append(this.f28516e);
        sb.append(", retiring=");
        sb.append(this.f28517f);
        sb.append(", isPlaybackSuppressed=");
        return tc5.m10174q(sb, this.f28518g, ")");
    }

    public q86(vo2 vo2Var, boolean z, long j, long j2, String str, yq7 yq7Var, boolean z2) {
        this.f28512a = vo2Var;
        this.f28513b = z;
        this.f28514c = j;
        this.f28515d = j2;
        this.f28516e = str;
        this.f28517f = yq7Var;
        this.f28518g = z2;
    }
}
