package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class cj2 {
    public static final bj2 Companion = new bj2();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f4385c;

    /* JADX INFO: renamed from: a */
    public final List f4386a;

    /* JADX INFO: renamed from: b */
    public final Map f4387b;

    static {
        td2 td2Var = new td2((byte) 24);
        hj4 hj4Var = hj4.f12910j;
        f4385c = new kf4[]{o99.m7840K(hj4Var, td2Var), o99.m7840K(hj4Var, new td2((byte) 25))};
    }

    public /* synthetic */ cj2(int i, List list, Map map) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, aj2.f880a.mo24e());
            throw null;
        }
        this.f4386a = list;
        this.f4387b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cj2)) {
            return false;
        }
        cj2 cj2Var = (cj2) obj;
        return z14.m12812k(this.f4386a, cj2Var.f4386a) && z14.m12812k(this.f4387b, cj2Var.f4387b);
    }

    public final int hashCode() {
        return this.f4387b.hashCode() + (this.f4386a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10169l("EchoSoundtrackResponse(chapters=", this.f4386a.size(), ", streams=", this.f4387b.size(), ")");
    }
}
