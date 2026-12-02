package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p2a extends q2a {

    /* JADX INFO: renamed from: l */
    public final int f26702l;

    /* JADX INFO: renamed from: m */
    public final int f26703m;

    public p2a(byte[] bArr, int i, int i2) {
        super(bArr);
        q2a.m8632i(i, i + i2, bArr.length);
        this.f26702l = i;
        this.f26703m = i2;
    }

    @Override // p000.q2a
    /* JADX INFO: renamed from: a */
    public final byte mo8294a(int i) {
        int i2 = this.f26703m;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.f28279j[this.f26702l + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ov6.m8185m(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(tc5.m10167j(i, i2, "Index > length: ", ", "));
    }

    @Override // p000.q2a
    /* JADX INFO: renamed from: b */
    public final byte mo8295b(int i) {
        return this.f28279j[this.f26702l + i];
    }

    @Override // p000.q2a
    /* JADX INFO: renamed from: c */
    public final int mo8296c() {
        return this.f26702l;
    }

    @Override // p000.q2a
    /* JADX INFO: renamed from: f */
    public final int mo8297f() {
        return this.f26703m;
    }

    @Override // p000.q2a
    /* JADX INFO: renamed from: g */
    public final void mo8298g(int i, byte[] bArr) {
        System.arraycopy(this.f28279j, this.f26702l, bArr, 0, i);
    }
}
