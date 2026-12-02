package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ue6 {

    /* JADX INFO: renamed from: a */
    public final String f35562a;

    /* JADX INFO: renamed from: b */
    public final Long f35563b;

    /* JADX INFO: renamed from: c */
    public final Long f35564c;

    /* JADX INFO: renamed from: d */
    public final List f35565d;

    public ue6(String str, Long l, Long l2, List list) {
        this.f35562a = str;
        this.f35563b = l;
        this.f35564c = l2;
        this.f35565d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ue6)) {
            return false;
        }
        ue6 ue6Var = (ue6) obj;
        return this.f35562a.equals(ue6Var.f35562a) && z14.m12812k(this.f35563b, ue6Var.f35563b) && z14.m12812k(this.f35564c, ue6Var.f35564c) && this.f35565d.equals(ue6Var.f35565d);
    }

    public final int hashCode() {
        int iHashCode = this.f35562a.hashCode() * 31;
        Long l = this.f35563b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f35564c;
        return this.f35565d.hashCode() + ((iHashCode2 + (l2 != null ? l2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PlayerLyricsLine(text=" + this.f35562a + ", startTimeMs=" + this.f35563b + ", endTimeMs=" + this.f35564c + ", wordTimings=" + this.f35565d + ")";
    }
}
