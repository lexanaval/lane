package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class zi7 {
    public static final yi7 Companion = new yi7();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f43444d = {o99.m7840K(hj4.f12910j, new gf7((byte) 21)), null, null};

    /* JADX INFO: renamed from: a */
    public final bj7 f43445a;

    /* JADX INFO: renamed from: b */
    public final String f43446b;

    /* JADX INFO: renamed from: c */
    public final String f43447c;

    public /* synthetic */ zi7(int i, bj7 bj7Var, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, xi7.f40385a.mo24e());
            throw null;
        }
        this.f43445a = bj7Var;
        this.f43446b = str;
        if ((i & 4) == 0) {
            this.f43447c = null;
        } else {
            this.f43447c = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zi7)) {
            return false;
        }
        zi7 zi7Var = (zi7) obj;
        return this.f43445a == zi7Var.f43445a && z14.m12812k(this.f43446b, zi7Var.f43446b) && z14.m12812k(this.f43447c, zi7Var.f43447c);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f43445a.hashCode() * 31, this.f43446b, 31);
        String str = this.f43447c;
        return iM11684c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecommendationWaveSource(type=");
        sb.append(this.f43445a);
        sb.append(", id=");
        sb.append(this.f43446b);
        sb.append(", platform=");
        return ov6.m8187o(sb, this.f43447c, ")");
    }

    public zi7(bj7 bj7Var, String str, String str2) {
        str.getClass();
        this.f43445a = bj7Var;
        this.f43446b = str;
        this.f43447c = str2;
    }
}
