package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y97 {

    /* JADX INFO: renamed from: a */
    public static final zn7 f41567a = new zn7();

    /* JADX INFO: renamed from: b */
    public static final Object f41568b = new Object();

    /* JADX INFO: renamed from: c */
    public static C0769up f41569c = null;

    /* JADX INFO: renamed from: a */
    public static long m12550a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? AbstractC0820w2.m11243c(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* JADX INFO: renamed from: b */
    public static C0769up m12551b() {
        C0769up c0769up = new C0769up((byte) 29);
        f41569c = c0769up;
        f41567a.m10000j(c0769up);
        return f41569c;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    /* JADX WARN: Code duplicated, block: B:18:0x0029  */
    /* JADX INFO: renamed from: c */
    public static void m12552c(Context context, boolean z) {
        boolean z2;
        int i;
        x97 x97VarM11987a;
        int i2;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        if (z || f41569c == null) {
            synchronized (f41568b) {
                if (z) {
                    int i3 = 0;
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    assetFileDescriptorOpenFd.close();
                    i = Build.VERSION.SDK_INT;
                    if (i >= 28) {
                    }
                    m12551b();
                    return;
                }
                if (f41569c != null) {
                    return;
                }
                int i4 = 0;
                try {
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    try {
                        if (assetFileDescriptorOpenFd.getLength() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        assetFileDescriptorOpenFd.close();
                        i = Build.VERSION.SDK_INT;
                        if (i >= 28 || i == 30) {
                            m12551b();
                            return;
                        }
                        File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                        long length = file.length();
                        boolean z3 = file.exists() && length > 0;
                        File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                        long length2 = file2.length();
                        boolean z4 = file2.exists() && length2 > 0;
                        try {
                            long jM12550a = m12550a(context);
                            File file3 = new File(context.getFilesDir(), "profileInstalled");
                            if (file3.exists()) {
                                try {
                                    x97VarM11987a = x97.m11987a(file3);
                                } catch (IOException unused) {
                                    m12551b();
                                    return;
                                }
                            } else {
                                x97VarM11987a = null;
                            }
                            if (x97VarM11987a != null && x97VarM11987a.f39986c == jM12550a && (i2 = x97VarM11987a.f39985b) != 2) {
                                i4 = i2;
                            } else if (!z2) {
                                i4 = 327680;
                            } else if (z3) {
                                i4 = 1;
                            } else if (z4) {
                                i4 = 2;
                            }
                            if (z && z4 && i4 != 1) {
                                i4 = 2;
                            }
                            if (x97VarM11987a != null && x97VarM11987a.f39985b == 2 && i4 == 1 && length < x97VarM11987a.f39987d) {
                                i4 = 3;
                            }
                            x97 x97Var = new x97(jM12550a, 1, i4, length2);
                            if (x97VarM11987a == null || !x97VarM11987a.equals(x97Var)) {
                                try {
                                    x97Var.m11988b(file3);
                                } catch (IOException unused2) {
                                }
                            }
                            m12551b();
                            return;
                        } catch (PackageManager.NameNotFoundException unused3) {
                            m12551b();
                            return;
                        }
                    } catch (Throwable th) {
                        if (assetFileDescriptorOpenFd == null) {
                            throw th;
                        }
                        try {
                            assetFileDescriptorOpenFd.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (IOException unused4) {
                    z2 = false;
                }
                throw th;
            }
        }
    }
}
