package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class do2 {

    /* JADX INFO: renamed from: a */
    public final ho2 f6431a;

    /* JADX INFO: renamed from: b */
    public final byte[] f6432b;

    public do2(ho2 ho2Var, byte[] bArr) {
        if (ho2Var == null) {
            fr2.m3614m("encoding is null");
            throw null;
        }
        if (bArr == null) {
            fr2.m3614m("bytes is null");
            throw null;
        }
        this.f6431a = ho2Var;
        this.f6432b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof do2)) {
            return false;
        }
        do2 do2Var = (do2) obj;
        if (this.f6431a.equals(do2Var.f6431a)) {
            return Arrays.equals(this.f6432b, do2Var.f6432b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f6431a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f6432b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f6431a + ", bytes=[...]}";
    }
}
