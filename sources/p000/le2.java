package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class le2 implements a48, oe2 {

    /* JADX INFO: renamed from: a */
    public final a48 f19635a;

    /* JADX INFO: renamed from: b */
    public final int f19636b;

    public le2(a48 a48Var, int i) {
        this.f19635a = a48Var;
        this.f19636b = i;
        if (i >= 0) {
            return;
        }
        fr2.m3609e(i, "count must be non-negative, but was ", 46);
        throw null;
    }

    @Override // p000.oe2
    /* JADX INFO: renamed from: a */
    public final a48 mo1230a(int i) {
        int i2 = this.f19636b;
        int i3 = i2 + i;
        return i3 < 0 ? new eq8(this, i) : new rm8(this.f19635a, i2, i3);
    }

    @Override // p000.oe2
    /* JADX INFO: renamed from: b */
    public final a48 mo1231b(int i) {
        int i2 = this.f19636b + i;
        return i2 < 0 ? new le2(this, i) : new le2(this.f19635a, i2);
    }

    @Override // p000.a48
    public final Iterator iterator() {
        return new ke2(this);
    }
}
