package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mp9 {

    /* JADX INFO: renamed from: a */
    public final String f22610a;

    /* JADX INFO: renamed from: b */
    public final boolean f22611b;

    /* JADX INFO: renamed from: c */
    public final String f22612c;

    public mp9(String str, String str2, boolean z) {
        this.f22610a = str;
        this.f22611b = z;
        this.f22612c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mp9)) {
            return false;
        }
        mp9 mp9Var = (mp9) obj;
        return this.f22610a.equals(mp9Var.f22610a) && this.f22611b == mp9Var.f22611b && this.f22612c.equals(mp9Var.f22612c);
    }

    public final int hashCode() {
        return this.f22612c.hashCode() + wv8.m11683b(this.f22610a.hashCode() * 31, 31, this.f22611b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Submission(text=");
        sb.append(this.f22610a);
        sb.append(", anonymous=");
        sb.append(this.f22611b);
        sb.append(", key=");
        return ov6.m8187o(sb, this.f22612c, ")");
    }
}
