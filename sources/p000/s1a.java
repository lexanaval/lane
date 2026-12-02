package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s1a extends i1a {

    /* JADX INFO: renamed from: s */
    public static final Object[] f31441s;

    /* JADX INFO: renamed from: t */
    public static final s1a f31442t;

    /* JADX INFO: renamed from: n */
    public final transient Object[] f31443n;

    /* JADX INFO: renamed from: o */
    public final transient int f31444o;

    /* JADX INFO: renamed from: p */
    public final transient Object[] f31445p;

    /* JADX INFO: renamed from: q */
    public final transient int f31446q;

    /* JADX INFO: renamed from: r */
    public final transient int f31447r;

    static {
        Object[] objArr = new Object[0];
        f31441s = objArr;
        f31442t = new s1a(0, 0, 0, objArr, objArr);
    }

    public s1a(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super((byte) 1);
        this.f31443n = objArr;
        this.f31444o = i;
        this.f31445p = objArr2;
        this.f31446q = i2;
        this.f31447r = i3;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: a */
    public final int mo3908a(Object[] objArr) {
        Object[] objArr2 = this.f31443n;
        int i = this.f31447r;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: b */
    public final int mo3278b() {
        return this.f31447r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Object[] objArr = this.f31445p;
        if (objArr.length == 0) {
            return false;
        }
        int iRotateLeft = (int) (((long) Integer.rotateLeft((int) (((long) obj.hashCode()) * (-862048943)), 15)) * 461845907);
        while (true) {
            int i = iRotateLeft & this.f31446q;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iRotateLeft = i + 1;
        }
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: f */
    public final int mo3279f() {
        return 0;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: h */
    public final kc9 mo3909h() {
        return mo4858k().listIterator(0);
    }

    @Override // p000.i1a, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f31444o;
    }

    @Override // p000.i0a
    /* JADX INFO: renamed from: i */
    public final Object[] mo3280i() {
        return this.f31443n;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return mo4858k().listIterator(0);
    }

    @Override // p000.i1a
    /* JADX INFO: renamed from: l */
    public final g1a mo4859l() {
        return g1a.m3906m(this.f31447r, this.f31443n);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f31447r;
    }
}
