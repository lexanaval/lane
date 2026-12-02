package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f06 implements yl7 {

    /* JADX INFO: renamed from: i */
    public final Set f8667i;

    /* JADX INFO: renamed from: j */
    public final kf5 f8668j = new kf5(0, new o93[16]);

    public f06(Set set) {
        this.f8667i = set;
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: c */
    public final void mo1112c() {
        kf5 kf5Var = this.f8668j;
        Object[] objArr = kf5Var.f17776i;
        int i = kf5Var.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            yl7 yl7Var = ((o93) objArr[i2]).f25019a;
            this.f8667i.remove(yl7Var);
            yl7Var.mo1112c();
        }
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: a */
    public final void mo1110a() {
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: b */
    public final void mo1111b() {
    }
}
