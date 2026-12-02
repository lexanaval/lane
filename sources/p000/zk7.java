package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zk7 implements sd7 {

    /* JADX INFO: renamed from: i */
    public final String f43512i;

    public zk7(String str) {
        str.getClass();
        this.f43512i = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zk7.class != obj.getClass()) {
            return false;
        }
        return z14.m12812k(this.f43512i, ((zk7) obj).f43512i);
    }

    public final int hashCode() {
        return this.f43512i.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("RegionQualifier(region='", this.f43512i, "')");
    }
}
