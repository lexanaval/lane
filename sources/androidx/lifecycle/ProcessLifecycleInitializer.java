package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;
import p000.dn4;
import p000.fn4;
import p000.fr2;
import p000.gn4;
import p000.my3;
import p000.oa1;
import p000.r47;
import p000.s47;
import p000.wn2;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements my3 {
    @Override // p000.my3
    /* JADX INFO: renamed from: a */
    public final List mo499a() {
        return wn2.f38991i;
    }

    @Override // p000.my3
    /* JADX INFO: renamed from: b */
    public final Object mo500b(Context context) {
        context.getClass();
        oa1 oa1VarM7881A = oa1.m7881A(context);
        oa1VarM7881A.getClass();
        if (!((HashSet) oa1VarM7881A.f25077k).contains(ProcessLifecycleInitializer.class)) {
            fr2.m3619r("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!gn4.f11515a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new fn4());
        }
        s47 s47Var = s47.f31571q;
        s47Var.getClass();
        s47Var.f31576m = new Handler();
        s47Var.f31577n.m8803d(dn4.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new r47(s47Var));
        return s47Var;
    }
}
