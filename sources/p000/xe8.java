package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class xe8 {
    public static final we8 Companion = new we8();

    /* JADX INFO: renamed from: a */
    public final String f40213a;

    /* JADX INFO: renamed from: b */
    public final String f40214b;

    /* JADX INFO: renamed from: c */
    public final String f40215c;

    public /* synthetic */ xe8(int i, String str, String str2, String str3) {
        if ((i & 1) == 0) {
            this.f40213a = "";
        } else {
            this.f40213a = str;
        }
        if ((i & 2) == 0) {
            this.f40214b = "";
        } else {
            this.f40214b = str2;
        }
        if ((i & 4) == 0) {
            this.f40215c = "";
        } else {
            this.f40215c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xe8)) {
            return false;
        }
        xe8 xe8Var = (xe8) obj;
        return z14.m12812k(this.f40213a, xe8Var.f40213a) && z14.m12812k(this.f40214b, xe8Var.f40214b) && z14.m12812k(this.f40215c, xe8Var.f40215c);
    }

    public final int hashCode() {
        return this.f40215c.hashCode() + wv8.m11684c(this.f40213a.hashCode() * 31, this.f40214b, 31);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("SoundCloudAdditionalData(userId=", this.f40213a, ", streamUrl=", this.f40214b, ", urn="), this.f40215c, ")");
    }

    public xe8() {
        this.f40213a = "";
        this.f40214b = "";
        this.f40215c = "";
    }
}
