package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rq7 implements Serializable {

    /* JADX INFO: renamed from: i */
    public final Object f31014i;

    public /* synthetic */ rq7(Object obj) {
        this.f31014i = obj;
    }

    /* JADX INFO: renamed from: a */
    public static final Throwable m9410a(Object obj) {
        if (obj instanceof oq7) {
            return ((oq7) obj).f26085i;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rq7) {
            return z14.m12812k(this.f31014i, ((rq7) obj).f31014i);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f31014i;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f31014i;
        if (obj instanceof oq7) {
            return ((oq7) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
