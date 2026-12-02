package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g76 {

    /* JADX INFO: renamed from: a */
    public final String f10677a;

    /* JADX INFO: renamed from: b */
    public final String f10678b;

    public g76(String str, String str2) {
        str2.getClass();
        this.f10677a = str;
        this.f10678b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g76)) {
            return false;
        }
        g76 g76Var = (g76) obj;
        return this.f10677a.equals(g76Var.f10677a) && z14.m12812k(this.f10678b, g76Var.f10678b);
    }

    public final int hashCode() {
        return this.f10678b.hashCode() + (this.f10677a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("OwnedPlaybackSession(ownerKey=", this.f10677a, ", queueId=", this.f10678b, ")");
    }
}
