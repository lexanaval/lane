package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class qc8 {
    public static final pc8 Companion = new pc8();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f28626d;

    /* JADX INFO: renamed from: a */
    public final List f28627a;

    /* JADX INFO: renamed from: b */
    public final String f28628b;

    /* JADX INFO: renamed from: c */
    public final List f28629c;

    static {
        ls7 ls7Var = new ls7((byte) 19);
        hj4 hj4Var = hj4.f12910j;
        f28626d = new kf4[]{o99.m7840K(hj4Var, ls7Var), null, o99.m7840K(hj4Var, new ls7((byte) 20))};
    }

    public /* synthetic */ qc8(int i, String str, List list, List list2) {
        if (5 != (i & 5)) {
            s85.m9651F(i, 5, oc8.f25224a.mo24e());
            throw null;
        }
        this.f28627a = list;
        if ((i & 2) == 0) {
            this.f28628b = null;
        } else {
            this.f28628b = str;
        }
        this.f28629c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qc8)) {
            return false;
        }
        qc8 qc8Var = (qc8) obj;
        return z14.m12812k(this.f28627a, qc8Var.f28627a) && z14.m12812k(this.f28628b, qc8Var.f28628b) && z14.m12812k(this.f28629c, qc8Var.f28629c);
    }

    public final int hashCode() {
        int iHashCode = this.f28627a.hashCode() * 31;
        String str = this.f28628b;
        return this.f28629c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "SmartHintsResponse(bestTextMatches=" + this.f28627a + ", token=" + this.f28628b + ", entities=" + this.f28629c + ")";
    }
}
