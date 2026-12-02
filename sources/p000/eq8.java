package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eq8 implements a48, oe2 {

    /* JADX INFO: renamed from: a */
    public final a48 f8211a;

    /* JADX INFO: renamed from: b */
    public final byte f8212b;

    /* JADX WARN: Multi-variable type inference failed */
    public eq8(a48 a48Var, int i) {
        this.f8211a = a48Var;
        this.f8212b = i;
        if (i >= 0) {
            return;
        }
        fr2.m3609e(i, "count must be non-negative, but was ", 46);
        throw null;
    }

    @Override // p000.oe2
    /* JADX INFO: renamed from: a */
    public final a48 mo1230a(int i) {
        return i >= this.f8212b ? this : new eq8(this.f8211a, i);
    }

    @Override // p000.oe2
    /* JADX INFO: renamed from: b */
    public final a48 mo1231b(int i) {
        byte b = this.f8212b;
        return i >= b ? bo2.f3004a : new rm8(this.f8211a, i, b);
    }

    @Override // p000.a48
    public final Iterator iterator() {
        return new ke2(this);
    }
}
