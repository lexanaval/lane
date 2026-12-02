package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class f49 {
    public static final e49 Companion = new e49();

    /* JADX INFO: renamed from: f */
    public static final kf4[] f8812f = {null, o99.m7840K(hj4.f12910j, new w39((byte) 1)), null, null, null};

    /* JADX INFO: renamed from: a */
    public final String f8813a;

    /* JADX INFO: renamed from: b */
    public final List f8814b;

    /* JADX INFO: renamed from: c */
    public final String f8815c;

    /* JADX INFO: renamed from: d */
    public final String f8816d;

    /* JADX INFO: renamed from: e */
    public final String f8817e;

    public /* synthetic */ f49(int i, String str, List list, String str2, String str3, String str4) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, d49.f5518a.mo24e());
            throw null;
        }
        this.f8813a = str;
        this.f8814b = list;
        this.f8815c = str2;
        this.f8816d = str3;
        if ((i & 16) == 0) {
            this.f8817e = null;
        } else {
            this.f8817e = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f49)) {
            return false;
        }
        f49 f49Var = (f49) obj;
        return z14.m12812k(this.f8813a, f49Var.f8813a) && z14.m12812k(this.f8814b, f49Var.f8814b) && z14.m12812k(this.f8815c, f49Var.f8815c) && z14.m12812k(this.f8816d, f49Var.f8816d) && z14.m12812k(this.f8817e, f49Var.f8817e);
    }

    public final int hashCode() {
        int iHashCode = this.f8813a.hashCode() * 31;
        List list = this.f8814b;
        int iM11684c = wv8.m11684c(wv8.m11684c((iHashCode + (list == null ? 0 : list.hashCode())) * 31, this.f8815c, 31), this.f8816d, 31);
        String str = this.f8817e;
        return iM11684c + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackLyrics(trackId=");
        sb.append(this.f8813a);
        sb.append(", lines=");
        sb.append(this.f8814b);
        sb.append(", syncType=");
        ml1.m7235w(sb, this.f8815c, ", provider=", this.f8816d, ", language=");
        return ov6.m8187o(sb, this.f8817e, ")");
    }
}
