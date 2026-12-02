package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a4a {

    /* JADX INFO: renamed from: a */
    public final Context f156a;

    /* JADX INFO: renamed from: b */
    public int f157b;

    /* JADX INFO: renamed from: c */
    public byte f158c = 0;

    public a4a(Context context) {
        this.f156a = context;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m120a() {
        byte b = this.f158c;
        if (b != 0) {
            return b;
        }
        Context context = this.f156a;
        PackageManager packageManager = context.getPackageManager();
        if (lq9.m6968a(context).f36134a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
        intent.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null && !listQueryBroadcastReceivers.isEmpty()) {
            this.f158c = (byte) 2;
            return 2;
        }
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
        this.f158c = (byte) 2;
        return 2;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized int m121b() {
        PackageInfo packageInfo;
        if (this.f157b == 0) {
            try {
                packageInfo = lq9.m6968a(this.f156a).f36134a.getPackageManager().getPackageInfo("com.google.android.gms", 0);
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("Metadata", "Failed to find package ".concat(e.toString()));
                packageInfo = null;
            }
            if (packageInfo != null) {
                this.f157b = packageInfo.versionCode;
            }
        }
        return this.f157b;
    }
}
