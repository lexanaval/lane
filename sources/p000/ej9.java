package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ej9 {

    /* JADX INFO: renamed from: a */
    public final String f7851a;

    /* JADX INFO: renamed from: b */
    public final byte[] f7852b;

    public ej9(byte[] bArr, String str) {
        str.getClass();
        bArr.getClass();
        this.f7851a = str;
        this.f7852b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ej9)) {
            return false;
        }
        ej9 ej9Var = (ej9) obj;
        return z14.m12812k(this.f7851a, ej9Var.f7851a) && z14.m12812k(this.f7852b, ej9Var.f7852b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7852b) + (this.f7851a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("VerifiedModelFile(path=", this.f7851a, ", bytes=", Arrays.toString(this.f7852b), ")");
    }
}
