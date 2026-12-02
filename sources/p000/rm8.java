package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rm8 implements a48, oe2 {

    /* JADX INFO: renamed from: a */
    public final a48 f30766a;

    /* JADX INFO: renamed from: b */
    public final int f30767b;

    /* JADX INFO: renamed from: c */
    public final int f30768c;

    public rm8(a48 a48Var, int i, int i2) {
        this.f30766a = a48Var;
        this.f30767b = i;
        this.f30768c = i2;
        if (i < 0) {
            fr2.m3611j(ov6.m8185m(i, "startIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 < 0) {
            fr2.m3611j(ov6.m8185m(i2, "endIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 >= i) {
            return;
        }
        fr2.m3611j(tc5.m10167j(i2, i, "endIndex should be not less than startIndex, but was ", " < "));
        throw null;
    }

    @Override // p000.oe2
    /* JADX INFO: renamed from: a */
    public final a48 mo1230a(int i) {
        int i2 = this.f30768c;
        int i3 = this.f30767b;
        return i >= i2 - i3 ? this : new rm8(this.f30766a, i3, i + i3);
    }

    @Override // p000.oe2
    /* JADX INFO: renamed from: b */
    public final a48 mo1231b(int i) {
        int i2 = this.f30768c;
        int i3 = this.f30767b;
        return i >= i2 - i3 ? bo2.f3004a : new rm8(this.f30766a, i3 + i, i2);
    }

    @Override // p000.a48
    public final Iterator iterator() {
        return new v93(this);
    }
}
