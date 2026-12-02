package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class mk7 {
    public static final lk7 Companion = new lk7();

    /* JADX INFO: renamed from: a */
    public final int f22382a;

    /* JADX INFO: renamed from: b */
    public final String f22383b;

    /* JADX INFO: renamed from: c */
    public final String f22384c;

    public /* synthetic */ mk7(int i, int i2, String str, String str2) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, kk7.f18125a.mo24e());
            throw null;
        }
        this.f22382a = i2;
        this.f22383b = str;
        this.f22384c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mk7)) {
            return false;
        }
        mk7 mk7Var = (mk7) obj;
        return this.f22382a == mk7Var.f22382a && z14.m12812k(this.f22383b, mk7Var.f22383b) && z14.m12812k(this.f22384c, mk7Var.f22384c);
    }

    public final int hashCode() {
        return this.f22384c.hashCode() + wv8.m11684c(Integer.hashCode(this.f22382a) * 31, this.f22383b, 31);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7226n(this.f22382a, "RefreshRecoveryRequest(recoveryVersion=", ", refreshToken=", this.f22383b, ", requestId="), this.f22384c, ")");
    }

    public mk7(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f22382a = 2;
        this.f22383b = str;
        this.f22384c = str2;
    }
}
