package com.google.firebase;

import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import p000.bf2;
import p000.e65;
import p000.fr2;
import p000.hf3;
import p000.if3;
import p000.iv2;
import p000.jf3;
import p000.ji0;
import p000.k42;
import p000.q02;
import p000.q94;
import p000.qd7;
import p000.qu4;
import p000.rf0;
import p000.s02;
import p000.x22;
import p000.yf1;
import p000.zf1;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    /* JADX INFO: renamed from: a */
    public static String m1953a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(qd7.m8700a(x22.class));
        for (Class cls : new Class[0]) {
            qu4.m8953i(cls, "Null interface");
            hashSet.add(qd7.m8700a(cls));
        }
        k42 k42Var = new k42(2, 0, rf0.class);
        String str = null;
        if (hashSet.contains(k42Var.f17262a)) {
            fr2.m3618q("Components are not allowed to depend on interfaces they themselves provide.");
            return null;
        }
        hashSet2.add(k42Var);
        arrayList.add(new zf1(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new fr2((byte) 24), hashSet3));
        qd7 qd7Var = new qd7(ji0.class, Executor.class);
        yf1 yf1Var = new yf1(s02.class, if3.class, jf3.class);
        yf1Var.m12632a(k42.m6018a(Context.class));
        yf1Var.m12632a(k42.m6018a(iv2.class));
        yf1Var.m12632a(new k42(2, 0, hf3.class));
        yf1Var.m12632a(new k42(1, 1, x22.class));
        yf1Var.m12632a(new k42(qd7Var, 1, 0));
        yf1Var.f41796f = new q02(qd7Var, (byte) 0);
        arrayList.add(yf1Var.m12633b());
        arrayList.add(e65.m2793r("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(e65.m2793r("fire-core", "23.0.0"));
        arrayList.add(e65.m2793r("device-name", m1953a(Build.PRODUCT)));
        arrayList.add(e65.m2793r("device-model", m1953a(Build.DEVICE)));
        arrayList.add(e65.m2793r("device-brand", m1953a(Build.BRAND)));
        arrayList.add(e65.m2772C("android-target-sdk", new bf2((byte) 9)));
        arrayList.add(e65.m2772C("android-min-sdk", new bf2((byte) 10)));
        arrayList.add(e65.m2772C("android-platform", new bf2((byte) 11)));
        arrayList.add(e65.m2772C("android-installer", new bf2((byte) 12)));
        try {
            q94.f28541j.getClass();
            str = "2.4.0";
        } catch (NoClassDefFoundError unused) {
        }
        if (str != null) {
            arrayList.add(e65.m2793r("kotlin", str));
        }
        return arrayList;
    }
}
