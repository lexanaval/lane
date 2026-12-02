package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ah6 {

    /* JADX INFO: renamed from: a */
    public final List f786a;

    /* JADX INFO: renamed from: b */
    public final List f787b;

    /* JADX INFO: renamed from: c */
    public final int f788c;

    /* JADX INFO: renamed from: d */
    public final s96 f789d;

    /* JADX INFO: renamed from: e */
    public final String f790e;

    /* JADX INFO: renamed from: f */
    public final boolean f791f;

    /* JADX INFO: renamed from: g */
    public final t96 f792g;

    /* JADX INFO: renamed from: h */
    public final boolean f793h;

    public ah6(List list, List list2, int i, s96 s96Var, String str, boolean z, t96 t96Var, boolean z2) {
        list.getClass();
        list2.getClass();
        t96Var.getClass();
        this.f786a = list;
        this.f787b = list2;
        this.f788c = i;
        this.f789d = s96Var;
        this.f790e = str;
        this.f791f = z;
        this.f792g = t96Var;
        this.f793h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ah6)) {
            return false;
        }
        ah6 ah6Var = (ah6) obj;
        return z14.m12812k(this.f786a, ah6Var.f786a) && z14.m12812k(this.f787b, ah6Var.f787b) && this.f788c == ah6Var.f788c && z14.m12812k(this.f789d, ah6Var.f789d) && z14.m12812k(this.f790e, ah6Var.f790e) && this.f791f == ah6Var.f791f && this.f792g == ah6Var.f792g && this.f793h == ah6Var.f793h;
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f788c, wv8.m11682a(this.f786a.hashCode() * 31, 31, this.f787b), 31);
        s96 s96Var = this.f789d;
        int iHashCode = (iM10160c + (s96Var == null ? 0 : s96Var.hashCode())) * 31;
        String str = this.f790e;
        return Boolean.hashCode(this.f793h) + ((this.f792g.hashCode() + wv8.m11683b((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.f791f)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayerQueueSnapshot(tracks=");
        sb.append(this.f786a);
        sb.append(", keys=");
        sb.append(this.f787b);
        sb.append(", currentIndex=");
        sb.append(this.f788c);
        sb.append(", source=");
        sb.append(this.f789d);
        sb.append(", personalWaveId=");
        tc5.m10183z(sb, this.f790e, ", shuffleEnabled=", this.f791f, ", repeatMode=");
        sb.append(this.f792g);
        sb.append(", isPlaying=");
        sb.append(this.f793h);
        sb.append(")");
        return sb.toString();
    }
}
