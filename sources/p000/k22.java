package p000;

import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k22 implements ze8 {

    /* JADX INFO: renamed from: i */
    public final InputStream f17169i;

    /* JADX INFO: renamed from: j */
    public final le8 f17170j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ s58 f17171k;

    public k22(s58 s58Var) {
        this.f17171k = s58Var;
        Socket socket = (Socket) s58Var.f31635j;
        this.f17169i = socket.getInputStream();
        this.f17170j = new le8(socket);
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) throws IOException {
        s01Var.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            fr2.m3611j(ml1.m7221i(j, "byteCount < 0: "));
            return 0L;
        }
        le8 le8Var = this.f17170j;
        le8Var.mo2741f();
        x18 x18VarM9463P = s01Var.m9463P(1);
        int iMin = (int) Math.min(j, 8192 - x18VarM9463P.f39590c);
        try {
            le8Var.m8334h();
            try {
                try {
                    int i = this.f17169i.read(x18VarM9463P.f39588a, x18VarM9463P.f39590c, iMin);
                    if (le8Var.m8335i()) {
                        throw le8Var.m6785k(null);
                    }
                    if (i != -1) {
                        x18VarM9463P.f39590c += i;
                        long j2 = i;
                        s01Var.f31374j += j2;
                        return j2;
                    }
                    if (x18VarM9463P.f39589b != x18VarM9463P.f39590c) {
                        return -1L;
                    }
                    s01Var.f31373i = x18VarM9463P.m11803a();
                    a28.m73a(x18VarM9463P);
                    return -1L;
                } catch (Throwable th) {
                    le8Var.m8335i();
                    throw th;
                }
            } catch (IOException e) {
                if (le8Var.m8335i()) {
                    throw le8Var.m6785k(e);
                }
                throw e;
            }
        } catch (AssertionError e2) {
            if (or9.m8129a(e2)) {
                throw new IOException(e2);
            }
            throw e2;
        }
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: c */
    public final mz8 mo1812c() {
        return this.f17170j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i;
        s58 s58Var = this.f17171k;
        le8 le8Var = this.f17170j;
        le8Var.m8334h();
        try {
            try {
                AtomicInteger atomicInteger = (AtomicInteger) s58Var.f31636k;
                Socket socket = (Socket) s58Var.f31635j;
                atomicInteger.getClass();
                while (true) {
                    int i2 = atomicInteger.get();
                    if ((i2 & 2) != 0) {
                        i = 0;
                        break;
                    }
                    int i3 = i2 | 2;
                    if (atomicInteger.compareAndSet(i2, i3)) {
                        i = i3;
                        break;
                    }
                }
                if (i != 0) {
                    if (i == 3) {
                        socket.close();
                    } else if (!socket.isClosed() && !socket.isInputShutdown()) {
                        try {
                            socket.shutdownInput();
                        } catch (UnsupportedOperationException unused) {
                            this.f17169i.close();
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

    public final String toString() {
        return "source(" + ((Socket) this.f17171k.f31635j) + ')';
    }
}
