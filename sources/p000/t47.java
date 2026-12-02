package p000;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t47 {

    /* JADX INFO: renamed from: e */
    public static final HashMap f33353e = new HashMap();

    /* JADX INFO: renamed from: a */
    public final boolean f33354a;

    /* JADX INFO: renamed from: b */
    public final File f33355b;

    /* JADX INFO: renamed from: c */
    public final Lock f33356c;

    /* JADX INFO: renamed from: d */
    public FileChannel f33357d;

    public t47(String str, File file, boolean z) {
        Lock lock;
        str.getClass();
        this.f33354a = z;
        this.f33355b = file != null ? new File(file, str.concat(".lck")) : null;
        HashMap map = f33353e;
        synchronized (map) {
            Object reentrantLock = map.get(str);
            if (reentrantLock == null) {
                reentrantLock = new ReentrantLock();
                map.put(str, reentrantLock);
            }
            lock = (Lock) reentrantLock;
        }
        this.f33356c = lock;
    }

    /* JADX INFO: renamed from: a */
    public final void m10070a(boolean z) {
        this.f33356c.lock();
        if (z) {
            File file = this.f33355b;
            try {
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.f33357d = channel;
            } catch (IOException e) {
                this.f33357d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10071b() {
        try {
            FileChannel fileChannel = this.f33357d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f33356c.unlock();
    }
}
