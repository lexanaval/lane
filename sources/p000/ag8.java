package p000;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ag8 extends ee7 {

    /* JADX INFO: renamed from: d */
    public static final String f748d;

    /* JADX INFO: renamed from: e */
    public static final String f749e;

    /* JADX INFO: renamed from: b */
    public final int f750b;

    /* JADX INFO: renamed from: c */
    public final float f751c;

    static {
        String str = fh9.f9454a;
        f748d = "1";
        f749e = "2";
    }

    public ag8(int i, float f) {
        boolean z = false;
        du4.m2554n("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        du4.m2554n("starRating is out of range [0, maxStars]", z);
        this.f750b = i;
        this.f751c = f;
    }

    @Override // p000.ee7
    /* JADX INFO: renamed from: b */
    public final boolean mo295b() {
        return this.f751c != -1.0f;
    }

    @Override // p000.ee7
    /* JADX INFO: renamed from: c */
    public final Bundle mo296c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ee7.f7595a, 2);
        bundle.putInt(f748d, this.f750b);
        bundle.putFloat(f749e, this.f751c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ag8)) {
            return false;
        }
        ag8 ag8Var = (ag8) obj;
        return this.f750b == ag8Var.f750b && this.f751c == ag8Var.f751c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f750b), Float.valueOf(this.f751c));
    }

    public ag8(int i) {
        du4.m2554n("maxStars must be a positive integer", i > 0);
        this.f750b = i;
        this.f751c = -1.0f;
    }
}
