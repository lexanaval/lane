package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oq7 implements Serializable {

    /* JADX INFO: renamed from: i */
    public final Throwable f26085i;

    public oq7(Throwable th) {
        th.getClass();
        this.f26085i = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oq7) {
            return z14.m12812k(this.f26085i, ((oq7) obj).f26085i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26085i.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f26085i + ')';
    }
}
