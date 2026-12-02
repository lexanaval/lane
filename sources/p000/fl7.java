package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fl7 extends ms3 {

    /* JADX INFO: renamed from: m */
    public static final fl7 f9570m = new fl7(0, new Object[0]);

    /* JADX INFO: renamed from: k */
    public final transient Object[] f9571k;

    /* JADX INFO: renamed from: l */
    public final transient int f9572l;

    public fl7(int i, Object[] objArr) {
        this.f9571k = objArr;
        this.f9572l = i;
    }

    @Override // p000.ms3, p000.gs3
    /* JADX INFO: renamed from: b */
    public final int mo2871b(int i, Object[] objArr) {
        Object[] objArr2 = this.f9571k;
        int i2 = this.f9572l;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: c */
    public final Object[] mo3573c() {
        return this.f9571k;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: f */
    public final int mo3574f() {
        return this.f9572l;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: g */
    public final int mo3575g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        du4.m2556p(i, this.f9572l);
        Object obj = this.f9571k[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: h */
    public final boolean mo2872h() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9572l;
    }
}
