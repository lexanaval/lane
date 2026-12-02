package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fg5 {

    /* JADX INFO: renamed from: a */
    public final long f9359a;

    /* JADX INFO: renamed from: b */
    public final long f9360b;

    public fg5(long j, long j2) {
        this.f9359a = j;
        this.f9360b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fg5)) {
            return false;
        }
        fg5 fg5Var = (fg5) obj;
        return this.f9359a == fg5Var.f9359a && this.f9360b == fg5Var.f9360b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9360b) + (Long.hashCode(this.f9359a) * 31);
    }

    public final String toString() {
        return ml1.m7223k(this.f9360b, ")", tc5.m10176s(this.f9359a, "NativeAudioDownloadProgress(downloadedBytes=", ", totalBytes="));
    }
}
