package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g41 extends i41 {

    /* JADX INFO: renamed from: m */
    public final int f10460m;

    /* JADX INFO: renamed from: n */
    public final int f10461n;

    public g41(byte[] bArr, int i, int i2) {
        super(bArr);
        i41.m4867b(i, i + i2, bArr.length);
        this.f10460m = i;
        this.f10461n = i2;
    }

    @Override // p000.i41
    /* JADX INFO: renamed from: a */
    public final byte mo3921a(int i) {
        int i2 = this.f10461n;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.f13706j[this.f10460m + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ov6.m8185m(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(tc5.m10167j(i, i2, "Index > length: ", ", "));
    }

    @Override // p000.i41
    /* JADX INFO: renamed from: f */
    public final void mo3922f(int i, byte[] bArr) {
        System.arraycopy(this.f13706j, this.f10460m, bArr, 0, i);
    }

    @Override // p000.i41
    /* JADX INFO: renamed from: g */
    public final int mo3923g() {
        return this.f10460m;
    }

    @Override // p000.i41
    /* JADX INFO: renamed from: h */
    public final byte mo3924h(int i) {
        return this.f13706j[this.f10460m + i];
    }

    @Override // p000.i41
    public final int size() {
        return this.f10461n;
    }
}
