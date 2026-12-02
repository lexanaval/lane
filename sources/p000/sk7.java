package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class sk7 {
    public static final rk7 Companion = new rk7();

    /* JADX INFO: renamed from: a */
    public final String f32502a;

    /* JADX INFO: renamed from: b */
    public final String f32503b;

    public /* synthetic */ sk7(int i, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, qk7.f28927a.mo24e());
            throw null;
        }
        this.f32502a = str;
        this.f32503b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sk7)) {
            return false;
        }
        sk7 sk7Var = (sk7) obj;
        return z14.m12812k(this.f32502a, sk7Var.f32502a) && z14.m12812k(this.f32503b, sk7Var.f32503b);
    }

    public final int hashCode() {
        return this.f32503b.hashCode() + (this.f32502a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("RefreshTokenRequest(refreshToken=", this.f32502a, ", requestId=", this.f32503b, ")");
    }

    public sk7(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f32502a = str;
        this.f32503b = str2;
    }
}
