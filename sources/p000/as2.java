package p000;

import android.media.MediaDataSource;
import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class as2 extends MediaDataSource {

    /* JADX INFO: renamed from: i */
    public long f1589i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ fs2 f1590j;

    public as2(fs2 fs2Var) {
        this.f1590j = fs2Var;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        fs2 fs2Var = this.f1590j;
        DataInputStream dataInputStream = fs2Var.f3193i;
        if (i2 == 0) {
            return 0;
        }
        if (j >= 0) {
            try {
                long j2 = this.f1589i;
                if (j2 != j) {
                    if (j2 < 0 || j < j2 + ((long) dataInputStream.available())) {
                        fs2Var.m3647g(j);
                        this.f1589i = j;
                    }
                }
                if (i2 > dataInputStream.available()) {
                    i2 = dataInputStream.available();
                }
                int i3 = fs2Var.read(bArr, i, i2);
                if (i3 >= 0) {
                    this.f1589i += (long) i3;
                    return i3;
                }
            } catch (IOException unused) {
            }
            this.f1589i = -1L;
            return -1;
        }
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
