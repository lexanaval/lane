package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r1a extends g1a {

    /* JADX INFO: renamed from: o */
    public static final r1a f29790o = new r1a(0, new Object[0]);

    /* JADX INFO: renamed from: m */
    public final transient Object[] f29791m;

    /* JADX INFO: renamed from: n */
    public final transient int f29792n;

    public r1a(int i, Object[] objArr) {
        super((byte) 1);
        this.f29791m = objArr;
        this.f29792n = i;
    }

    @Override // p000.g1a, p000.i0a
    /* JADX INFO: renamed from: a */
    public final int mo3908a(Object[] objArr) {
        Object[] objArr2 = this.f29791m;
        int i = this.f29792n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: b */
    public final int mo3278b() {
        return this.f29792n;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: f */
    public final int mo3279f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        jt4.m5847C(i, this.f29792n);
        Object obj = this.f29791m[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: i */
    public final Object[] mo3280i() {
        return this.f29791m;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29792n;
    }
}
