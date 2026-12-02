package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class mb7 extends r48 {
    public static final lb7 Companion = new lb7();

    /* JADX INFO: renamed from: f */
    public static final kf4[] f21153f = {null, null, null, o99.m7840K(hj4.f12910j, new ct6((byte) 26)), null};

    /* JADX INFO: renamed from: a */
    public final String f21154a;

    /* JADX INFO: renamed from: b */
    public final String f21155b;

    /* JADX INFO: renamed from: c */
    public final String f21156c;

    /* JADX INFO: renamed from: d */
    public final Map f21157d;

    /* JADX INFO: renamed from: e */
    public final String f21158e;

    public mb7(int i, String str, String str2, String str3, Map map, String str4) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, kb7.f17571a.mo24e());
            throw null;
        }
        this.f21154a = str;
        this.f21155b = str2;
        if ((i & 4) == 0) {
            this.f21156c = "GET";
        } else {
            this.f21156c = str3;
        }
        if ((i & 8) == 0) {
            this.f21157d = xn2.f40641i;
        } else {
            this.f21157d = map;
        }
        if ((i & 16) == 0) {
            this.f21158e = null;
        } else {
            this.f21158e = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mb7)) {
            return false;
        }
        mb7 mb7Var = (mb7) obj;
        return z14.m12812k(this.f21154a, mb7Var.f21154a) && z14.m12812k(this.f21155b, mb7Var.f21155b) && z14.m12812k(this.f21156c, mb7Var.f21156c) && z14.m12812k(this.f21157d, mb7Var.f21157d) && z14.m12812k(this.f21158e, mb7Var.f21158e);
    }

    public final int hashCode() {
        int iM10162e = tc5.m10162e(this.f21157d, wv8.m11684c(wv8.m11684c(this.f21154a.hashCode() * 31, this.f21155b, 31), this.f21156c, 31), 31);
        String str = this.f21158e;
        return iM10162e + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ProxyRequestEvent(requestId=", this.f21154a, ", url=", this.f21155b, ", method=");
        sbM7228p.append(this.f21156c);
        sbM7228p.append(", headers=");
        sbM7228p.append(this.f21157d);
        sbM7228p.append(", body=");
        return ov6.m8187o(sbM7228p, this.f21158e, ")");
    }
}
