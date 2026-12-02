package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dn8 extends e88 implements kg8 {
    @Override // p000.kg8
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f7322p;
            objArr.getClass();
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f7323q + ((long) ((int) ((m2847q() + ((long) this.f7325s)) - this.f7323q)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    /* JADX INFO: renamed from: x */
    public final void m2433x(int i) {
        synchronized (this) {
            Object[] objArr = this.f7322p;
            objArr.getClass();
            mo1154i(Integer.valueOf(((Number) objArr[((int) ((this.f7323q + ((long) ((int) ((m2847q() + ((long) this.f7325s)) - this.f7323q)))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
