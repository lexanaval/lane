package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p99 implements r64 {

    /* JADX INFO: renamed from: i */
    public final p91 f26974i;

    /* JADX INFO: renamed from: j */
    public final String f26975j;

    /* JADX INFO: renamed from: k */
    public final f74 f26976k;

    /* JADX INFO: renamed from: l */
    public volatile List f26977l;

    public p99(p91 p91Var) {
        this.f26974i = p91Var;
        o99.m7840K(hj4.f12910j, new xh2(this, (byte) 16));
        this.f26975j = "PluginConfigT";
        this.f26976k = f74.f8932i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p99)) {
            return false;
        }
        p99 p99Var = (p99) obj;
        return z14.m12812k(this.f26975j, p99Var.f26975j) && this.f26974i.equals(p99Var.f26974i);
    }

    public final int hashCode() {
        return this.f26975j.hashCode() + (this.f26974i.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int iOrdinal = this.f26976k.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sb.append("in ");
            } else {
                if (iOrdinal != 2) {
                    fr2.m3615n();
                    return null;
                }
                sb.append("out ");
            }
        }
        sb.append(this.f26975j);
        return sb.toString();
    }
}
