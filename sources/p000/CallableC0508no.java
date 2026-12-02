package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: no */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC0508no implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f24140a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f24141b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f24142c;

    public /* synthetic */ CallableC0508no(Object obj, Object obj2, byte b) {
        this.f24140a = b;
        this.f24141b = obj;
        this.f24142c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        ServiceInfo serviceInfo;
        String str2;
        String str3;
        int i;
        ComponentName componentNameStartService;
        int i2 = -1;
        int i3 = 0;
        switch (this.f24140a) {
            case 0:
                C0582po c0582po = (C0582po) this.f24141b;
                URL url = (URL) this.f24142c;
                y73 y73Var = c0582po.f27564a;
                url.getClass();
                return (Bitmap) y73Var.mo37c(url);
            case 1:
                ev1 ev1Var = (ev1) this.f24141b;
                byte[] bArr = (byte[]) this.f24142c;
                return C0860x5.m11864r(bArr, bArr.length, ev1Var.f8439k);
            case 2:
                ev1 ev1Var2 = (ev1) this.f24141b;
                Uri uri = (Uri) this.f24142c;
                dz3 dz3Var = ev1Var2.f8438j;
                f02 f02Var = new f02((Context) dz3Var.f6937j, new t02((d65) ((jl9) dz3Var.f6938k).f16407j));
                int i4 = ev1Var2.f8439k;
                try {
                    f02Var.mo630a(new fv1(uri));
                    byte[] bArrCopyOf = new byte[1024];
                    int i5 = 0;
                    while (i3 != -1) {
                        if (i5 == bArrCopyOf.length) {
                            bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length << 1);
                        }
                        i3 = f02Var.read(bArrCopyOf, i5, bArrCopyOf.length - i5);
                        if (i3 != -1) {
                            i5 += i3;
                        }
                    }
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i5);
                    return C0860x5.m11864r(bArrCopyOf2, bArrCopyOf2.length, i4);
                } finally {
                    f02Var.close();
                }
            default:
                Context context = (Context) this.f24141b;
                Intent intent = (Intent) this.f24142c;
                s58 s58VarM9589L = s58.m9589L();
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Starting service");
                }
                ((ArrayDeque) s58VarM9589L.f31638m).offer(intent);
                Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent2.setPackage(context.getPackageName());
                synchronized (s58VarM9589L) {
                    str = (String) s58VarM9589L.f31635j;
                    if (str == null) {
                        ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent2, 0);
                        str = null;
                        if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
                            Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
                        } else if (!context.getPackageName().equals(serviceInfo.packageName) || (str2 = serviceInfo.name) == null) {
                            Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + "/" + serviceInfo.name);
                        } else {
                            if (str2.startsWith(".")) {
                                str3 = context.getPackageName() + serviceInfo.name;
                                s58VarM9589L.f31635j = str3;
                            } else {
                                str3 = serviceInfo.name;
                                s58VarM9589L.f31635j = str3;
                            }
                            str = str3;
                        }
                    }
                }
                if (str != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Restricting intent to a specific service: ".concat(str));
                    }
                    intent2.setClassName(context.getPackageName(), str);
                }
                try {
                    if (s58VarM9589L.m9606O(context)) {
                        componentNameStartService = C0863x8.m11947W(context, intent2);
                    } else {
                        componentNameStartService = context.startService(intent2);
                        Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");
                    }
                    if (componentNameStartService == null) {
                        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
                        i2 = 404;
                    }
                } catch (IllegalStateException e) {
                    Log.e("FirebaseMessaging", "Failed to start service while in background: " + e);
                    i = 402;
                    i2 = i;
                } catch (SecurityException e2) {
                    Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e2);
                    i = 401;
                    i2 = i;
                }
                return Integer.valueOf(i2);
        }
    }
}
