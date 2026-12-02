package p000;

import android.content.ContentResolver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a90 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f377i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ContentResolver f378j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f379k;

    public /* synthetic */ a90(ContentResolver contentResolver, ef5 ef5Var, byte b) {
        this.f377i = b;
        this.f378j = contentResolver;
        this.f379k = ef5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f377i;
        ef5 ef5Var = this.f379k;
        ContentResolver contentResolver = this.f378j;
        x92 x92Var = (x92) obj;
        switch (b) {
            case 0:
                x92Var.getClass();
                e90 e90Var = new e90(contentResolver, ef5Var, new Handler(Looper.getMainLooper()), (byte) 0);
                contentResolver.registerContentObserver(Settings.Global.getUriFor("animator_duration_scale"), false, e90Var);
                ef5Var.setValue(Boolean.valueOf(AbstractC0820w2.m11254n(contentResolver)));
                return new f90(contentResolver, e90Var, (byte) 0);
            default:
                x92Var.getClass();
                e90 e90Var2 = new e90(contentResolver, ef5Var, new Handler(Looper.getMainLooper()), (byte) 1);
                contentResolver.registerContentObserver(Settings.Global.getUriFor("animator_duration_scale"), false, e90Var2);
                ef5Var.setValue(Boolean.valueOf(f95.m3358z(contentResolver)));
                return new f90(contentResolver, e90Var2, (byte) 20);
        }
    }
}
