package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wg1 implements gb7 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f38655a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f38656b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f38657c;

    public /* synthetic */ wg1(Object obj, Object obj2, byte b) {
        this.f38655a = b;
        this.f38656b = obj;
        this.f38657c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.gb7
    public final Object get() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        byte b = this.f38655a;
        Object obj = this.f38657c;
        Object obj2 = this.f38656b;
        switch (b) {
            case 0:
                xg1 xg1Var = (xg1) obj2;
                zf1 zf1Var = (zf1) obj;
                qg1 qg1Var = zf1Var.f43281f;
                dc1 dc1Var = new dc1();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                HashSet hashSet4 = new HashSet();
                HashSet hashSet5 = new HashSet();
                Set<k42> set = zf1Var.f43278c;
                Set set2 = zf1Var.f43282g;
                for (k42 k42Var : set) {
                    boolean z = k42Var.f17264c;
                    byte b2 = k42Var.f17263b;
                    qd7 qd7Var = k42Var.f17262a;
                    if (z == 0) {
                        if (b2 == 2) {
                            hashSet4.add(qd7Var);
                        } else {
                            hashSet.add(qd7Var);
                        }
                    } else if (z == 2) {
                        hashSet3.add(qd7Var);
                    } else if (b2 == 2) {
                        hashSet5.add(qd7Var);
                    } else {
                        hashSet2.add(qd7Var);
                    }
                }
                if (!set2.isEmpty()) {
                    hashSet.add(qd7.m8700a(rb7.class));
                }
                dc1Var.f5823i = Collections.unmodifiableSet(hashSet);
                dc1Var.f5824j = Collections.unmodifiableSet(hashSet2);
                Collections.unmodifiableSet(hashSet3);
                dc1Var.f5825k = Collections.unmodifiableSet(hashSet4);
                dc1Var.f5826l = Collections.unmodifiableSet(hashSet5);
                dc1Var.f5827m = xg1Var;
                return qg1Var.mo1149f(dc1Var);
            case 1:
                return new lf3((Context) obj2, (String) obj);
            default:
                iv2 iv2Var = (iv2) obj2;
                String strM5319c = iv2Var.m5319c();
                xu1 xu1Var = new xu1();
                Context contextCreateDeviceProtectedStorageContext = ((Context) obj).createDeviceProtectedStorageContext();
                SharedPreferences sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences("com.google.firebase.common.prefs:".concat(strM5319c), 0);
                boolean z2 = true;
                if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
                    z2 = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
                } else {
                    try {
                        PackageManager packageManager = contextCreateDeviceProtectedStorageContext.getPackageManager();
                        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(contextCreateDeviceProtectedStorageContext.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_data_collection_default_enabled")) {
                            z2 = applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
                        }
                        break;
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                xu1Var.f40895a = z2;
                return xu1Var;
        }
    }
}
