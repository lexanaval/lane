package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u89 extends t89 {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f35291l;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f35291l) {
            case 0:
                int i = this.f33561k;
                this.f33561k = i + 2;
                Object[] objArr = this.f33559i;
                return new i05(objArr[i], objArr[i + 1], (byte) 0);
            case 1:
                int i2 = this.f33561k;
                this.f33561k = i2 + 2;
                return this.f33559i[i2];
            default:
                int i3 = this.f33561k;
                this.f33561k = i3 + 2;
                return this.f33559i[i3 + 1];
        }
    }
}
