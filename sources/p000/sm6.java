package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sm6 {

    /* JADX INFO: renamed from: a */
    public final String f32566a;

    /* JADX INFO: renamed from: b */
    public final String f32567b;

    /* JADX INFO: renamed from: c */
    public final long f32568c;

    public sm6(long j, String str, String str2) {
        this.f32566a = str;
        this.f32567b = str2;
        this.f32568c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sm6)) {
            return false;
        }
        sm6 sm6Var = (sm6) obj;
        return this.f32566a.equals(sm6Var.f32566a) && this.f32567b.equals(sm6Var.f32567b) && this.f32568c == sm6Var.f32568c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f32568c) + wv8.m11684c(this.f32566a.hashCode() * 31, this.f32567b, 31);
    }

    public final String toString() {
        return ml1.m7223k(this.f32568c, ")", ml1.m7228p("PlaylistRecommendationsContext(playlistId=", this.f32566a, ", ownerKey=", this.f32567b, ", ownerRevision="));
    }
}
