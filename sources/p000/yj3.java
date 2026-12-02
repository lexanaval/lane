package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yj3 {

    /* JADX INFO: renamed from: a */
    public final String f41960a;

    /* JADX INFO: renamed from: b */
    public final String f41961b;

    /* JADX INFO: renamed from: c */
    public final boolean f41962c;

    public yj3(String str, String str2, boolean z) {
        this.f41960a = str;
        this.f41961b = str2;
        this.f41962c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yj3)) {
            return false;
        }
        yj3 yj3Var = (yj3) obj;
        return z14.m12812k(this.f41960a, yj3Var.f41960a) && z14.m12812k(this.f41961b, yj3Var.f41961b) && this.f41962c == yj3Var.f41962c;
    }

    public final int hashCode() {
        String str = this.f41960a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f41961b;
        return Boolean.hashCode(this.f41962c) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return tc5.m10174q(ml1.m7228p("HomeWavePlaybackUiState(loadingId=", this.f41960a, ", activeId=", this.f41961b, ", isPlaying="), this.f41962c, ")");
    }

    public /* synthetic */ yj3() {
        this(null, null, false);
    }
}
