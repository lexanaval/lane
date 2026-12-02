package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ef8 implements ej1, Iterable, s64 {

    /* JADX INFO: renamed from: i */
    public final gc8 f7627i;

    /* JADX INFO: renamed from: j */
    public final int f7628j;

    /* JADX INFO: renamed from: k */
    public final sl7 f7629k;

    public ef8(gc8 gc8Var, int i, m93 m93Var, sl7 sl7Var) {
        this.f7627i = gc8Var;
        this.f7628j = i;
        this.f7629k = sl7Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ef8)) {
            return false;
        }
        ef8 ef8Var = (ef8) obj;
        return ef8Var.f7628j == this.f7628j && ef8Var.f7627i == this.f7627i && ef8Var.f7629k.equals(this.f7629k);
    }

    public final int hashCode() {
        return this.f7629k.hashCode() + ((this.f7627i.hashCode() + (this.f7628j * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b42(this.f7627i, this.f7628j, null, this.f7629k);
    }
}
