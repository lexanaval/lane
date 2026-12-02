package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gh6 {

    /* JADX INFO: renamed from: a */
    public final String f11120a;

    /* JADX INFO: renamed from: b */
    public final String f11121b;

    public gh6(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f11120a = str;
        this.f11121b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gh6)) {
            return false;
        }
        gh6 gh6Var = (gh6) obj;
        return z14.m12812k(this.f11120a, gh6Var.f11120a) && z14.m12812k(this.f11121b, gh6Var.f11121b);
    }

    public final int hashCode() {
        return this.f11121b.hashCode() + (this.f11120a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("TrackIdentity(songId=", this.f11120a, ", platform=", this.f11121b, ")");
    }
}
