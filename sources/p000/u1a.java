package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u1a extends q1a implements Serializable {

    /* JADX INFO: renamed from: i */
    public final q1a f34979i;

    public u1a(q1a q1aVar) {
        this.f34979i = q1aVar;
    }

    @Override // p000.q1a
    /* JADX INFO: renamed from: a */
    public final q1a mo8260a() {
        return this.f34979i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f34979i.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u1a) {
            return this.f34979i.equals(((u1a) obj).f34979i);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f34979i.hashCode();
    }

    public final String toString() {
        return this.f34979i.toString().concat(".reverse()");
    }
}
