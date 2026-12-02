package p000;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j22 implements fb8 {

    /* JADX INFO: renamed from: i */
    public final OutputStream f15559i;

    /* JADX INFO: renamed from: j */
    public final le8 f15560j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ s58 f15561k;

    public j22(s58 s58Var) {
        this.f15561k = s58Var;
        Socket socket = (Socket) s58Var.f31635j;
        this.f15559i = socket.getOutputStream();
        this.f15560j = new le8(socket);
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: R */
    public final void mo2418R(long j, s01 s01Var) throws IOException {
        ni0.m7575w(s01Var.f31374j, 0L, j);
        while (j > 0) {
            le8 le8Var = this.f15560j;
            le8Var.mo2741f();
            x18 x18Var = s01Var.f31373i;
            x18Var.getClass();
            int iMin = (int) Math.min(j, x18Var.f39590c - x18Var.f39589b);
            le8Var.m8334h();
            try {
                try {
                    this.f15559i.write(x18Var.f39588a, x18Var.f39589b, iMin);
                    if (le8Var.m8335i()) {
                        throw le8Var.m6785k(null);
                    }
                    int i = x18Var.f39589b + iMin;
                    x18Var.f39589b = i;
                    long j2 = iMin;
                    j -= j2;
                    s01Var.f31374j -= j2;
                    if (i == x18Var.f39590c) {
                        s01Var.f31373i = x18Var.m11803a();
                        a28.m73a(x18Var);
                    }
                } catch (IOException e) {
                    if (!le8Var.m8335i()) {
                        throw e;
                    }
                    throw le8Var.m6785k(e);
                }
            } catch (Throwable th) {
                le8Var.m8335i();
                throw th;
            }
        }
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: c */
    public final mz8 mo2419c() {
        return this.f15560j;
    }

    @Override // p000.fb8, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i;
        OutputStream outputStream = this.f15559i;
        s58 s58Var = this.f15561k;
        le8 le8Var = this.f15560j;
        le8Var.m8334h();
        try {
            try {
                AtomicInteger atomicInteger = (AtomicInteger) s58Var.f31636k;
                Socket socket = (Socket) s58Var.f31635j;
                atomicInteger.getClass();
                while (true) {
                    int i2 = atomicInteger.get();
                    if ((i2 & 1) != 0) {
                        i = 0;
                        break;
                    }
                    int i3 = i2 | 1;
                    if (atomicInteger.compareAndSet(i2, i3)) {
                        i = i3;
                        break;
                    }
                }
                if (i != 0) {
                    if (i == 3) {
                        socket.close();
                    } else if (!socket.isClosed() && !socket.isOutputShutdown()) {
                        outputStream.flush();
                        try {
                            socket.shutdownOutput();
                        } catch (UnsupportedOperationException unused) {
                            outputStream.close();
                        }
                    }
                    if (le8Var.m8335i()) {
                        throw le8Var.m6785k(null);
                    }
                    return;
                }
                le8Var.m8335i();
            } catch (IOException e) {
                if (!le8Var.m8335i()) {
                    throw e;
                }
                throw le8Var.m6785k(e);
            }
        } catch (Throwable th) {
            le8Var.m8335i();
            throw th;
        }
    }

    @Override // p000.fb8, java.io.Flushable
    public final void flush() throws IOException {
        le8 le8Var = this.f15560j;
        le8Var.m8334h();
        try {
            try {
                this.f15559i.flush();
                if (le8Var.m8335i()) {
                    throw le8Var.m6785k(null);
                }
            } catch (IOException e) {
                if (!le8Var.m8335i()) {
                    throw e;
                }
                throw le8Var.m6785k(e);
            }
        } catch (Throwable th) {
            le8Var.m8335i();
            throw th;
        }
    }

    public final String toString() {
        return "sink(" + ((Socket) this.f15561k.f31635j) + ')';
    }
}
