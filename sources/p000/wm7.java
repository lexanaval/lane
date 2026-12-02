package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wm7 {

    /* JADX INFO: renamed from: a */
    public final String f38966a;

    /* JADX INFO: renamed from: b */
    public final int f38967b;

    public wm7(int i, String str) {
        this.f38966a = str;
        this.f38967b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wm7)) {
            return false;
        }
        wm7 wm7Var = (wm7) obj;
        return this.f38966a.equals(wm7Var.f38966a) && this.f38967b == wm7Var.f38967b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f38967b) + (this.f38966a.hashCode() * 31);
    }

    public final String toString() {
        return "ReorderPlaylistTrackMove(trackId=" + this.f38966a + ", finalIndex=" + this.f38967b + ")";
    }
}
