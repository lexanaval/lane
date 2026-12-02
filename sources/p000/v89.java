package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v89 extends t89 {

    /* JADX INFO: renamed from: l */
    public final t16 f36776l;

    public v89(t16 t16Var) {
        this.f36776l = t16Var;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f33561k;
        this.f33561k = i + 2;
        Object[] objArr = this.f33559i;
        return new je5(this.f36776l, objArr[i], objArr[i + 1]);
    }
}
