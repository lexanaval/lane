package p000;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d84 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5654i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Context f5655j;

    public /* synthetic */ d84(Context context, byte b) {
        this.f5654i = b;
        this.f5655j = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Bundle bundle;
        Throwable th;
        Activity activity;
        byte b = this.f5654i;
        dc9 dc9Var = dc9.f5870a;
        Throwable th2 = null;
        Context baseContext = this.f5655j;
        switch (b) {
            case 0:
                ub5 ub5Var = (ub5) obj;
                ub5Var.getClass();
                boolean z = baseContext instanceof Application;
                z74 z74Var = z74.f42983i;
                if (z) {
                    e84 e84Var = new e84(baseContext, (byte) 0);
                    cl8 cl8Var = s58.f31633p;
                    ax0 ax0Var = new ax0(cl8Var, fk7.m3566a(Application.class), null, e84Var, z74Var);
                    ta8 ta8Var = new ta8(ax0Var);
                    ub5Var.m10670a(ta8Var);
                    p91 p91VarM3566a = fk7.m3566a(Context.class);
                    ax0Var.f1798f.add(p91VarM3566a);
                    ub5Var.f35384c.put(q64.m8660a(p91VarM3566a) + "::" + cl8Var, ta8Var);
                } else {
                    ub5Var.m10670a(new ta8(new ax0(s58.f31633p, fk7.m3566a(Context.class), null, new e84(baseContext, (byte) 1), z74Var)));
                }
                return dc9Var;
            case 1:
                Bundle bundle2 = (Bundle) obj;
                xi5 xi5VarM12272g = xo4.m12272g(baseContext);
                if (bundle2 != null) {
                    bundle2.setClassLoader(xi5VarM12272g.f40370a.getClassLoader());
                }
                ii5 ii5Var = xi5VarM12272g.f40371b;
                LinkedHashMap linkedHashMap = ii5Var.f14649n;
                if (bundle2 == null) {
                    th = null;
                } else {
                    if (bundle2.containsKey("android-support-nav:controller:navigatorState")) {
                        bundle = bundle2.getBundle("android-support-nav:controller:navigatorState");
                        if (bundle == null) {
                            nv4.m7766y("android-support-nav:controller:navigatorState");
                            throw null;
                        }
                    } else {
                        bundle = null;
                    }
                    ii5Var.f14639d = bundle;
                    ii5Var.f14640e = bundle2.containsKey("android-support-nav:controller:backStack") ? (Bundle[]) bv4.m1351s("android-support-nav:controller:backStack", bundle2).toArray(new Bundle[0]) : null;
                    linkedHashMap.clear();
                    if (bundle2.containsKey("android-support-nav:controller:backStackDestIds") && bundle2.containsKey("android-support-nav:controller:backStackIds")) {
                        int[] intArray = bundle2.getIntArray("android-support-nav:controller:backStackDestIds");
                        if (intArray == null) {
                            nv4.m7766y("android-support-nav:controller:backStackDestIds");
                            throw null;
                        }
                        ArrayList<String> stringArrayList = bundle2.getStringArrayList("android-support-nav:controller:backStackIds");
                        if (stringArrayList == null) {
                            nv4.m7766y("android-support-nav:controller:backStackIds");
                            throw null;
                        }
                        int length = intArray.length;
                        int i = 0;
                        int i2 = 0;
                        while (i < length) {
                            int i3 = i2 + 1;
                            Throwable th3 = th2;
                            ii5Var.f14648m.put(Integer.valueOf(intArray[i]), !z14.m12812k(stringArrayList.get(i2), "") ? (String) stringArrayList.get(i2) : th3);
                            i++;
                            i2 = i3;
                            th2 = th3;
                        }
                    }
                    th = th2;
                    if (bundle2.containsKey("android-support-nav:controller:backStackStates")) {
                        ArrayList<String> stringArrayList2 = bundle2.getStringArrayList("android-support-nav:controller:backStackStates");
                        if (stringArrayList2 == null) {
                            nv4.m7766y("android-support-nav:controller:backStackStates");
                            throw th;
                        }
                        int size = stringArrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            String str = stringArrayList2.get(i4);
                            i4++;
                            String str2 = str;
                            if (bundle2.containsKey("android-support-nav:controller:backStackStates:" + str2)) {
                                ArrayList arrayListM1351s = bv4.m1351s("android-support-nav:controller:backStackStates:" + str2, bundle2);
                                g00 g00Var = new g00(arrayListM1351s.size());
                                int size2 = arrayListM1351s.size();
                                int i5 = 0;
                                while (i5 < size2) {
                                    Object obj2 = arrayListM1351s.get(i5);
                                    i5++;
                                    g00Var.addLast(new fi5((Bundle) obj2));
                                }
                                linkedHashMap.put(str2, g00Var);
                            }
                        }
                    }
                }
                if (bundle2 != null) {
                    boolean z2 = bundle2.getBoolean("android-support-nav:controller:deepLinkHandled", false);
                    Boolean boolValueOf = (z2 || !bundle2.getBoolean("android-support-nav:controller:deepLinkHandled", true)) ? Boolean.valueOf(z2) : th;
                    xi5VarM12272g.f40374e = boolValueOf != 0 ? boolValueOf.booleanValue() : false;
                }
                return xi5VarM12272g;
            default:
                String str3 = (String) obj;
                str3.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", str3);
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        activity = null;
                    } else if (baseContext instanceof Activity) {
                        activity = (Activity) baseContext;
                    } else {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        baseContext.getClass();
                    }
                }
                if (activity != null) {
                    activity.startActivity(Intent.createChooser(intent, null));
                }
                return dc9Var;
        }
    }
}
