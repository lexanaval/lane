package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ll7 extends ps3 {

    /* JADX INFO: renamed from: q */
    public static final Object[] f20021q;

    /* JADX INFO: renamed from: r */
    public static final ll7 f20022r;

    /* JADX INFO: renamed from: l */
    public final transient Object[] f20023l;

    /* JADX INFO: renamed from: m */
    public final transient int f20024m;

    /* JADX INFO: renamed from: n */
    public final transient Object[] f20025n;

    /* JADX INFO: renamed from: o */
    public final transient int f20026o;

    /* JADX INFO: renamed from: p */
    public final transient int f20027p;

    static {
        Object[] objArr = new Object[0];
        f20021q = objArr;
        f20022r = new ll7(0, 0, 0, objArr, objArr);
    }

    public ll7(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.f20023l = objArr;
        this.f20024m = i;
        this.f20025n = objArr2;
        this.f20026o = i2;
        this.f20027p = i3;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: b */
    public final int mo2871b(int i, Object[] objArr) {
        Object[] objArr2 = this.f20023l;
        int i2 = this.f20027p;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: c */
    public final Object[] mo3573c() {
        return this.f20023l;
    }

    @Override // p000.gs3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f20025n;
            if (objArr.length != 0) {
                int iM11112C = vv6.m11112C(obj.hashCode());
                while (true) {
                    int i = iM11112C & this.f20026o;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iM11112C = i + 1;
                }
            }
        }
        return false;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: f */
    public final int mo3574f() {
        return this.f20027p;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: g */
    public final int mo3575g() {
        return 0;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: h */
    public final boolean mo2872h() {
        return false;
    }

    @Override // p000.ps3, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f20024m;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: i */
    public final kc9 iterator() {
        return mo2870a().listIterator(0);
    }

    @Override // p000.ps3
    /* JADX INFO: renamed from: l */
    public final ms3 mo4611l() {
        return ms3.m7320j(this.f20027p, this.f20023l);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20027p;
    }
}
