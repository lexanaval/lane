package p000;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lf0 extends ls2 {

    /* JADX INFO: renamed from: a */
    public final byte[] f19660a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f19661b;

    public lf0(byte[] bArr, ArrayList arrayList) {
        this.f19660a = bArr;
        this.f19661b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ls2)) {
            return false;
        }
        ls2 ls2Var = (ls2) obj;
        boolean z = ls2Var instanceof lf0;
        if (!Arrays.equals(this.f19660a, ((lf0) ls2Var).f19660a)) {
            return false;
        }
        ArrayList arrayList = this.f19661b;
        lf0 lf0Var = (lf0) ls2Var;
        if (arrayList == null) {
            return lf0Var.f19661b == null;
        }
        return arrayList.equals(lf0Var.f19661b);
    }

    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f19660a) ^ 1000003) * 1000003;
        ArrayList arrayList = this.f19661b;
        return iHashCode ^ (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f19660a) + ", encryptedBlob=" + this.f19661b + "}";
    }
}
