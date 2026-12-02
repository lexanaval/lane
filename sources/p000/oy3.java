package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oy3 extends ps6 {

    /* JADX INFO: renamed from: m */
    public final boolean f26485m;

    public oy3(String str, py3 py3Var) {
        super(str, py3Var, 1);
        this.f26485m = true;
    }

    @Override // p000.ps6
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oy3) {
            g48 g48Var = (g48) obj;
            if (this.f27776a.equals(g48Var.mo3220a())) {
                oy3 oy3Var = (oy3) obj;
                if (oy3Var.f26485m && Arrays.equals((g48[]) this.f27786k.getValue(), (g48[]) oy3Var.f27786k.getValue())) {
                    int iMo3927f = g48Var.mo3927f();
                    int i = this.f27778c;
                    if (i == iMo3927f) {
                        for (int i2 = 0; i2 < i; i2++) {
                            if (z14.m12812k(mo537j(i2).mo3220a(), g48Var.mo537j(i2).mo3220a()) && z14.m12812k(mo537j(i2).mo536e(), g48Var.mo537j(i2).mo536e())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: h */
    public final boolean mo3929h() {
        return this.f26485m;
    }

    @Override // p000.ps6
    public final int hashCode() {
        return super.hashCode() * 31;
    }
}
