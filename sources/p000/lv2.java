package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class lv2 {
    public static final kv2 Companion = new kv2();

    /* JADX INFO: renamed from: a */
    public final String f20416a;

    /* JADX INFO: renamed from: b */
    public final String f20417b;

    /* JADX INFO: renamed from: c */
    public final boolean f20418c;

    public /* synthetic */ lv2(int i, String str, String str2, boolean z) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, jv2.f16812a.mo24e());
            throw null;
        }
        this.f20416a = str;
        if ((i & 2) == 0) {
            this.f20417b = "http://localhost";
        } else {
            this.f20417b = str2;
        }
        if ((i & 4) == 0) {
            this.f20418c = true;
        } else {
            this.f20418c = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lv2)) {
            return false;
        }
        lv2 lv2Var = (lv2) obj;
        return z14.m12812k(this.f20416a, lv2Var.f20416a) && z14.m12812k(this.f20417b, lv2Var.f20417b) && this.f20418c == lv2Var.f20418c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f20418c) + wv8.m11684c(this.f20416a.hashCode() * 31, this.f20417b, 31);
    }

    public final String toString() {
        return tc5.m10174q(ml1.m7228p("FirebaseGoogleRequest(postBody=", this.f20416a, ", requestUri=", this.f20417b, ", returnSecureToken="), this.f20418c, ")");
    }

    public lv2(String str) {
        this.f20416a = str;
        this.f20417b = "http://localhost";
        this.f20418c = true;
    }
}
