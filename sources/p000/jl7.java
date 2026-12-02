package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jl7 extends ms3 {

    /* JADX INFO: renamed from: k */
    public final transient Object[] f16402k;

    /* JADX INFO: renamed from: l */
    public final transient boolean f16403l;

    /* JADX INFO: renamed from: m */
    public final transient int f16404m;

    /* JADX WARN: Multi-variable type inference failed */
    public jl7(Object[] objArr, int i, int i2) {
        this.f16402k = objArr;
        this.f16403l = i;
        this.f16404m = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        du4.m2556p(i, this.f16404m);
        Object obj = this.f16402k[(i << 1) + (this.f16403l ? 1 : 0)];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: h */
    public final boolean mo2872h() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16404m;
    }
}
