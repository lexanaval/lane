package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q0a extends o0a {

    /* JADX INFO: renamed from: o */
    public static final q0a f28203o = new q0a(0, new Object[0]);

    /* JADX INFO: renamed from: m */
    public final transient Object[] f28204m;

    /* JADX INFO: renamed from: n */
    public final transient int f28205n;

    public q0a(int i, Object[] objArr) {
        super((byte) 0);
        this.f28204m = objArr;
        this.f28205n = i;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: c */
    public final Object[] mo4816c() {
        return this.f28204m;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: f */
    public final int mo3279f() {
        return 0;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: g */
    public final int mo4817g() {
        return this.f28205n;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bz4.m1409w(i, this.f28205n);
        Object obj = this.f28204m[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p000.o0a, p000.i0a
    /* JADX INFO: renamed from: j */
    public final int mo4818j(Object[] objArr) {
        Object[] objArr2 = this.f28204m;
        int i = this.f28205n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28205n;
    }
}
