package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ji8 {

    /* JADX INFO: renamed from: a */
    public final gj6 f16281a;

    /* JADX INFO: renamed from: b */
    public final List f16282b;

    public ji8(gj6 gj6Var, List list) {
        gj6Var.getClass();
        list.getClass();
        this.f16281a = gj6Var;
        this.f16282b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ji8)) {
            return false;
        }
        ji8 ji8Var = (ji8) obj;
        return z14.m12812k(this.f16281a, ji8Var.f16281a) && z14.m12812k(this.f16282b, ji8Var.f16282b);
    }

    public final int hashCode() {
        return this.f16282b.hashCode() + (this.f16281a.hashCode() * 31);
    }

    public final String toString() {
        return "StoredPlaylistDownload(collection=" + this.f16281a + ", tracks=" + this.f16282b + ")";
    }
}
