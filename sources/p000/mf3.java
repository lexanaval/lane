package p000;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mf3 extends ee7 {

    /* JADX INFO: renamed from: d */
    public static final String f22146d;

    /* JADX INFO: renamed from: e */
    public static final String f22147e;

    /* JADX INFO: renamed from: b */
    public final boolean f22148b;

    /* JADX INFO: renamed from: c */
    public final boolean f22149c;

    static {
        String str = fh9.f9454a;
        f22146d = "1";
        f22147e = "2";
    }

    public mf3() {
        this.f22148b = false;
        this.f22149c = false;
    }

    @Override // p000.ee7
    /* JADX INFO: renamed from: b */
    public final boolean mo295b() {
        return this.f22148b;
    }

    @Override // p000.ee7
    /* JADX INFO: renamed from: c */
    public final Bundle mo296c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ee7.f7595a, 0);
        bundle.putBoolean(f22146d, this.f22148b);
        bundle.putBoolean(f22147e, this.f22149c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mf3)) {
            return false;
        }
        mf3 mf3Var = (mf3) obj;
        return this.f22149c == mf3Var.f22149c && this.f22148b == mf3Var.f22148b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f22148b), Boolean.valueOf(this.f22149c));
    }

    public mf3(boolean z) {
        this.f22148b = true;
        this.f22149c = z;
    }
}
