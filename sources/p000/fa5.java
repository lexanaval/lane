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
public final class fa5 {

    /* JADX INFO: renamed from: a */
    public final Context f9074a;

    /* JADX INFO: renamed from: b */
    public String f9075b;

    /* JADX INFO: renamed from: c */
    public String f9076c;

    /* JADX INFO: renamed from: d */
    public int f9077d;

    /* JADX INFO: renamed from: e */
    public byte f9078e = 0;

    public fa5(Context context) {
        this.f9074a = context;
    }

    /* JADX INFO: renamed from: b */
    public static String m3367b(iv2 iv2Var) {
        iv2Var.m5318a();
        bw2 bw2Var = iv2Var.f15255c;
        String str = bw2Var.f3334e;
        if (str != null) {
            return str;
        }
        iv2Var.m5318a();
        String str2 = bw2Var.f3331b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] strArrSplit = str2.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized String m3368a() {
        if (this.f9075b == null) {
            m3372f();
        }
        return this.f9075b;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized int m3369c() {
        PackageInfo packageInfoM3370d;
        if (this.f9077d == 0 && (packageInfoM3370d = m3370d("com.google.android.gms")) != null) {
            this.f9077d = packageInfoM3370d.versionCode;
        }
        return this.f9077d;
    }

    /* JADX INFO: renamed from: d */
    public final PackageInfo m3370d(String str) {
        try {
            return this.f9074a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("FirebaseMessaging", "Failed to find package " + e);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3371e() {
        byte b;
        synchronized (this) {
            b = this.f9078e;
            if (b == 0) {
                PackageManager packageManager = this.f9074a.getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
                    b = 0;
                } else {
                    Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent.setPackage("com.google.android.gms");
                    List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                    if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
                        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                        this.f9078e = (byte) 2;
                    } else {
                        this.f9078e = (byte) 2;
                    }
                    b = 2;
                }
            }
        }
        return b != 0;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m3372f() {
        PackageInfo packageInfoM3370d = m3370d(this.f9074a.getPackageName());
        if (packageInfoM3370d != null) {
            this.f9075b = Integer.toString(packageInfoM3370d.versionCode);
            this.f9076c = packageInfoM3370d.versionName;
        }
    }
}
