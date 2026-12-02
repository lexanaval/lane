package p000;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ny8 extends ee7 {

    /* JADX INFO: renamed from: d */
    public static final String f24574d;

    /* JADX INFO: renamed from: e */
    public static final String f24575e;

    /* JADX INFO: renamed from: b */
    public final boolean f24576b;

    /* JADX INFO: renamed from: c */
    public final boolean f24577c;

    static {
        String str = fh9.f9454a;
        f24574d = "1";
        f24575e = "2";
    }

    public ny8() {
        this.f24576b = false;
        this.f24577c = false;
    }

    @Override // p000.ee7
    /* JADX INFO: renamed from: b */
    public final boolean mo295b() {
        return this.f24576b;
    }

    @Override // p000.ee7
    /* JADX INFO: renamed from: c */
    public final Bundle mo296c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ee7.f7595a, 3);
        bundle.putBoolean(f24574d, this.f24576b);
        bundle.putBoolean(f24575e, this.f24577c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ny8)) {
            return false;
        }
        ny8 ny8Var = (ny8) obj;
        return this.f24577c == ny8Var.f24577c && this.f24576b == ny8Var.f24576b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f24576b), Boolean.valueOf(this.f24577c));
    }

    public ny8(boolean z) {
        this.f24576b = true;
        this.f24577c = z;
    }
}
