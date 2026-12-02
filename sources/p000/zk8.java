package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zk8 {

    /* JADX INFO: renamed from: a */
    public final String f43513a;

    public zk8(String str) {
        this.f43513a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof zk8) && this.f43513a.equals(((zk8) obj).f43513a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f43513a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Value(text=", this.f43513a, ")");
    }
}
