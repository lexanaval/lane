package p000;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l16 extends ee7 {

    /* JADX INFO: renamed from: c */
    public static final String f18933c;

    /* JADX INFO: renamed from: b */
    public final float f18934b;

    static {
        String str = fh9.f9454a;
        f18933c = "1";
    }

    public l16(float f) {
        du4.m2554n("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.f18934b = f;
    }

    @Override // p000.ee7
    /* JADX INFO: renamed from: b */
    public final boolean mo295b() {
        return this.f18934b != -1.0f;
    }

    @Override // p000.ee7
    /* JADX INFO: renamed from: c */
    public final Bundle mo296c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ee7.f7595a, 1);
        bundle.putFloat(f18933c, this.f18934b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l16) {
            return this.f18934b == ((l16) obj).f18934b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.f18934b));
    }

    public l16() {
        this.f18934b = -1.0f;
    }
}
