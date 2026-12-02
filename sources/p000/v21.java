package p000;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v21 implements ze8 {

    /* JADX INFO: renamed from: i */
    public final ByteBuffer f36439i;

    /* JADX INFO: renamed from: j */
    public final int f36440j;

    public v21(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        this.f36439i = byteBufferSlice;
        this.f36440j = byteBufferSlice.capacity();
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) {
        ByteBuffer byteBuffer = this.f36439i;
        int iPosition = byteBuffer.position();
        int i = this.f36440j;
        if (iPosition == i) {
            return -1L;
        }
        int iPosition2 = (int) (((long) byteBuffer.position()) + j);
        if (iPosition2 <= i) {
            i = iPosition2;
        }
        byteBuffer.limit(i);
        return s01Var.write(byteBuffer);
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: c */
    public final mz8 mo1812c() {
        return mz8.f23054d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
