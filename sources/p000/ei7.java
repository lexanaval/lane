package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ei7 {

    /* JADX INFO: renamed from: a */
    public final String f7783a;

    /* JADX INFO: renamed from: b */
    public final String f7784b;

    public ei7(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f7783a = str;
        this.f7784b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ei7)) {
            return false;
        }
        ei7 ei7Var = (ei7) obj;
        return z14.m12812k(this.f7783a, ei7Var.f7783a) && z14.m12812k(this.f7784b, ei7Var.f7784b);
    }

    public final int hashCode() {
        return this.f7784b.hashCode() + (this.f7783a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("RecommendationSettingsPlaylist(id=", this.f7783a, ", name=", this.f7784b, ")");
    }
}
