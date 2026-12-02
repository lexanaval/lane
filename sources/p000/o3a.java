package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o3a {

    /* JADX INFO: renamed from: a */
    public final String f24801a;

    /* JADX INFO: renamed from: b */
    public final boolean f24802b;

    public o3a(String str, boolean z) {
        tt4.m10385k(str);
        this.f24801a = str;
        tt4.m10385k("com.google.android.gms");
        this.f24802b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3a)) {
            return false;
        }
        o3a o3aVar = (o3a) obj;
        return sd5.m9716B(this.f24801a, o3aVar.f24801a) && sd5.m9716B("com.google.android.gms", "com.google.android.gms") && sd5.m9716B(null, null) && this.f24802b == o3aVar.f24802b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f24801a, "com.google.android.gms", null, 4225, Boolean.valueOf(this.f24802b)});
    }

    public final String toString() {
        String str = this.f24801a;
        if (str != null) {
            return str;
        }
        tt4.m10387m(null);
        throw null;
    }
}
