package p000;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vj4 extends OutputStream {

    /* JADX INFO: renamed from: i */
    public long f37179i;

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.f37179i += (long) i2;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f37179i += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.f37179i++;
    }
}
