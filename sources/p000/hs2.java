package p000;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hs2 extends InputStream {

    /* JADX INFO: renamed from: i */
    public final InputStream f13272i;

    /* JADX INFO: renamed from: j */
    public int f13273j = 1073741824;

    public hs2(InputStream inputStream) {
        this.f13272i = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f13273j;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f13272i.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.f13272i.read();
        if (i == -1) {
            this.f13273j = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return this.f13272i.skip(j);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i = this.f13272i.read(bArr);
        if (i == -1) {
            this.f13273j = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f13272i.read(bArr, i, i2);
        if (i3 == -1) {
            this.f13273j = 0;
        }
        return i3;
    }
}
