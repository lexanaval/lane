package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aa9 {

    /* JADX INFO: renamed from: a */
    public final k03 f440a;

    /* JADX INFO: renamed from: b */
    public final p13 f441b;

    /* JADX INFO: renamed from: c */
    public final int f442c;

    /* JADX INFO: renamed from: d */
    public final int f443d;

    public aa9(k03 k03Var, p13 p13Var, int i, int i2) {
        this.f440a = k03Var;
        this.f441b = p13Var;
        this.f442c = i;
        this.f443d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aa9)) {
            return false;
        }
        aa9 aa9Var = (aa9) obj;
        return z14.m12812k(this.f440a, aa9Var.f440a) && z14.m12812k(this.f441b, aa9Var.f441b) && this.f442c == aa9Var.f442c && this.f443d == aa9Var.f443d;
    }

    public final int hashCode() {
        k03 k03Var = this.f440a;
        return tc5.m10160c(this.f443d, tc5.m10160c(this.f442c, (((k03Var == null ? 0 : k03Var.hashCode()) * 31) + this.f441b.f26607i) * 31, 31), 31);
    }

    public final String toString() {
        String str;
        String str2 = "Invalid";
        int i = this.f442c;
        if (i == 0) {
            str = "Normal";
        } else {
            str = i == 1 ? "Italic" : "Invalid";
        }
        int i2 = this.f443d;
        if (i2 == 0) {
            str2 = "None";
        } else if (i2 == 1) {
            str2 = "Weight";
        } else if (i2 == 2) {
            str2 = "Style";
        } else if (i2 == 65535) {
            str2 = "All";
        }
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.f440a);
        sb.append(", fontWeight=");
        sb.append(this.f441b);
        sb.append(", fontStyle=");
        return ml1.m7225m(sb, str, ", fontSynthesis=", str2, ", resourceLoaderCacheKey=null)");
    }
}
