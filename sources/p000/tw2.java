package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface tw2 extends InterfaceC0181et {
    @Override // p000.InterfaceC0181et
    /* JADX INFO: renamed from: a */
    default li9 mo704a(l99 l99Var) {
        return new s58(this);
    }

    /* JADX INFO: renamed from: b */
    float mo1362b(long j, float f, float f2, float f3);

    /* JADX INFO: renamed from: c */
    long mo1363c(float f, float f2, float f3);

    /* JADX INFO: renamed from: d */
    default float mo1364d(float f, float f2, float f3) {
        return mo1362b(mo1363c(f, f2, f3), f, f2, f3);
    }

    /* JADX INFO: renamed from: e */
    float mo1365e(long j, float f, float f2, float f3);
}
