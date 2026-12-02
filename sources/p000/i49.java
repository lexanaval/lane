package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class i49 {
    public static final h49 Companion = new h49();

    /* JADX INFO: renamed from: e */
    public static final kf4[] f13767e = {null, null, null, o99.m7840K(hj4.f12910j, new w39((byte) 2))};

    /* JADX INFO: renamed from: a */
    public final String f13768a;

    /* JADX INFO: renamed from: b */
    public final String f13769b;

    /* JADX INFO: renamed from: c */
    public final String f13770c;

    /* JADX INFO: renamed from: d */
    public final List f13771d;

    public /* synthetic */ i49(int i, String str, String str2, String str3, List list) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, g49.f10501a.mo24e());
            throw null;
        }
        this.f13768a = str;
        this.f13769b = str2;
        if ((i & 4) == 0) {
            this.f13770c = null;
        } else {
            this.f13770c = str3;
        }
        if ((i & 8) == 0) {
            this.f13771d = null;
        } else {
            this.f13771d = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i49)) {
            return false;
        }
        i49 i49Var = (i49) obj;
        return z14.m12812k(this.f13768a, i49Var.f13768a) && z14.m12812k(this.f13769b, i49Var.f13769b) && z14.m12812k(this.f13770c, i49Var.f13770c) && z14.m12812k(this.f13771d, i49Var.f13771d);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f13768a.hashCode() * 31, this.f13769b, 31);
        String str = this.f13770c;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.f13771d;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("TrackLyricsLine(startTimeMs=", this.f13768a, ", words=", this.f13769b, ", endTimeMs=");
        sbM7228p.append(this.f13770c);
        sbM7228p.append(", wordTimings=");
        sbM7228p.append(this.f13771d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
