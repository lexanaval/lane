package p000;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w0a extends q1a implements Serializable {

    /* JADX INFO: renamed from: i */
    public final Comparator f37914i;

    public w0a(Comparator comparator) {
        comparator.getClass();
        this.f37914i = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f37914i.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w0a) {
            return this.f37914i.equals(((w0a) obj).f37914i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f37914i.hashCode();
    }

    public final String toString() {
        return this.f37914i.toString();
    }
}
