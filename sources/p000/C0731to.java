package p000;

import android.content.Context;
import android.os.StatFs;
import com.skiy.lane.LaneApp;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: to */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0731to implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f34435i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Context f34436j;

    public /* synthetic */ C0731to(Context context, byte b) {
        this.f34435i = b;
        this.f34436j = context;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        hz5 hz5VarM4804e;
        byte b = this.f34435i;
        Context context = this.f34436j;
        switch (b) {
            case 0:
                Context applicationContext = context.getApplicationContext();
                LaneApp laneApp = applicationContext instanceof LaneApp ? (LaneApp) applicationContext : null;
                boolean z = false;
                if (laneApp != null) {
                    C0066bp c0066bp = laneApp.f4864i;
                    if (c0066bp == null) {
                        z14.m12800N("pushNotifications");
                        throw null;
                    }
                    if (c0066bp.f3053d != null) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                Context applicationContext2 = context.getApplicationContext();
                if (applicationContext2 != null) {
                    context = applicationContext2;
                }
                File noBackupFilesDir = context.getNoBackupFilesDir();
                if (noBackupFilesDir == null) {
                    return null;
                }
                String str = hz5.f13543j;
                return C0431ll.m6872r(noBackupFilesDir).m4804e("lane-audio");
            case 2:
                try {
                    try {
                        Context applicationContext3 = context.getApplicationContext();
                        if (applicationContext3 != null) {
                            context = applicationContext3;
                        }
                        File cacheDir = context.getCacheDir();
                        if (cacheDir != null) {
                            String str2 = hz5.f13543j;
                            hz5VarM4804e = C0431ll.m6872r(cacheDir).m4804e("lane_images");
                        } else {
                            hz5VarM4804e = null;
                        }
                        break;
                    } catch (SecurityException unused) {
                    }
                    if (hz5VarM4804e == null) {
                        return null;
                    }
                    o64 o64Var = ku2.f18597i;
                    long jM7754m = 10485760;
                    try {
                        File file = hz5VarM4804e.toFile();
                        file.mkdir();
                        StatFs statFs = new StatFs(file.getAbsolutePath());
                        jM7754m = nv4.m7754m((long) (0.02d * statFs.getBlockSizeLong() * statFs.getBlockCountLong()), 10485760L, 262144000L);
                        break;
                    } catch (Exception unused2) {
                    }
                    return new cf7(jM7754m, o64Var, hz5VarM4804e);
                } catch (IOException unused3) {
                    return null;
                }
            case 3:
                return xo4.m12272g(context);
            default:
                File filesDir = context.getFilesDir();
                filesDir.getClass();
                String absolutePath = tu2.m10405X(filesDir, "lane_prefs.preferences_pb").getAbsolutePath();
                absolutePath.getClass();
                return absolutePath;
        }
    }
}
