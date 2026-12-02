package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ed9 {
    public static final dd9 Companion = new dd9();

    /* JADX INFO: renamed from: a */
    public final String f7561a;

    /* JADX INFO: renamed from: b */
    public final String f7562b;

    /* JADX INFO: renamed from: c */
    public final String f7563c;

    public /* synthetic */ ed9(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, cd9.f4113a.mo24e());
            throw null;
        }
        this.f7561a = str;
        this.f7562b = str2;
        this.f7563c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ed9)) {
            return false;
        }
        ed9 ed9Var = (ed9) obj;
        return z14.m12812k(this.f7561a, ed9Var.f7561a) && z14.m12812k(this.f7562b, ed9Var.f7562b) && z14.m12812k(this.f7563c, ed9Var.f7563c);
    }

    public final int hashCode() {
        return this.f7563c.hashCode() + wv8.m11684c(this.f7561a.hashCode() * 31, this.f7562b, 31);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("UpdateClientContextRequest(timezone=", this.f7561a, ", language=", this.f7562b, ", deviceId="), this.f7563c, ")");
    }

    public ed9(String str, String str2, String str3) {
        tc5.m10180w(str, str2, str3);
        this.f7561a = str;
        this.f7562b = str2;
        this.f7563c = str3;
    }
}
