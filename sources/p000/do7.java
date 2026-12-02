package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class do7 {

    /* JADX INFO: renamed from: a */
    public final String f6458a;

    /* JADX INFO: renamed from: b */
    public final Set f6459b;

    public do7(String str, Set set) {
        this.f6458a = str;
        this.f6459b = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f6458a.equals(((do7) obj).f6458a);
    }

    public final int hashCode() {
        return this.f6458a.hashCode();
    }
}
