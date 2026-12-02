package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ga5 {

    /* JADX INFO: renamed from: a */
    public final ea5[] f10758a;

    public ga5(ea5... ea5VarArr) {
        this.f10758a = ea5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ga5.class == obj.getClass() && Arrays.equals(this.f10758a, ((ga5) obj).f10758a);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.f10758a) * 31) - Integer.MAX_VALUE;
    }

    public final String toString() {
        return ov6.m8187o(new StringBuilder("entries="), Arrays.toString(this.f10758a), "");
    }
}
