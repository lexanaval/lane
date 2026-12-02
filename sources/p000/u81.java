package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u81 implements Iterable, s64 {

    /* JADX INFO: renamed from: i */
    public final char f35268i;

    /* JADX INFO: renamed from: j */
    public final char f35269j;

    static {
        new u81((char) 1, (char) 0);
    }

    public u81(char c, char c2) {
        this.f35268i = c;
        this.f35269j = (char) xo4.m12280o(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u81)) {
            return false;
        }
        if (isEmpty() && ((u81) obj).isEmpty()) {
            return true;
        }
        u81 u81Var = (u81) obj;
        return this.f35268i == u81Var.f35268i && this.f35269j == u81Var.f35269j;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f35268i * 31) + this.f35269j;
    }

    public final boolean isEmpty() {
        return this.f35268i > this.f35269j;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new t81(this.f35268i, this.f35269j);
    }

    public final String toString() {
        return this.f35268i + ".." + this.f35269j;
    }
}
