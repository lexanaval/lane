package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class r96 implements s96 {
    public static final q96 Companion = new q96();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f30178d = {null, o99.m7840K(hj4.f12910j, new ci5((byte) 28)), null};

    /* JADX INFO: renamed from: a */
    public final String f30179a;

    /* JADX INFO: renamed from: b */
    public final es6 f30180b;

    /* JADX INFO: renamed from: c */
    public final String f30181c;

    public /* synthetic */ r96(int i, String str, es6 es6Var, String str2) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, p96.f26970a.mo24e());
            throw null;
        }
        this.f30179a = str;
        if ((i & 2) == 0) {
            this.f30180b = es6.f8336k;
        } else {
            this.f30180b = es6Var;
        }
        if ((i & 4) == 0) {
            this.f30181c = null;
        } else {
            this.f30181c = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r96)) {
            return false;
        }
        r96 r96Var = (r96) obj;
        return z14.m12812k(this.f30179a, r96Var.f30179a) && this.f30180b == r96Var.f30180b && z14.m12812k(this.f30181c, r96Var.f30181c);
    }

    public final int hashCode() {
        int iHashCode = (this.f30180b.hashCode() + (this.f30179a.hashCode() * 31)) * 31;
        String str = this.f30181c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Playlist(id=");
        sb.append(this.f30179a);
        sb.append(", sort=");
        sb.append(this.f30180b);
        sb.append(", platform=");
        return ov6.m8187o(sb, this.f30181c, ")");
    }

    public r96(String str, es6 es6Var, String str2) {
        str.getClass();
        es6Var.getClass();
        this.f30179a = str;
        this.f30180b = es6Var;
        this.f30181c = str2;
    }
}
