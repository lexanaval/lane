package p000;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n64 implements Closeable {

    /* JADX INFO: renamed from: i */
    public final boolean f23327i;

    /* JADX INFO: renamed from: j */
    public boolean f23328j;

    /* JADX INFO: renamed from: k */
    public int f23329k;

    /* JADX INFO: renamed from: l */
    public final ReentrantLock f23330l = new ReentrantLock();

    /* JADX INFO: renamed from: m */
    public final RandomAccessFile f23331m;

    public n64(boolean z, RandomAccessFile randomAccessFile) {
        this.f23327i = z;
        this.f23331m = randomAccessFile;
    }

    /* JADX INFO: renamed from: f */
    public static xt2 m7420f(n64 n64Var) {
        if (!n64Var.f23327i) {
            fr2.m3619r("file handle is read-only");
            return null;
        }
        ReentrantLock reentrantLock = n64Var.f23330l;
        reentrantLock.lock();
        try {
            if (n64Var.f23328j) {
                throw new IllegalStateException("closed");
            }
            n64Var.f23329k++;
            reentrantLock.unlock();
            return new xt2(n64Var);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f23330l;
        reentrantLock.lock();
        try {
            if (!this.f23328j) {
                this.f23328j = true;
                if (this.f23329k == 0) {
                    reentrantLock.unlock();
                    synchronized (this) {
                        this.f23331m.close();
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void flush() {
        if (!this.f23327i) {
            fr2.m3619r("file handle is read-only");
            return;
        }
        ReentrantLock reentrantLock = this.f23330l;
        reentrantLock.lock();
        try {
            if (this.f23328j) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            synchronized (this) {
                this.f23331m.getFD().sync();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public final yt2 m7421g(long j) {
        ReentrantLock reentrantLock = this.f23330l;
        reentrantLock.lock();
        try {
            if (this.f23328j) {
                throw new IllegalStateException("closed");
            }
            this.f23329k++;
            reentrantLock.unlock();
            return new yt2(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.f23330l;
        reentrantLock.lock();
        try {
            if (this.f23328j) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            synchronized (this) {
                length = this.f23331m.length();
            }
            return length;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
